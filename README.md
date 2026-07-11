# HIS Backend API

Hill Country International School Backend REST API built with Spring Boot.

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** (JWT Authentication)
- **Spring Data JPA**
- **PostgreSQL** (Neon Database)
- **Maven**

## Features

- JWT-based authentication and authorization
- RESTful API endpoints for all school content management
- Admin panel integration
- CORS configuration for Angular frontend
- File upload support
- Database migrations with JPA

## Database Schema

### Tables
- `users` - Admin user accounts
- `news` - News and articles
- `announcements` - School announcements
- `gallery` - Image gallery
- `school_info` - General school information
- `contact_messages` - Contact form submissions
- `facilities` - School facilities
- `downloads` - Downloadable files
- `achievements` - School achievements

## API Endpoints

### Authentication
- `POST /api/v1/auth/login` - User login
- `POST /api/v1/auth/register` - User registration

### Public Endpoints
- `GET /api/v1/public/news` - Get published news
- `GET /api/v1/public/announcements` - Get active announcements
- `GET /api/v1/public/gallery` - Get active gallery items
- `GET /api/v1/public/school-info` - Get school information
- `GET /api/v1/public/facilities` - Get school facilities
- `GET /api/v1/public/downloads` - Get downloadable files
- `GET /api/v1/public/achievements` - Get school achievements
- `POST /api/v1/public/contact` - Submit contact form

### Admin Endpoints (Requires Authentication)
- `GET /api/v1/admin/news` - Get all news
- `POST /api/v1/admin/news` - Create news
- `PUT /api/v1/admin/news/{id}` - Update news
- `DELETE /api/v1/admin/news/{id}` - Delete news
- Similar CRUD operations for announcements, gallery, school info, facilities, downloads, achievements, and contact messages

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- PostgreSQL database (Neon recommended)

### Configuration

1. Clone the repository:
```bash
git clone <repository-url>
cd HIS-backend
```

2. Configure database connection in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://your-neon-host/neondb?sslmode=require
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Configure JWT secret:
```properties
jwt.secret=your-secret-key-here
jwt.expiration=86400000
```

### Running the Application

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

### Default Admin User

After first run, you'll need to create an admin user via the registration endpoint or directly in the database:
```json
{
  "username": "admin",
  "email": "admin@his.edu",
  "password": "your-password"
}
```

## Development

### Project Structure
```
src/main/java/com/his/hisbackend/
├── config/          # Security and configuration
├── controller/      # REST controllers
├── model/          # JPA entities
├── repository/     # JPA repositories
├── security/       # JWT and security
└── service/        # Business logic
```

### Adding New Endpoints

1. Create entity in `model/`
2. Create repository interface in `repository/`
3. Create service class in `service/`
4. Create controller in `controller/`
5. Update security configuration if needed

## Testing

Run tests with:
```bash
mvn test
```

## Deployment

### Build for Production
```bash
mvn clean package -Pprod
```

The JAR file will be created in `target/` directory.

### Environment Variables
- `DATABASE_URL`
- `DATABASE_USERNAME`
- `DATABASE_PASSWORD`
- `JWT_SECRET`

## License

This project is proprietary to Hill Country International School.
