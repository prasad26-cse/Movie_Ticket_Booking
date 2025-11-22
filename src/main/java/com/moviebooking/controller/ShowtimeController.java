package com.moviebooking.controller;

import com.moviebooking.model.Showtime;
import com.moviebooking.service.ShowtimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/showtimes")
public class ShowtimeController {
    
    @Autowired
    private ShowtimeService showtimeService;
    
    @GetMapping("/movie/{movieId}")
    public String getShowtimesByMovie(@PathVariable Long movieId, Model model) {
        List<Showtime> showtimes = showtimeService.getShowtimesByMovieId(movieId);
        model.addAttribute("showtimes", showtimes);
        if (!showtimes.isEmpty()) {
            model.addAttribute("movie", showtimes.get(0).getMovie());
        }
        return "showtimes";
    }
}

