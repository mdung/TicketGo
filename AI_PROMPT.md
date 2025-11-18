# AI Agent Prompt for TicketGo - Ticket Sales & QR Code System

## Project Overview
Build a comprehensive **TicketGo** system for selling visit tickets with QR code generation and anti-counterfeiting features. The system should handle ticket sales, QR code generation, ticket validation, visitor management, and fraud prevention.

## Technical Stack

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.2+
- **Java Version**: Java 17 or higher
- **Database**: PostgreSQL 15+ (primary)
- **Security**: Spring Security with JWT authentication
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Build Tool**: Maven
- **Additional Libraries**:
  - Spring Data JPA
  - Lombok
  - MapStruct (for DTO mapping)
  - Spring Boot Actuator (for monitoring)
  - ZXing (for QR code generation)
  - Apache Commons Codec (for encryption/hashing)
  - Jackson (for JSON processing)
  - Spring Boot Mail (for email notifications)

### Frontend (React.js)
- **Framework**: React 18+
- **Language**: TypeScript
- **State Management**: Redux Toolkit or React Context API
- **UI Library**: Material-UI (MUI) or Ant Design
- **HTTP Client**: Axios
- **QR Code Display**: qrcode.react or react-qr-code
- **Charts**: Recharts or Chart.js
- **Build Tool**: Vite
- **Routing**: React Router v6

## Core Features to Implement

### 1. Event/Venue Management
- CRUD operations for events and venues
- Event details (name, description, date, time, location)
- Venue information (name, address, capacity, facilities)
- Event categories and tags
- Event status management (upcoming, ongoing, completed, cancelled)
- Event image upload
- Pricing tiers and ticket types

### 2. Ticket Management
- Ticket creation and management
- Multiple ticket types (VIP, Standard, Student, etc.)
- Ticket pricing and discounts
- Ticket availability tracking
- Ticket status (available, sold, used, cancelled, refunded)
- Ticket inventory management
- Ticket transfer functionality

### 3. QR Code Generation & Management
- Unique QR code generation for each ticket
- QR code encryption with anti-counterfeiting measures
- QR code format: JSON with encrypted data (ticket ID, event ID, purchase date, hash)
- QR code image generation (PNG, SVG)
- QR code validation algorithm
- QR code expiration handling
- Batch QR code generation

### 4. Purchase & Payment System
- Shopping cart functionality
- Checkout process
- Payment integration (Stripe, PayPal, or mock payment)
- Payment status tracking (pending, completed, failed, refunded)
- Order management
- Receipt generation
- Email confirmation with QR codes

### 5. Ticket Validation System
- QR code scanning interface
- Real-time validation against database
- Validation status (valid, used, expired, invalid, duplicate)
- Anti-counterfeiting checks:
  - Hash verification
  - Database lookup
  - Timestamp validation
  - Duplicate detection
- Validation history logging
- Entry/exit tracking

### 6. Visitor Management
- Visitor registration (optional)
- Visitor check-in/check-out
- Visitor analytics
- Visitor history
- Group bookings

### 7. User Management & Authentication
- User registration and authentication (JWT)
- Role-based access control (RBAC):
  - Admin: Full system access
  - Event Manager: Event and ticket management
  - Staff: Ticket validation and scanning
  - Customer: Purchase tickets
- User profile management
- Password reset functionality
- Email verification

### 8. Reporting & Analytics
- Sales reports (daily, weekly, monthly)
- Revenue analytics
- Ticket sales statistics
- Popular events analysis
- Visitor statistics
- Validation reports
- Fraud detection reports
- Export reports to PDF/Excel

### 9. Notification System
- Email notifications:
  - Purchase confirmation
  - QR code delivery
  - Event reminders
  - Ticket cancellation
- SMS notifications (optional)
- In-app notifications

### 10. Anti-Counterfeiting Features
- Cryptographic hash generation for each ticket
- Unique ticket identifiers
- Database validation on every scan
- Timestamp-based validation
- Duplicate detection system
- Blacklist management for fraudulent tickets
- Audit trail for all validations

## Database Schema Design

### Core Entities
1. **User** (id, username, email, password, role, status, phone, created_at, updated_at)
2. **Event** (id, name, description, category, start_date, end_date, venue_id, status, image_url, created_at, updated_at)
3. **Venue** (id, name, address, city, capacity, facilities, created_at, updated_at)
4. **TicketType** (id, event_id, name, description, price, quantity, available_quantity, status, created_at, updated_at)
5. **Ticket** (id, ticket_type_id, order_id, qr_code, qr_hash, status, purchase_date, used_date, used_by, created_at, updated_at)
6. **Order** (id, user_id, event_id, total_amount, payment_status, payment_method, order_date, created_at, updated_at)
7. **OrderItem** (id, order_id, ticket_type_id, quantity, unit_price, subtotal, created_at)
8. **Payment** (id, order_id, amount, payment_method, transaction_id, status, payment_date, created_at)
9. **Validation** (id, ticket_id, validated_by, validation_time, status, location, device_info, created_at)
10. **Blacklist** (id, ticket_id, reason, blacklisted_by, blacklisted_at, created_at)

