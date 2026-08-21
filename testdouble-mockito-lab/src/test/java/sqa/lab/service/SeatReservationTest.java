package sqa.lab.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/*
 * Lab 9.2
 * นางสาวนิภาดา ญายะนันท์ รหัสนักศึกษา 663380507-9 Section 1
 */

public class SeatReservationTest {

    @Test
    void shouldReturnTrueWhenSeatIsAvailable() throws SQLException {

        SeatDAO dao = Mockito.mock(SeatDAO.class);

        Mockito.when(dao.fetchAvailableSeats())
                .thenReturn(List.of("A1", "A2", "A3"));

        SeatReservation seatReservation = new SeatReservation(dao);

        assertTrue(seatReservation.checkSeatAvailability("A1"));
    }

    @Test
    void shouldReturnFalseWhenSeatIsNotAvailable() throws SQLException {

        SeatDAO dao = Mockito.mock(SeatDAO.class);

        Mockito.when(dao.fetchAvailableSeats())
                .thenReturn(List.of("A1", "A2", "A3"));

        SeatReservation seatReservation = new SeatReservation(dao);

        assertFalse(seatReservation.checkSeatAvailability("A4"));
    }
}