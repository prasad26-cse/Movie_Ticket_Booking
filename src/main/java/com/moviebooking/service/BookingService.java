package com.moviebooking.service;

import com.moviebooking.model.Booking;
import com.moviebooking.model.Showtime;
import com.moviebooking.model.User;
import com.moviebooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private ShowtimeService showtimeService;
    
    @Autowired
    private UserService userService;
    
    private static final double PRICE_PER_SEAT = 10.0;
    
    public Booking createBooking(Long userId, Long showtimeId, Integer bookedSeats) {
        User user = userService.findById(userId);
        Showtime showtime = showtimeService.getShowtimeById(showtimeId)
                .orElseThrow(() -> new IllegalArgumentException("Showtime not found"));
        
        if (!showtime.hasAvailableSeats(bookedSeats)) {
            throw new IllegalStateException("Not enough available seats");
        }
        
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShowtime(showtime);
        booking.setBookedSeats(bookedSeats);
        booking.setTotalPrice(bookedSeats * PRICE_PER_SEAT);
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        
        showtime.bookSeats(bookedSeats);
        showtimeService.saveShowtime(showtime);
        
        return bookingRepository.save(booking);
    }
    
    public List<Booking> getUserBookings(Long userId) {
        User user = userService.findById(userId);
        return bookingRepository.findByUserOrderByBookingTimeDesc(user);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        
        booking.cancel();
        bookingRepository.save(booking);
    }
}

