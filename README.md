# 🎬 Movie Ticket Booking System

A full-featured Movie Ticket Booking System built with Spring Boot, Thymeleaf, and MySQL. This application provides separate authentication for Admin and Users, allowing admins to manage movies and showtimes while users can browse movies, select seats, and book tickets.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [Default Credentials](#default-credentials)
- [API Endpoints](#api-endpoints)
- [Usage Guide](#usage-guide)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### 👤 User Features
- **User Registration & Login**: Secure registration and authentication system
- **Browse Movies**: View all available movies with details
- **Search Movies**: Search movies by title
- **View Showtimes**: See available showtimes for each movie
- **Seat Selection**: Visual seat selection grid while booking
- **Book Tickets**: Book multiple seats for a showtime
- **Booking History**: View all past and current bookings
- **Cancel Bookings**: Cancel confirmed bookings (seats are released automatically)

### 🔐 Admin Features
- **Admin Dashboard**: Overview of movies, showtimes, and bookings
- **Movie Management**: 
  - Add new movies
  - Edit existing movies
  - Delete movies
- **Showtime Management**:
  - Create showtimes for movies
  - Edit showtimes
  - Delete showtimes
- **View All Bookings**: See all bookings made by users
- **User Management**: View user information

### 🔒 Security Features
- Spring Security integration
- Role-based access control (ADMIN/USER)
- Password encryption using BCrypt
- Secure session management
- CSRF protection

## 🛠 Technologies Used

### Backend
- **Java 17**: Programming language
- **Spring Boot 3.2.0**: Application framework
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Database access layer
- **Hibernate**: ORM framework
- **MySQL 8.0**: Relational database
- **Lombok**: Reduces boilerplate code

### Frontend
- **Thymeleaf**: Server-side template engine
- **Bootstrap 5.3.0**: CSS framework
- **Bootstrap Icons**: Icon library
- **JavaScript**: Client-side scripting

### Build Tool
- **Gradle 9.2.1**: Build automation tool

### Development Tools
- **Spring Boot DevTools**: Development utilities
- **H2 Database**: Testing database (optional)

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

1. **Java Development Kit (JDK) 17 or higher**
   ```bash
   java -version
   ```

2. **MySQL Server 8.0 or higher**
   - MySQL should be running on `localhost:3306`
   - Root user password should be set (default: `Prasad`)

3. **Gradle 8.0+** (or use Gradle Wrapper included in project)

4. **IDE** (Optional but recommended)
   - IntelliJ IDEA
   - Eclipse
   - VS Code

## 📁 Project Structure

```
Movie-Booking-System/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── moviebooking/
│   │   │           ├── MovieBookingApplication.java
│   │   │           ├── config/
│   │   │           │   ├── SecurityConfig.java
│   │   │           │   ├── DataInitializer.java
│   │   │           │   └── DatabaseInitializer.java
│   │   │           ├── controller/
│   │   │           │   ├── AuthController.java
│   │   │           │   ├── MovieController.java
│   │   │           │   ├── ShowtimeController.java
│   │   │           │   ├── BookingController.java
│   │   │           │   └── AdminController.java
│   │   │           ├── service/
│   │   │           │   ├── UserService.java
│   │   │           │   ├── CustomUserDetailsService.java
│   │   │           │   ├── MovieService.java
│   │   │           │   ├── ShowtimeService.java
│   │   │           │   └── BookingService.java
│   │   │           ├── model/
│   │   │           │   ├── User.java
│   │   │           │   ├── Movie.java
│   │   │           │   ├── Showtime.java
│   │   │           │   └── Booking.java
│   │   │           └── repository/
│   │   │               ├── UserRepository.java
│   │   │               ├── MovieRepository.java
│   │   │               ├── ShowtimeRepository.java
│   │   │               └── BookingRepository.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── schema.sql
│   │       └── templates/
│   │           ├── login.html
│   │           ├── register.html
│   │           ├── movies.html
│   │           ├── movie-detail.html
│   │           ├── showtimes.html
│   │           ├── booking-form.html
│   │           ├── my-bookings.html
│   │           ├── admin-dashboard.html
│   │           ├── admin-movies.html
│   │           ├── admin-showtimes.html
│   │           ├── admin-bookings.html
│   │           ├── movie-form.html
│   │           └── showtime-form.html
│   └── test/
│       └── java/
│
├── build.gradle
├── gradle.properties
├── settings.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

## 🗄️ Database Schema

The application uses MySQL database named `movie_booking` with the following tables:

### Users Table
```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'USER'
);
```

### Movies Table
```sql
CREATE TABLE movies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    duration INT NOT NULL,
    release_date DATE,
    genre VARCHAR(100),
    language VARCHAR(50),
    poster_url VARCHAR(500)
);
```

### Showtimes Table
```sql
CREATE TABLE showtimes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id BIGINT NOT NULL,
    show_date DATE NOT NULL,
    start_time TIME NOT NULL,
    available_seats INT NOT NULL DEFAULT 50,
    FOREIGN KEY (movie_id) REFERENCES movies(id) ON DELETE CASCADE
);
```

### Bookings Table
```sql
CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    showtime_id BIGINT NOT NULL,
    booked_seats INT NOT NULL,
    total_price DOUBLE NOT NULL,
    booking_time DATETIME NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'CONFIRMED',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (showtime_id) REFERENCES showtimes(id) ON DELETE CASCADE
);
```

## 🚀 Installation & Setup

### Step 1: Clone the Repository
```bash
git clone <repository-url>
cd Movie-Booking-System
```

### Step 2: Configure MySQL Database

1. **Start MySQL Server**
   ```bash
   # Windows
   net start MySQL80
   
   # Linux/Mac
   sudo systemctl start mysql
   ```

2. **Login to MySQL**
   ```bash
   mysql -u root -p
   # Enter password: Prasad
   ```

3. **Create Database** (Optional - will be created automatically)
   ```sql
   CREATE DATABASE IF NOT EXISTS movie_booking;
   USE movie_booking;
   ```

### Step 3: Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/movie_booking?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=Prasad  # Change if your MySQL password is different

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Important**: Change the MySQL password if it's different from `Prasad`.

## ⚙️ Configuration

### Application Properties

Key configuration in `application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/movie_booking?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=Prasad

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Thymeleaf
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
```

### Security Configuration

- **Password Encoding**: BCrypt (10 rounds)
- **Session Management**: HTTP Session
- **CSRF Protection**: Enabled
- **Role-based Access**: ADMIN and USER roles

## 🏃 Running the Application

### Method 1: Using Gradle Wrapper (Recommended)

**Windows:**
```bash
.\gradlew.bat bootRun
```

**Linux/Mac:**
```bash
./gradlew bootRun
```

### Method 2: Build and Run JAR

```bash
# Build the project
.\gradlew.bat build

