export interface User {
  id: number;
  username: string;
  email: string;
  role: string;
  firstName?: string;
  lastName?: string;
}

export interface Event {
  id: number;
  name: string;
  description?: string;
  category?: string;
  startDate: string;
  endDate: string;
  venueId?: number;
  status: string;
  imageUrl?: string;
}

export interface Ticket {
  id: number;
  ticketTypeId: number;
  orderId: number;
  qrCode: string;
  qrHash: string;
  status: string;
  purchaseDate: string;
}

export interface Order {
  id: number;
  userId: number;
  eventId: number;
  totalAmount: number;
  status: string;
  orderDate: string;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
  firstName?: string;
  lastName?: string;
  phone?: string;
}

export interface AuthResponse {
  token: string;
  type: string;
  id: number;
  username: string;
  email: string;
  role: string;
}

export interface ValidationRequest {
  qrCode: string;
  location?: string;
  deviceInfo?: string;
}

export interface ValidationResponse {
  status: string;
  message: string;
  ticketId: number;
  eventName: string;
  isValid: boolean;
}

