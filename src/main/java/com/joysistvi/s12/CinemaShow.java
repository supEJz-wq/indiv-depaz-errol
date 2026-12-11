package com.joysistvi.s12;

class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}
public class CinemaShow {
        private String movieTitle;
        private double ticketPrice;
        private int availableSeats;

        public CinemaShow(String movietitle,double ticketPrice, int availableSeats ){
            if(ticketPrice <= 0 || availableSeats < 0){
                throw new IllegalArgumentException("Invalid ticket price or seat count.");
            }
            this.movieTitle = movietitle;
            this.ticketPrice = ticketPrice;
            this.availableSeats = availableSeats;
        }

        public void bookTickets (int count) throws InvalidBookingException{
            if (count <= 0) {
                throw new InvalidBookingException("Ticket count must be greater than zero.");
            }
            if (count > availableSeats) {
                throw new InvalidBookingException("Not enough seats available.");
            }
                availableSeats -= count;
            System.out.println("Cost: " + ticketPrice);
        }

        public void cancelTickets(int count) throws InvalidBookingException{

            if(count > 0 ){
                throw new InvalidBookingException("Cancel count must be greater than zero.");
            }
            availableSeats += count;
            System.out.println("Confirm Cancelation " + availableSeats );
        }

        public void printShowInfo(){
            System.out.println("Movie Title: " + movieTitle);
            System.out.println("Ticket Price: " + ticketPrice);
            System.out.println("Available Seats: " + availableSeats);
        }

    public static void main(String[] args) {

        CinemaShow show = new CinemaShow("Inception" ,  12.50, 5);

        try{
            show.bookTickets(1);
            show.bookTickets(2);
        } catch (InvalidBookingException e ){
            System.out.println("Booking error: " + e.getMessage());
        }

        try {
            show.bookTickets(1);
            show.bookTickets(1);
        }catch (InvalidBookingException e ){
            System.out.println("Operation error: "+ e.getMessage());
        }

        show.printShowInfo();

    }


}





