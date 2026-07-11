export type ShippingType = 'STANDARD' | 'EXPRESS' | 'OVERNIGHT';

export interface CalculateShippingRequest {
  distanceInKm: number;
  weightInKg: number;
  shippingType: ShippingType;
}

export interface CalculateShippingResponse {
  shippingType: ShippingType;
  totalPrice: number;
}
