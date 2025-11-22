package com.moviebooking.controller;

import com.moviebooking.model.Booking;
import com.moviebooking.model.Showtime;
import com.moviebooking.service.BookingService;
import com.moviebooking.service.ShowtimeService;
import com.moviebooking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/bookings")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private ShowtimeService showtimeService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/new/{showtimeId}")
    public String showBookingForm(@PathVariable Long showtimeId, Model model) {
        Showtime showtime = showtimeService.getShowtimeById(showtimeId)
                .orElseThrow(() -> new IllegalArgumentException("Showtime not found"));
        model.addAttribute("showtime", showtime);
        model.addAttribute("maxSeats", showtime.getAvailableSeats());
        return "booking-form";
    }
    
    @PostMapping("/create")
    public String createBooking(@RequestParam Long showtimeId,
                               @RequestParam Integer bookedSeats,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            Long userId = userService.findByEmail(email)
                    .orElseThrow(() -> new IllegalArgumentException("User not found"))
                    .getId();
            
            Booking booking = bookingService.createBooking(userId, showtimeId, bookedSeats);
            redirectAttributes.addFlashAttribute("success", "Booking confirmed! Booking ID: " + booking.getId());
            return "redirect:/bookings/my-bookings";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/bookings/new/" + showtimeId;
        }
    }
    
    @GetMapping("/my-bookings")
    public String myBookings(Authentication authentication, Model model) {
        String email = authentication.getName();
        Long userId = userService.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"))
                .getId();
        
        List<Booking> bookings = bookingService.getUserBookings(userId);
        model.addAttribute("bookings", bookings);
        return "my-bookings";
    }
    
    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookingService.cancelBooking(id);
            redirectAttributes.addFlashAttribute("success", "Booking cancelled successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/bookings/my-bookings";
    }
}

