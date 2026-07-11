import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CalculateShippingRequest, CalculateShippingResponse } from './shipping.models';

@Injectable({ providedIn: 'root' })
export class ShippingService {
  private readonly apiUrl = 'http://localhost:8080/shipping/calculate';

  constructor(private readonly http: HttpClient) {}

  calculate(request: CalculateShippingRequest): Observable<CalculateShippingResponse> {
    return this.http.post<CalculateShippingResponse>(this.apiUrl, request);
  }
}
