# TicketGo - Ticket Sales & QR Code System - Project Structure

## Project Name
**TicketGo**

## Short Description
A comprehensive ticket sales platform with QR code generation and anti-counterfeiting features. TicketGo enables event organizers to sell tickets online, generate secure QR codes for each ticket, and validate tickets at entry points with fraud prevention measures. The system includes event management, ticket sales, payment processing, QR code validation, and comprehensive analytics.

## Project Structure

```
TicketGo/
│
├── backend/                          # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── ticketgo/
│   │   │   │           ├── TicketGoApplication.java
│   │   │   │           ├── config/                  # Configuration classes
│   │   │   │           │   ├── SecurityConfig.java
│   │   │   │           │   ├── JwtConfig.java
│   │   │   │           │   ├── CorsConfig.java
│   │   │   │           │   ├── SwaggerConfig.java
│   │   │   │           │   └── QRCodeConfig.java
│   │   │   │           ├── controller/              # REST Controllers
│   │   │   │           │   ├── AuthController.java
│   │   │   │           │   ├── UserController.java
│   │   │   │           │   ├── EventController.java
│   │   │   │           │   ├── VenueController.java
│   │   │   │           │   ├── TicketTypeController.java
│   │   │   │           │   ├── TicketController.java
│   │   │   │           │   ├── OrderController.java
│   │   │   │           │   ├── PaymentController.java
│   │   │   │           │   ├── ValidationController.java
│   │   │   │           │   ├── BlacklistController.java
│   │   │   │           │   └── AnalyticsController.java
│   │   │   │           ├── service/                 # Business Logic
│   │   │   │           │   ├── AuthService.java
│   │   │   │           │   ├── UserService.java
│   │   │   │           │   ├── EventService.java
│   │   │   │           │   ├── VenueService.java
│   │   │   │           │   ├── TicketTypeService.java
│   │   │   │           │   ├── TicketService.java
│   │   │   │           │   ├── OrderService.java
│   │   │   │           │   ├── PaymentService.java
│   │   │   │           │   ├── QRCodeService.java
│   │   │   │           │   ├── ValidationService.java
│   │   │   │           │   ├── BlacklistService.java
│   │   │   │           │   ├── AnalyticsService.java
│   │   │   │           │   └── NotificationService.java
│   │   │   │           ├── repository/              # Data Access Layer
│   │   │   │           │   ├── UserRepository.java
│   │   │   │           │   ├── EventRepository.java
│   │   │   │           │   ├── VenueRepository.java
│   │   │   │           │   ├── TicketTypeRepository.java
│   │   │   │           │   ├── TicketRepository.java
│   │   │   │           │   ├── OrderRepository.java
│   │   │   │           │   ├── OrderItemRepository.java
│   │   │   │           │   ├── PaymentRepository.java
│   │   │   │           │   ├── ValidationRepository.java
│   │   │   │           │   └── BlacklistRepository.java
│   │   │   │           ├── model/                   # Entity Models
│   │   │   │           │   ├── User.java
│   │   │   │           │   ├── Event.java
│   │   │   │           │   ├── Venue.java
│   │   │   │           │   ├── TicketType.java
│   │   │   │           │   ├── Ticket.java
│   │   │   │           │   ├── Order.java
│   │   │   │           │   ├── OrderItem.java
│   │   │   │           │   ├── Payment.java
│   │   │   │           │   ├── Validation.java
│   │   │   │           │   └── Blacklist.java
│   │   │   │           ├── dto/                     # Data Transfer Objects
│   │   │   │           │   ├── request/
│   │   │   │           │   │   ├── LoginRequest.java
│   │   │   │           │   │   ├── RegisterRequest.java
│   │   │   │           │   │   ├── EventRequest.java
│   │   │   │           │   │   ├── OrderRequest.java
│   │   │   │           │   │   └── ValidationRequest.java
│   │   │   │           │   ├── response/
│   │   │   │           │   │   ├── AuthResponse.java
│   │   │   │           │   │   ├── EventResponse.java
│   │   │   │           │   │   ├── TicketResponse.java
│   │   │   │           │   │   ├── OrderResponse.java
│   │   │   │           │   │   ├── QRCodeResponse.java
│   │   │   │           │   │   └── ValidationResponse.java
│   │   │   │           │   └── DashboardResponse.java
│   │   │   │           ├── security/                # Security Components
│   │   │   │           │   ├── JwtTokenProvider.java
│   │   │   │           │   ├── JwtAuthenticationFilter.java
│   │   │   │           │   ├── UserDetailsServiceImpl.java
│   │   │   │           │   └── SecurityUser.java
│   │   │   │           ├── exception/               # Exception Handling
│   │   │   │           │   ├── GlobalExceptionHandler.java
│   │   │   │           │   ├── ResourceNotFoundException.java
│   │   │   │           │   ├── BadRequestException.java
│   │   │   │           │   └── UnauthorizedException.java
│   │   │   │           ├── util/                    # Utilities
│   │   │   │           │   ├── QRCodeGenerator.java
│   │   │   │           │   ├── QRCodeValidator.java
│   │   │   │           │   ├── HashGenerator.java
│   │   │   │           │   └── DateUtil.java
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       ├── application-dev.yml
│   │   │       ├── application-prod.yml
│   │   │       └── db/
│   │   │           └── migration/                   # Flyway migrations
│   │   │               ├── V1__Initial_schema.sql
│   │   │               ├── V2__Seed_data.sql
│   │   │               └── ...
│   │   └── test/
│   │       └── java/
│   │           └── com/
│   │               └── ticketgo/
│   │                   └── service/
│   │                       └── TicketServiceTest.java
│   ├── pom.xml
│   └── Dockerfile
│
├── frontend/                          # React.js Frontend
│   ├── public/
│   │   ├── index.html
│   │   └── favicon.ico
│   ├── src/
│   │   ├── components/               # Reusable Components
│   │   │   ├── common/
│   │   │   │   ├── Header.tsx
│   │   │   │   ├── Sidebar.tsx
│   │   │   │   ├── Footer.tsx
│   │   │   │   ├── LoadingSpinner.tsx
│   │   │   │   ├── ErrorBoundary.tsx
│   │   │   │   ├── DataTable.tsx
│   │   │   │   └── ConfirmDialog.tsx
│   │   │   ├── event/
│   │   │   │   ├── EventCard.tsx
│   │   │   │   ├── EventForm.tsx
│   │   │   │   ├── EventList.tsx
│   │   │   │   └── EventDetail.tsx
│   │   │   ├── ticket/
│   │   │   │   ├── TicketCard.tsx
│   │   │   │   ├── QRCodeDisplay.tsx
│   │   │   │   ├── TicketList.tsx
│   │   │   │   └── TicketPurchase.tsx
│   │   │   ├── validation/
│   │   │   │   ├── QRScanner.tsx
│   │   │   │   ├── ValidationResult.tsx
│   │   │   │   └── ValidationHistory.tsx
│   │   │   └── analytics/
│   │   │       ├── SalesChart.tsx
│   │   │       ├── RevenueChart.tsx
│   │   │       └── KPICard.tsx
│   │   ├── pages/                     # Page Components
│   │   │   ├── Login.tsx
│   │   │   ├── Dashboard.tsx
│   │   │   ├── Events/
│   │   │   │   ├── EventListPage.tsx
│   │   │   │   ├── EventDetailPage.tsx
│   │   │   │   └── EventFormPage.tsx
│   │   │   ├── Tickets/
│   │   │   │   ├── TicketListPage.tsx
│   │   │   │   ├── TicketDetailPage.tsx
│   │   │   │   └── TicketPurchasePage.tsx
│   │   │   ├── Orders/
│   │   │   │   ├── OrderListPage.tsx
│   │   │   │   └── OrderDetailPage.tsx
│   │   │   ├── Validation/
│   │   │   │   ├── ValidationPage.tsx
│   │   │   │   └── ValidationHistoryPage.tsx
│   │   │   ├── Analytics/
│   │   │   │   ├── AnalyticsDashboard.tsx
│   │   │   │   └── SalesReportPage.tsx
│   │   │   └── Settings/
│   │   │       ├── UserProfile.tsx
│   │   │       └── SystemSettings.tsx
│   │   ├── api/                       # API Clients
│   │   │   ├── axiosConfig.ts
│   │   │   ├── authApi.ts
│   │   │   ├── eventApi.ts
│   │   │   ├── ticketApi.ts
│   │   │   ├── orderApi.ts
│   │   │   ├── validationApi.ts
│   │   │   └── analyticsApi.ts
│   │   ├── hooks/                     # Custom Hooks
│   │   │   ├── useAuth.ts
│   │   │   ├── useEvent.ts
│   │   │   ├── useTicket.ts
│   │   │   └── useValidation.ts
│   │   ├── context/                   # React Context
│   │   │   ├── AuthContext.tsx
│   │   │   └── ThemeContext.tsx
│   │   ├── utils/                     # Utilities
│   │   │   ├── constants.ts
│   │   │   ├── formatters.ts
│   │   │   ├── validators.ts
│   │   │   └── helpers.ts
│   │   ├── types/                     # TypeScript Types
│   │   │   ├── user.types.ts
│   │   │   ├── event.types.ts
│   │   │   ├── ticket.types.ts
│   │   │   └── api.types.ts
│   │   ├── routes/                    # Routing
│   │   │   └── AppRoutes.tsx
│   │   ├── App.tsx
│   │   └── index.tsx
│   ├── package.json
│   ├── tsconfig.json
│   ├── vite.config.ts
│   └── Dockerfile
│
├── docker-compose.yml                 # Docker Compose for local development
├── .gitignore
├── README.md
└── LICENSE

```

