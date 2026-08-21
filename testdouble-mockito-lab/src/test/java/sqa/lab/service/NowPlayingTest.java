package sqa.lab.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

/*
 * Lab 9.1
 * นางสาวนิภาดา ญายะนันท์ รหัสนักศึกษา 663380507-9 Section 1
 */

public class NowPlayingTest {

    @Test
    void shouldReturnOnlyVIPCinemaMovies() {

    	MovieService movieService = new MovieServiceStub();

        NowPlaying nowPlaying = new NowPlaying(movieService);

        List<String> result = nowPlaying.getNowPlaying("Khon Kaen", "2026-08-21", "VIP cinema");

        List<String> expected = List.of(
            "The Odyssey - VIP cinema",
            "Spider-Man: Brand New Day - VIP cinema",
            "The End of Oak Street - VIP cinema"
        );
 
        assertEquals(expected, result);
    }
}