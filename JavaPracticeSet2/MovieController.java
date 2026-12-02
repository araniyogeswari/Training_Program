
package com.example.welcomeapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class MovieController {

    List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie(101, "Baahubali", "S. S. Rajamouli", "Action", 9.0));
        movies.add(new Movie(102, "Pushpa", "Sukumar", "Action", 8.5));
        movies.add(new Movie(103, "Mahanati", "Nag Ashwin", "Drama", 9.1));
        movies.add(new Movie(104, "Eega", "S. S. Rajamouli", "Fantasy", 8.8));
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movies;
    }

    @GetMapping("/movies/{id}")
    public ResponseEntity<?> getMovieById(@PathVariable int id) {
        for (Movie movie : movies) {
            if (movie.getMovieId() == id) {
                return ResponseEntity.ok(movie);
            }
        }

        return ResponseEntity.status(404).body("Movie not found");
    }

    @GetMapping("/movies/genre")
    public List<Movie> getMoviesByGenre(@RequestParam String genre) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                result.add(movie);
            }
        }

        return result;
    }

    @PostMapping("/movies")
    public String addMovie(@RequestBody Movie movie) {
        movies.add(movie);
        return "Movie added successfully";
    }

    @PutMapping("/movies/{id}")
    public ResponseEntity<String> updateMovie(
            @PathVariable int id,
            @RequestBody Movie updatedMovie) {

        for (Movie movie : movies) {
            if (movie.getMovieId() == id) {
                movie.setMovieName(updatedMovie.getMovieName());
                movie.setDirector(updatedMovie.getDirector());
                movie.setGenre(updatedMovie.getGenre());
                movie.setRating(updatedMovie.getRating());

                return ResponseEntity.ok("Movie updated successfully");
            }
        }

        return ResponseEntity.status(404).body("Movie not found");
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable int id) {

        boolean removed = movies.removeIf(movie -> movie.getMovieId() == id);

        if (removed) {
            return ResponseEntity.ok("Movie deleted successfully");
        }

        return ResponseEntity.status(404).body("Movie not found");
    }
}