## Database Schema Flow

```
┌─────────────┐
│    User     │
└──────┬──────┘
       │
       │ (user_id)
       │
       ▼
┌──────────────┐      ┌──────────────────┐
│    Order     │◄─────┤   OrderItem      │
└──────┬───────┘      └──────────────────┘
       │                      │
       │ (order_id)           │ (ticket_type_id)
       │                      │
       ▼                      ▼
┌──────────────┐      ┌──────────────┐      ┌──────────────┐
│   Payment    │      │ TicketType   │      │    Ticket    │
└──────────────┘      └──────┬───────┘      └──────┬───────┘
                               │                     │
                               │ (event_id)          │ (ticket_id)
                               │                     │
                               ▼                     ▼
                        ┌──────────────┐      ┌──────────────┐
                        │    Event     │      │  Validation   │
                        └──────┬───────┘      └──────────────┘
                               │
                               │ (venue_id)
                               │
                               ▼
                        ┌──────────────┐
                        │    Venue     │
                        └──────────────┘

┌──────────────┐
│  Blacklist   │ (references Ticket)
└──────────────┘
```

## Key Relationships

1. **User** → **Order** (One-to-Many)
2. **Event** → **TicketType** (One-to-Many)
3. **Event** → **Venue** (Many-to-One)
4. **TicketType** → **Ticket** (One-to-Many)
5. **Order** → **OrderItem** (One-to-Many)
6. **OrderItem** → **TicketType** (Many-to-One)
7. **Order** → **Payment** (One-to-Many)
8. **Ticket** → **Validation** (One-to-Many)
9. **Ticket** → **Blacklist** (One-to-One, optional)

## Technology Stack Summary

### Backend
- Spring Boot 3.2+
- Java 17+
- PostgreSQL 15+
- Spring Security + JWT
- Spring Data JPA
- Flyway (Database Migration)
- ZXing (QR Code Generation)
- Lombok
- SpringDoc OpenAPI

### Frontend
- React 18+
- TypeScript
- Material-UI (MUI)
- Redux Toolkit or Context API
- Axios
- qrcode.react (QR Code Display)
- Recharts
- React Router v6
- Vite

### DevOps
- Docker & Docker Compose
- Maven (Backend)
- npm/yarn (Frontend)

