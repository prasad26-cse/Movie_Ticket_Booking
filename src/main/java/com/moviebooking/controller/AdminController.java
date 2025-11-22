package com.moviebooking.controller;

import com.moviebooking.model.Booking;
import com.moviebooking.model.Movie;
import com.moviebooking.model.Showtime;
import com.moviebooking.service.BookingService;
import com.moviebooking.service.MovieService;
import com.moviebooking.service.ShowtimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private ShowtimeService showtimeService;
    
    @Autowired
    private BookingService bookingService;
    
    @GetMapping
    public String adminDashboard(Model model) {
        List<Movie> movies = movieService.getAllMovies();
        List<Showtime> showtimes = showtimeService.getAllShowtimes();
        List<Booking> bookings = bookingService.getAllBookings();
        
        model.addAttribute("movies", movies);
        model.addAttribute("showtimes", showtimes);
        model.addAttribute("bookings", bookings);
        model.addAttribute("totalMovies", movies.size());
        model.addAttribute("totalShowtimes", showtimes.size());
        model.addAttribute("totalBookings", bookings.size());
        return "admin-dashboard";
    }
    
    // Movie Management
    @GetMapping("/movies")
    public String manageMovies(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "admin-movies";
    }
    
    @GetMapping("/movies/new")
    public String showMovieForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }
    
    @PostMapping("/movies")
    public String saveMovie(@ModelAttribute Movie movie, RedirectAttributes redirectAttributes) {
        movieService.saveMovie(movie);
        redirectAttributes.addFlashAttribute("success", "Movie saved successfully");
        return "redirect:/admin/movies";
    }
    
    @GetMapping("/movies/edit/{id}")
    public String editMovie(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        model.addAttribute("movie", movie);
        return "movie-form";
    }
    
    @PostMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        movieService.deleteMovie(id);
        redirectAttributes.addFlashAttribute("success", "Movie deleted successfully");
        return "redirect:/admin/movies";
    }
    
    // Showtime Management
    @GetMapping("/showtimes")
    public String manageShowtimes(Model model) {
        model.addAttribute("showtimes", showtimeService.getAllShowtimes());
        model.addAttribute("movies", movieService.getAllMovies());
        return "admin-showtimes";
    }
    
    @GetMapping("/showtimes/new")
    public String showShowtimeForm(Model model) {
        model.addAttribute("showtime", new Showtime());
        model.addAttribute("movies", movieService.getAllMovies());
        return "showtime-form";
    }
    
    @PostMapping("/showtimes")
    public String saveShowtime(@RequestParam Long movieId,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate showDate,
                              @RequestParam String startTime,
                              @RequestParam(required = false) Integer availableSeats,
                              RedirectAttributes redirectAttributes) {
        try {
            showtimeService.createShowtime(movieId, showDate, startTime, availableSeats);
            redirectAttributes.addFlashAttribute("success", "Showtime created successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/showtimes";
    }
    
    @GetMapping("/showtimes/edit/{id}")
    public String editShowtime(@PathVariable Long id, Model model) {
        Showtime showtime = showtimeService.getShowtimeById(id)
                .orElseThrow(() -> new IllegalArgumentException("Showtime not found"));
        model.addAttribute("showtime", showtime);
        model.addAttribute("movies", movieService.getAllMovies());
        return "showtime-form";
    }
    
    @PostMapping("/showtimes/update/{id}")
    public String updateShowtime(@PathVariable Long id,
                                @RequestParam Long movieId,
                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate showDate,
                                @RequestParam String startTime,
                                @RequestParam(required = false) Integer availableSeats,
                                RedirectAttributes redirectAttributes) {
        try {
            Showtime showtime = showtimeService.getShowtimeById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Showtime not found"));
            Movie movie = movieService.getMovieById(movieId)
                    .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
            
            showtime.setMovie(movie);
            showtime.setShowDate(showDate);
            showtime.setStartTime(java.time.LocalTime.parse(startTime));
            if (availableSeats != null) {
                showtime.setAvailableSeats(availableSeats);
            }
            
            showtimeService.saveShowtime(showtime);
            redirectAttributes.addFlashAttribute("success", "Showtime updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/showtimes";
    }
    
    @PostMapping("/showtimes/delete/{id}")
    public String deleteShowtime(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        showtimeService.deleteShowtime(id);
        redirectAttributes.addFlashAttribute("success", "Showtime deleted successfully");
        return "redirect:/admin/showtimes";
    }
    
    // Booking Management
    @GetMapping("/bookings")
    public String manageBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "admin-bookings";
    }
}

