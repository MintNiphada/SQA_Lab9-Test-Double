package sqa.lab.service;

import java.util.List;
import java.util.stream.Collectors;

/*
 * Lab 9.1
 * นางสาวนิภาดา ญายะนันท์ รหัสนักศึกษา 663380507-9 Section 1
 */

public class NowPlaying {

    private MovieService movieService;

    public NowPlaying(MovieService movieService) {
        this.movieService = movieService;
    }

    public List<String> getNowPlaying(
            String location,
            String date,
            String movieType) {

        return movieService.getMovies(location, date)
                .stream()
                .filter(movie -> movie.contains(movieType))
                .collect(Collectors.toList());
    }
}