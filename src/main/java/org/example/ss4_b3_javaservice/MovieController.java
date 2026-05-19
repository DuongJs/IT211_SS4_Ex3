package org.example.ss4_b3_javaservice;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
        movies.add(new Movie("M004", "The Godfather", "Crime", 9.2));
    }

    // Tình huống B: Lọc phim theo thể loại
    // GET /api/v1/movies?genre=Sci-Fi
    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(required = false) String genre) {
        if (genre == null || genre.isBlank()) {
            return movies;
        }

        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                result.add(movie);
            }
        }

        return result;
    }

    // Tình huống A: Xem chi tiết phim theo ID
    // GET /api/v1/movies/M001
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        for (Movie movie : movies) {
            if (movie.getMovieId().equalsIgnoreCase(movieId)) {
                return movie;
            }
        }

        return null;
    }

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie() {
        }

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() {
            return movieId;
        }

        public void setMovieId(String movieId) {
            this.movieId = movieId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public double getRating() {
            return rating;
        }

        public void setRating(double rating) {
            this.rating = rating;
        }
    }
}
