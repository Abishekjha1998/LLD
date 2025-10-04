package org.ticket;

public class TicketBookingSystem implements Runnable{
    private int availableTicket;
    @Override
    public void run() {
        bookTicket();
        try {
            System.out.println(Thread.currentThread().getName());
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException("ticket are sold out "+e);
        }

    }

    private synchronized void bookTicket() {
        if (availableTicket <= 0) {
            System.out.println(Thread.currentThread().getName() + ": Tickets sold out");
            return;
        }
        System.out.println(Thread.currentThread().getName() + " booked ticket #" + availableTicket);
        availableTicket--;
    }
    public TicketBookingSystem(int availableTicket) {
        this.availableTicket = availableTicket;
    }

}
