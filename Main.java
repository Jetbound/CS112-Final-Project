import javax.swing.*;

public class Main {
    static void main(String[] args) {
    seatSelection();
    }

    // Ticket booking system main menu
    static void mainMenu() {

         /*
         Initializing buttons for the main menu thingy
         */

        // Greetings message
        JLabel greetingsMessage = new JLabel("Hello! What are we doing today?");
        greetingsMessage.setBounds(205, 50, 300,100);

        // Reserving movie ticket
        JButton reserveMovieTicket = new JButton("Reserve movie ticket");
        reserveMovieTicket.setBounds(145,150,300,50);

        // Cancelling movie reservation
        JButton cancelMovieReservation = new JButton("Cancel movie reservation");
        cancelMovieReservation.setBounds(145,200,300,50);

        // Check for available seats
        JButton checkAvailableSeats = new JButton("Check available seats");
        checkAvailableSeats.setBounds(145,250,300,50);

        /*
        Initializing main menu window
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(reserveMovieTicket);
        window.add(cancelMovieReservation);
        window.add(checkAvailableSeats);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);

    }

    // Movie Selection
    static void movieSelection() {

        /*
        Initializing buttons thingy for the movie selection menu
         */

        // Greetings message
        JLabel greetingsMessage = new JLabel("What movie will you be watching today?");
        greetingsMessage.setBounds(180, 50, 300, 100);
        // Action Genre
        JButton action = new JButton("Action");
        action.setBounds(145, 150, 300, 50);

        // Drama Genre
        JButton drama = new JButton("Drama");
        drama.setBounds(145, 200, 300, 50);

        // Sci-Fi Genre
        JButton scifi  = new JButton("Sci-Fi");
        scifi.setBounds(145,250, 300, 50);

        /*
         Initializing movie selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(action);
        window.add(drama);
        window.add(scifi);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);
    }

    // Movie time selection
    static void movieTimeReservation() {

        /*
        Initializing buttons thingy for the movie time selection menu
         */

        // Greetings message
        JLabel greetingsMessage = new JLabel("What time will you watch the movie?");
        greetingsMessage.setBounds(190, 50, 300, 100);

        // 1:00 time
        JButton firstShowing = new JButton("1:00 - Regular");
        firstShowing.setBounds(145,150,300,50);

        // 2:00 time
        JButton secondShowing = new JButton("2:00 - Regular");
        secondShowing.setBounds(145,200,300,50);

        // 3:00 time
        JButton thirdShowing = new JButton("3:00 - 3D");
        thirdShowing.setBounds(145,250,300,50);

        // 4:00 time
        JButton fourthShowing = new JButton("4:00 - Director's Cut");
        fourthShowing.setBounds(145,300,300,50);

        /*
        Initializing movie time selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(firstShowing);
        window.add(secondShowing);
        window.add(thirdShowing);
        window.add(fourthShowing);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);

    }

    // Vacant seat selection
    static void seatSelection() {

        /*
        Initializing button thingy for seat selection menu
         */

        // Greetings message
        JLabel greetingsMessage = new JLabel(" Which seat will you be occupying?");
        greetingsMessage.setBounds(195,50,300,50);

        // First seat
        JButton firstSeat = new JButton("[1.]");
        firstSeat.setBounds(145,150,300,30);

        // Second seat
        JButton secondSeat = new JButton("[2.]");
        secondSeat.setBounds(145,200,300,30);

        // Third seat
        JButton thirdSeat = new JButton("[3.]");
        thirdSeat.setBounds(145,250,300,30);

        // Fourth seat
        JButton  fourthSeat = new JButton("[4.]");
        fourthSeat.setBounds(145,300,300,30);

        /*
        Initializing seat selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(firstSeat);
        window.add(secondSeat);
        window.add(thirdSeat);
        window.add(fourthSeat);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);
    }

}
