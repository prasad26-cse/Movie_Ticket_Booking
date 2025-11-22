package com.moviebooking.service;

import com.moviebooking.model.Movie;
import com.moviebooking.model.Showtime;
import com.moviebooking.repository.ShowtimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ShowtimeService {
    
    @Autowired
    private ShowtimeRepository showtimeRepository;
    
    @Autowired
    private MovieService movieService;
    
    public List<Showtime> getShowtimesByMovieId(Long movieId) {
        return showtimeRepository.findByMovieIdOrderByShowDateAscStartTimeAsc(movieId);
    }
    
    public Optional<Showtime> getShowtimeById(Long id) {
        return showtimeRepository.findById(id);
    }
    
    public Showtime saveShowtime(Showtime showtime) {
        return showtimeRepository.save(showtime);
    }
    
    public void deleteShowtime(Long id) {
        showtimeRepository.deleteById(id);
    }
    
    public List<Showtime> getAllShowtimes() {
        return showtimeRepository.findAll();
    }
    
    public Showtime createShowtime(Long movieId, LocalDate showDate, String startTime, Integer availableSeats) {
        Movie movie = movieService.getMovieById(movieId)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        
        Showtime showtime = new Showtime();
        showtime.setMovie(movie);
        showtime.setShowDate(showDate);
        showtime.setStartTime(java.time.LocalTime.parse(startTime));
        showtime.setAvailableSeats(availableSeats != null ? availableSeats : 50);
        
        return showtimeRepository.save(showtime);
    }
}

