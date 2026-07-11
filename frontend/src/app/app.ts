import { CurrencyPipe } from '@angular/common';
import { Component, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { finalize } from 'rxjs';
import { CalculateShippingResponse, ShippingType } from './shipping.models';
import { ShippingService } from './shipping.service';

@Component({
  selector: 'app-root',
  imports: [CurrencyPipe, ReactiveFormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly shippingTypes: ShippingType[] = ['STANDARD', 'EXPRESS', 'OVERNIGHT'];
  protected readonly isSubmitting = signal(false);
  protected readonly result = signal<CalculateShippingResponse | null>(null);
  protected readonly errorMessage = signal('');

  protected readonly shippingForm = new FormGroup({
    distanceInKm: new FormControl<number | null>(100, [Validators.required, Validators.min(0.01)]),
    weightInKg: new FormControl<number | null>(8, [Validators.required, Validators.min(0.01)]),
    shippingType: new FormControl<ShippingType>('EXPRESS', {
      nonNullable: true,
      validators: [Validators.required],
    }),
  });

  constructor(private readonly shippingService: ShippingService) {}

  protected calculate(): void {
    this.shippingForm.markAllAsTouched();

    if (this.shippingForm.invalid) {
      this.result.set(null);
      this.errorMessage.set('Revise os campos antes de calcular o frete.');
      return;
    }

    const formValue = this.shippingForm.getRawValue();
    const distanceInKm = formValue.distanceInKm;
    const weightInKg = formValue.weightInKg;

    if (distanceInKm === null || weightInKg === null) {
      return;
    }

    this.isSubmitting.set(true);
    this.errorMessage.set('');
    this.result.set(null);

    this.shippingService.calculate({
      distanceInKm,
      weightInKg,
      shippingType: formValue.shippingType,
    })
      .pipe(finalize(() => this.isSubmitting.set(false)))
      .subscribe({
        next: (response) => this.result.set(response),
        error: () => this.errorMessage.set('Nao foi possivel calcular o frete. Verifique se a API esta rodando.'),
      });
  }

  protected showFieldError(fieldName: 'distanceInKm' | 'weightInKg'): boolean {
    const field = this.shippingForm.controls[fieldName];
    return field.invalid && (field.dirty || field.touched);
  }
}