## API Endpoints Structure

### Authentication
- POST /api/auth/register
- POST /api/auth/login
- POST /api/auth/refresh
- POST /api/auth/logout
- GET /api/auth/me

### Events
- GET /api/events (list with pagination, filtering, sorting)
- GET /api/events/{id}
- POST /api/events
- PUT /api/events/{id}
- DELETE /api/events/{id}
- GET /api/events/{id}/tickets

### Venues
- GET /api/venues
- GET /api/venues/{id}
- POST /api/venues
- PUT /api/venues/{id}
- DELETE /api/venues/{id}

### Ticket Types
- GET /api/ticket-types/event/{eventId}
- GET /api/ticket-types/{id}
- POST /api/ticket-types
- PUT /api/ticket-types/{id}
- DELETE /api/ticket-types/{id}

### Tickets
- GET /api/tickets/order/{orderId}
- GET /api/tickets/{id}
- GET /api/tickets/qr/{qrCode}
- POST /api/tickets/generate-qr/{ticketId}

### Orders
- GET /api/orders
- GET /api/orders/{id}
- GET /api/orders/user/{userId}
- POST /api/orders
- PUT /api/orders/{id}/status
- POST /api/orders/{id}/cancel

### Payments
- POST /api/payments/process
- GET /api/payments/order/{orderId}
- POST /api/payments/{id}/refund

### Validation
- POST /api/validation/scan
- GET /api/validation/ticket/{ticketId}
- GET /api/validation/event/{eventId}
- GET /api/validation/stats

### Analytics
- GET /api/analytics/sales
- GET /api/analytics/revenue
- GET /api/analytics/events
- GET /api/analytics/validations

## Implementation Guidelines

### Backend Implementation
1. Use layered architecture: Controller → Service → Repository
2. Implement DTOs for all API requests/responses
3. Use exception handling with custom exceptions
4. Implement pagination for list endpoints
5. Add validation using Bean Validation (JSR-303)
6. Use transactions for data consistency
7. Implement caching where appropriate
8. Add comprehensive logging
9. Write unit tests for services (JUnit 5, Mockito)
10. Use Flyway or Liquibase for database migrations

### QR Code Generation
1. Generate unique ticket identifier
2. Create JSON payload: {ticketId, eventId, orderId, purchaseDate, hash}
3. Generate cryptographic hash (SHA-256) of ticket data
4. Encrypt sensitive data (optional)
5. Generate QR code image using ZXing library
6. Store QR code data and hash in database
7. Return QR code as base64 image or URL

### QR Code Validation
1. Scan QR code and decode JSON
2. Extract ticket ID and hash
3. Verify hash against database
4. Check ticket status (not used, not expired)
5. Check for duplicates (already validated)
6. Verify event date/time
7. Record validation in database
8. Update ticket status to "used"
9. Return validation result

### Anti-Counterfeiting Measures
1. **Cryptographic Hashing**: Each ticket has unique SHA-256 hash
2. **Database Verification**: Every validation checks database
3. **Timestamp Validation**: Check purchase date and event date
4. **Duplicate Detection**: Track all validations to prevent reuse
5. **Blacklist System**: Flag fraudulent tickets
6. **Audit Trail**: Log all validation attempts
7. **Encryption**: Optional encryption of QR code data

### Frontend Implementation
1. Use component-based architecture
2. Implement reusable UI components
3. Create custom hooks for API calls
4. Implement error boundaries
5. Add loading states and error handling
6. Implement form validation
7. Use responsive design (mobile-friendly)
8. Add accessibility features
9. Implement QR code display component
10. Add QR code scanner component (for staff)

### Security Requirements
1. JWT token-based authentication
2. Password encryption (BCrypt)
3. Role-based authorization
4. Input validation and sanitization
5. SQL injection prevention
6. CORS configuration
7. Rate limiting for validation endpoints
8. QR code hash verification

### Performance Requirements
1. Optimize database queries (use indexes)
2. Implement pagination for large datasets
3. Cache frequently accessed data
4. Optimize QR code generation (batch processing)
5. Use connection pooling

## Testing Requirements
1. Backend unit tests (minimum 70% coverage)
2. Integration tests for critical flows
3. QR code generation/validation tests
4. Frontend component tests
5. API endpoint testing (Postman/Newman)
6. Security testing

## Deployment Considerations
1. Docker containerization for both backend and frontend
2. Docker Compose for local development
3. Environment-based configuration (dev, staging, prod)
4. Database migration scripts
5. Health check endpoints
6. Logging configuration

## Additional Features (Nice to Have)
1. Mobile app (React Native)
2. Offline validation capability
3. Multi-language support
4. Social media sharing
5. Referral system
6. Loyalty program
7. Gift tickets
8. Group discounts
9. Event calendar
10. Search and filtering

## Deliverables
1. Complete Spring Boot backend with all APIs
2. Complete React.js frontend with all pages
3. Database schema and migration scripts
4. API documentation (Swagger)
5. README with setup instructions
6. Docker configuration files
7. Sample data/seeding scripts
8. Unit tests
9. Deployment guide

