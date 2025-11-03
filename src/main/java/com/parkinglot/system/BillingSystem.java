package com.parkinglot.system;

import com.parkinglot.billing.BillingStrategy;
import com.parkinglot.models.ParkingTicket;
import com.parkinglot.constants.TicketStatus;
import java.time.LocalDateTime;

/**
 * A system service responsible for processing payments.
 * This class uses a BillingStrategy to calculate the fee.
 */
public class BillingSystem {

    /**
     * Processes a ticket for payment.
     * 1. Sets the exit time.
     * 2. Calculates the bill using the provided strategy.
     * 3. Sets the bill amount on the ticket.
     * 4. Marks the ticket as PAID.
     *
     * @param ticket The active ticket to be processed.
     * @param strategy The billing strategy to use (e.g., Hourly, FlatRate).
     * @return The final bill amount.
     */
    public double processTicket(ParkingTicket ticket, BillingStrategy strategy) {
        // 1. Set exit time
        ticket.setExitTime(LocalDateTime.now());

        // 2. Calculate bill using the chosen strategy
        double billAmount = strategy.calculateBill(ticket);

        // 3. Set bill amount on ticket
        ticket.setBillAmount(billAmount);

        // 4. Mark ticket as paid
        ticket.setStatus(TicketStatus.PAID);

        System.out.printf("Processed bill for ticket %s. Amount: $%.2f%n", ticket.getTicketId(), billAmount);
        return billAmount;
    }
}
