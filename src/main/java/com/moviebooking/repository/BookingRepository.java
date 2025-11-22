package com.moviebooking.repository;

import com.moviebooking.model.Booking;
import com.moviebooking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserOrderByBookingTimeDesc(User user);
    List<Booking> findByShowtimeId(Long showtimeId);
    boolean existsByUserIdAndShowtimeId(Long userId, Long showtimeId);
}
