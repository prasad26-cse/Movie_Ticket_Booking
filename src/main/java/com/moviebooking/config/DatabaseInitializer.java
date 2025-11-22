package com.moviebooking.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

@Component
@Order(1)
public class DatabaseInitializer implements CommandLineRunner {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public void run(String... args) throws Exception {
        try {
            System.out.println("Checking database tables...");
            
            // Check if tables exist and create them if they don't
            if (!tableExists("users")) {
                createUsersTable();
                System.out.println("✓ Created 'users' table");
            } else {
                System.out.println("✓ 'users' table exists");
            }
            
            if (!tableExists("movies")) {
                createMoviesTable();
                System.out.println("✓ Created 'movies' table");
            } else {
                System.out.println("✓ 'movies' table exists");
            }
            
            if (!tableExists("showtimes")) {
                createShowtimesTable();
                System.out.println("✓ Created 'showtimes' table");
            } else {
                System.out.println("✓ 'showtimes' table exists");
            }
            
            if (!tableExists("bookings")) {
                createBookingsTable();
                System.out.println("✓ Created 'bookings' table");
            } else {
                System.out.println("✓ 'bookings' table exists");
            }
            
            System.out.println("Database initialization completed successfully.");
        } catch (Exception e) {
            System.err.println("✗ Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private boolean tableExists(String tableName) {
        try (Connection connection = jdbcTemplate.getDataSource().getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet tables = metaData.getTables(null, null, tableName, null);
            boolean exists = tables.next();
            tables.close();
            return exists;
        } catch (Exception e) {
            System.err.println("Error checking table existence: " + e.getMessage());
            return false;
        }
    }
    
    private void createUsersTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "email VARCHAR(255) NOT NULL UNIQUE, " +
                "password VARCHAR(255) NOT NULL, " +
                "name VARCHAR(255) NOT NULL, " +
                "role VARCHAR(50) NOT NULL DEFAULT 'USER'" +
                ")";
        jdbcTemplate.execute(sql);
    }
    
    private void createMoviesTable() {
        String sql = "CREATE TABLE IF NOT EXISTS movies (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255) NOT NULL, " +
                "description TEXT, " +
                "duration INT NOT NULL, " +
                "release_date DATE, " +
                "genre VARCHAR(100), " +
                "language VARCHAR(50), " +
                "poster_url VARCHAR(500)" +
                ")";
        jdbcTemplate.execute(sql);
    }
    
    private void createShowtimesTable() {
        String sql = "CREATE TABLE IF NOT EXISTS showtimes (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "movie_id BIGINT NOT NULL, " +
                "show_date DATE NOT NULL, " +
                "start_time TIME NOT NULL, " +
                "available_seats INT NOT NULL DEFAULT 50, " +
                "FOREIGN KEY (movie_id) REFERENCES movies(id) ON DELETE CASCADE" +
                ")";
        jdbcTemplate.execute(sql);
    }
    
    private void createBookingsTable() {
        String sql = "CREATE TABLE IF NOT EXISTS bookings (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "user_id BIGINT NOT NULL, " +
                "showtime_id BIGINT NOT NULL, " +
                "booked_seats INT NOT NULL, " +
                "total_price DOUBLE NOT NULL, " +
                "booking_time DATETIME NOT NULL, " +
                "status VARCHAR(50) NOT NULL DEFAULT 'CONFIRMED', " +
                "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE, " +
                "FOREIGN KEY (showtime_id) REFERENCES showtimes(id) ON DELETE CASCADE" +
                ")";
        jdbcTemplate.execute(sql);
    }
}

