# TicketGo - Ticket Sales & QR Code System

## Overview

**TicketGo** is a comprehensive ticket sales platform with QR code generation and anti-counterfeiting features. The system enables event organizers to sell tickets online, generate secure QR codes for each ticket, and validate tickets at entry points with advanced fraud prevention measures.

## Features

### 🎫 Event Management
- Complete CRUD operations for events and venues
- Event details (name, description, date, time, location)
- Venue information and capacity management
- Event categories and status tracking
- Event image upload

### 🎟️ Ticket Management
- Multiple ticket types (VIP, Standard, Student, etc.)
- Dynamic pricing and discount management
- Ticket inventory tracking
- Ticket status management (available, sold, used, cancelled)
- Ticket transfer functionality

### 📱 QR Code System
- Unique QR code generation for each ticket
- Cryptographic hash-based anti-counterfeiting
- QR code validation with real-time database checks
- Duplicate detection and fraud prevention
- QR code expiration handling

### 💳 Purchase & Payment
- Shopping cart functionality
- Secure checkout process
- Payment integration support
- Order management
- Receipt generation
- Email confirmation with QR codes

### ✅ Ticket Validation
- QR code scanning interface
- Real-time validation against database
- Anti-counterfeiting checks:
  - Hash verification
  - Database lookup
  - Timestamp validation
  - Duplicate detection
- Validation history logging
- Entry/exit tracking

### 👥 User Management
- JWT-based authentication
- Role-based access control (Admin, Event Manager, Staff, Customer)
- User profile management
- Password reset functionality

### 📊 Analytics & Reporting
- Sales reports (daily, weekly, monthly)
- Revenue analytics
- Ticket sales statistics
- Popular events analysis
- Visitor statistics
- Validation reports
- Export to PDF/Excel

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.2+
- **Language**: Java 17+
- **Database**: PostgreSQL 15+
- **Security**: Spring Security + JWT
- **QR Code**: ZXing Library
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Build Tool**: Maven

### Frontend
- **Framework**: React 18+ with TypeScript
- **UI Library**: Material-UI (MUI)
- **State Management**: Redux Toolkit
- **HTTP Client**: Axios
- **QR Code**: qrcode.react
- **Charts**: Recharts
- **Build Tool**: Vite

## Project Structure

```
TicketGo/
├── backend/          # Spring Boot backend application
├── frontend/         # React.js frontend application
├── docker-compose.yml
└── README.md
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Node.js 18+ and npm/yarn
- PostgreSQL 15+
- Maven 3.8+
- Docker & Docker Compose (optional)

### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Configure database in `src/main/resources/application.yml`

3. Run database migrations:
```bash
mvn flyway:migrate
```

4. Build and run:
```bash
mvn clean install
mvn spring-boot:run
```

Backend will run on `http://localhost:8080`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start development server:
```bash
npm run dev
```

Frontend will run on `http://localhost:3000`

### Docker Setup

1. Start all services:
```bash
docker-compose up -d
```

2. Access:
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080
   - Swagger UI: http://localhost:8080/swagger-ui.html

## API Documentation

Once the backend is running, access Swagger UI at:
- http://localhost:8080/swagger-ui.html

## Default Credentials

- **Admin**: admin@example.com / admin123
- **Event Manager**: manager@example.com / manager123
- **Staff**: staff@example.com / staff123
- **Customer**: customer@example.com / customer123

## QR Code Security

Each ticket includes:
- Unique ticket identifier
- Cryptographic hash (SHA-256)
- Event and order information
- Purchase timestamp
- Validation status tracking

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.

## Contact

For questions or support, please open an issue in the repository.

