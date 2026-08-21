package sqa.lab.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/*
 * Lab 9.2
 * นางสาวนิภาดา ญายะนันท์ รหัสนักศึกษา 663380507-9 Section 1
 */

public class GateCheckinTest {

    @Test
    void shouldCheckinCustomerAndUpdateTicketCounter() {

        TicketCounter ticketCounter = Mockito.mock(TicketCounter.class);

        GateCheckin gateCheckin = new GateCheckin(ticketCounter);

        gateCheckin.customerEntry(0001);

        assertTrue(gateCheckin.getPassengersOnBoard().contains(0001));

        Mockito.verify(ticketCounter)
                .changeTicketStatus(true);
    }
    
    @Test
    void shouldNotCheckinSameTicketTwice() {

        TicketCounter ticketCounter = Mockito.mock(TicketCounter.class);

        GateCheckin gateCheckin = new GateCheckin(ticketCounter);

        gateCheckin.customerEntry(0001);
        gateCheckin.customerEntry(0001);

        assertEquals(1, gateCheckin.getPassengersOnBoard().size());

        Mockito.verify(ticketCounter, Mockito.times(1))
                .changeTicketStatus(true);
    }
}