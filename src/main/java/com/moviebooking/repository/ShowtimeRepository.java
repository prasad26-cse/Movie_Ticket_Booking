package com.moviebooking.repository;

import com.moviebooking.model.Movie;
import com.moviebooking.model.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    List<Showtime> findByMovieIdOrderByShowDateAscStartTimeAsc(Long movieId);
    List<Showtime> findByShowDateAndStartTimeAfter(LocalDate date, LocalTime time);
    List<Showtime> findByMovieAndShowDateAfterOrderByShowDateAscStartTimeAsc(Movie movie, LocalDate date);
    boolean existsByMovieId(Long movieId);
}