# Run the JAR file
java -jar build/libs/Movie-Booking-System-1.0.0.jar
```

### Method 3: Using IDE

1. Open the project in your IDE (IntelliJ IDEA, Eclipse, etc.)
2. Wait for Gradle to sync dependencies
3. Locate `MovieBookingApplication.java`
4. Right-click and select "Run" or "Debug"

### Application Startup

When the application starts successfully, you should see:

```
Started MovieBookingApplication in X.XXX seconds
Checking database tables...
✓ 'users' table exists
✓ 'movies' table exists
✓ 'showtimes' table exists
✓ 'bookings' table exists
Database initialization completed successfully.
Default admin user created: admin@moviebooking.com / admin123
```

### Access the Application

Open your browser and navigate to:
```
http://localhost:8080
```

## 🔑 Default Credentials

### Admin Account
- **Email**: `admin@moviebooking.com`
- **Password**: `admin123`
- **Role**: ADMIN

**Note**: The admin user is automatically created on first application startup.

### User Account
- Register a new account through the registration page
- Or use any email/password combination to create a new user

## 📡 API Endpoints

### Public Endpoints
- `GET /` - Redirects to movies page
- `GET /login` - Login page
- `GET /register` - Registration page
- `POST /register` - Register new user
- `POST /login` - Authenticate user

### User Endpoints (Requires Authentication)
- `GET /movies` - List all movies
- `GET /movies/{id}` - View movie details
- `GET /showtimes/movie/{movieId}` - Get showtimes for a movie
- `GET /bookings/new/{showtimeId}` - Booking form
- `POST /bookings/create` - Create booking
- `GET /bookings/my-bookings` - User's booking history
- `POST /bookings/cancel/{id}` - Cancel booking

### Admin Endpoints (Requires ADMIN Role)
- `GET /admin` - Admin dashboard
- `GET /admin/movies` - Manage movies
- `GET /admin/movies/new` - Add movie form
- `POST /admin/movies` - Save movie
- `GET /admin/movies/edit/{id}` - Edit movie form
- `POST /admin/movies/delete/{id}` - Delete movie
- `GET /admin/showtimes` - Manage showtimes
- `GET /admin/showtimes/new` - Add showtime form
- `POST /admin/showtimes` - Save showtime
- `GET /admin/showtimes/edit/{id}` - Edit showtime form
- `POST /admin/showtimes/update/{id}` - Update showtime
- `POST /admin/showtimes/delete/{id}` - Delete showtime
- `GET /admin/bookings` - View all bookings

## 📖 Usage Guide

### For Users

1. **Register/Login**
   - Click "Register" to create a new account
   - Or login with existing credentials

2. **Browse Movies**
   - View all available movies on the home page
   - Use the search bar to find specific movies
   - Click "View Details" to see movie information

3. **Book Tickets**
   - Click "View Showtimes" on a movie
   - Select a showtime
   - Enter number of seats (or use visual seat selector)
   - Click "Confirm Booking"
   - View booking confirmation

4. **Manage Bookings**
   - Go to "My Bookings" to see all your bookings
   - Cancel confirmed bookings if needed

### For Admins

1. **Login as Admin**
   - Use admin credentials: `admin@moviebooking.com` / `admin123`
   - You'll be redirected to the admin dashboard

2. **Manage Movies**
   - Click "Manage Movies" or "Add Movie"
   - Fill in movie details (title, description, duration, etc.)
   - Save the movie
   - Edit or delete movies as needed

3. **Manage Showtimes**
   - Click "Manage Showtimes" or "Add Showtime"
   - Select a movie
   - Set show date, time, and available seats
   - Save the showtime

4. **View Bookings**
   - Click "View Bookings" to see all user bookings
   - View booking details including user, movie, seats, and status

## 🔧 Troubleshooting

### Issue: Database Connection Error

**Error**: `Communications link failure` or `Access denied`

**Solution**:
1. Verify MySQL is running:
   ```bash
   # Windows
   net start MySQL80
   
   # Check MySQL status
   mysql -u root -p
   ```

2. Check `application.properties`:
   - Verify database URL is correct
   - Check username and password
   - Ensure database name is `movie_booking`

3. Grant permissions (if needed):
   ```sql
   GRANT ALL PRIVILEGES ON movie_booking.* TO 'root'@'localhost';
   FLUSH PRIVILEGES;
   ```

### Issue: Tables Not Created

**Error**: `Table 'movie_booking.showtimes' doesn't exist`

**Solution**:
1. Check `spring.jpa.hibernate.ddl-auto=update` in `application.properties`
2. Restart the application
3. The `DatabaseInitializer` will create tables automatically
4. Check console logs for table creation messages

### Issue: Port 8080 Already in Use

**Error**: `Port 8080 is already in use`

**Solution**:
1. Change port in `application.properties`:
   ```properties
   server.port=8081
   ```
2. Or stop the process using port 8080:
   ```bash
   # Windows
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   
   # Linux/Mac
   lsof -ti:8080 | xargs kill -9
   ```

### Issue: Gradle Build Fails

**Error**: `Failed to notify dependency resolution listener`

**Solution**:
1. Update Gradle wrapper:
   ```bash
   .\gradlew.bat wrapper --gradle-version 9.2.1
   ```

2. Clean and rebuild:
   ```bash
   .\gradlew.bat clean build
   ```

3. Clear Gradle cache:
   ```bash
   .\gradlew.bat --stop
   Remove-Item -Recurse -Force .gradle
   ```

### Issue: Template Parsing Error

**Error**: `TemplateInputException` or `ParseException`

**Solution**:
1. Ensure all Thymeleaf templates are in `src/main/resources/templates/`
2. Check for syntax errors in HTML templates
3. Verify Thymeleaf dependencies in `build.gradle`

### Issue: Authentication Not Working

**Error**: `Access Denied` or login fails

**Solution**:
1. Verify admin user exists in database
2. Check password encoding (should be BCrypt)
3. Clear browser cookies and try again
4. Check Spring Security configuration in `SecurityConfig.java`

## 🧪 Testing

### Manual Testing

1. **Test User Registration**
   - Register a new user
   - Verify user can login
   - Check user role is set to "USER"

2. **Test Admin Login**
   - Login with admin credentials
   - Verify access to admin dashboard

3. **Test Movie Management**
   - Add a movie as admin
   - Edit the movie
   - Delete the movie

4. **Test Booking Flow**
   - Login as user
   - Browse movies
   - Select showtime
   - Book tickets
   - View booking history
   - Cancel booking

### Database Testing

Connect to MySQL and verify:
```sql
USE movie_booking;

-- Check tables
SHOW TABLES;

-- Check users
SELECT * FROM users;

-- Check movies
SELECT * FROM movies;

-- Check showtimes
SELECT * FROM showtimes;

-- Check bookings
SELECT * FROM bookings;
```

## 📝 Development Notes

### Adding New Features

1. **Add New Entity**:
   - Create model class in `model/` package
   - Create repository interface in `repository/` package
   - Create service class in `service/` package
   - Create controller in `controller/` package
   - Add Thymeleaf template in `templates/` directory

2. **Modify Security**:
   - Edit `SecurityConfig.java` for access rules
   - Update `CustomUserDetailsService.java` for authentication

3. **Database Changes**:
   - Modify entity classes
   - Hibernate will update schema automatically (if `ddl-auto=update`)
   - Or manually update database schema

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Movie Booking System**
- Built with Spring Boot
- Version: 1.0.0

## 🙏 Acknowledgments

- Spring Boot Team
- Bootstrap Team
- Thymeleaf Team
- MySQL Community

## 📞 Support

For issues, questions, or contributions:
- Open an issue on GitHub
- Check existing issues for solutions
- Review the troubleshooting section

---

**Happy Coding! 🎬🎫**

