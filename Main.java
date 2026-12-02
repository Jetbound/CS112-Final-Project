import javax.swing.*;

public class Main {

    // Seat Reservation Array
    static boolean[] seats = new boolean[4];

    static void main(String[] args) {
    mainMenu();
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
        reserveMovieTicket.setBounds(145,150,300,35);

        // Cancelling movie reservation
        JButton cancelMovieReservation = new JButton("Cancel movie reservation");
        cancelMovieReservation.setBounds(145,200,300,35);

        // Check for available seats
        JButton checkAvailableSeats = new JButton("Check available seats");
        checkAvailableSeats.setBounds(145,250,300,35);

        // Return
        JButton exit = new JButton("Exit");
        exit.setBounds(145,300,300,35);

        /*
        Initializing main menu window
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(reserveMovieTicket);
        window.add(cancelMovieReservation);
        window.add(checkAvailableSeats);
        window.add(exit);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);

        /*
        Initializing action listener
         */

        // Reserving movie ticket
        reserveMovieTicket.addActionListener(e -> {
            window.dispose();
            movieSelection();
        });

        //  Cancelling movie reservation
        cancelMovieReservation.addActionListener(e -> {
            window.dispose();
            JOptionPane.showMessageDialog(null,
                    "Work in progress.");
        });

        // Check for available seats
        checkAvailableSeats.addActionListener(e -> {
            window.dispose();
            JOptionPane.showMessageDialog(null,
                    "Work in progress.");
        });

        // Exit
        exit.addActionListener(e -> {
            window.dispose();
            JOptionPane.showMessageDialog(null,
                    "Sorry to see you go!");
        });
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
        action.setBounds(145, 150, 300, 35);

        // Drama Genre
        JButton drama = new JButton("Drama");
        drama.setBounds(145, 200, 300, 35);

        // Sci-Fi Genre
        JButton scifi  = new JButton("Sci-Fi");
        scifi.setBounds(145,250, 300, 35);

        // Return
        JButton exit = new JButton("Return");
        exit.setBounds(145,300,300,35);

        /*
         Initializing movie selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(action);
        window.add(drama);
        window.add(scifi);
        window.add(exit);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);

        /*
        Initializing action listener
         */

        // Action Genre
        action.addActionListener(e -> {
            window.dispose();
            movieTimeReservation();
        });

        // Drama Genre
        drama.addActionListener(e -> {
            window.dispose();
            movieTimeReservation();
        });

        // Sci-Fi Genre
        scifi.addActionListener(e -> {
            window.dispose();
            movieTimeReservation();
        });

        // Return
        exit.addActionListener(e -> {
            window.dispose();
            mainMenu();
        });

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
        firstShowing.setBounds(145,150,300,35);

        // 2:00 time
        JButton secondShowing = new JButton("2:00 - Regular");
        secondShowing.setBounds(145,200,300,35);

        // 3:00 time
        JButton thirdShowing = new JButton("3:00 - 3D");
        thirdShowing.setBounds(145,250,300,35);

        // 4:00 time
        JButton fourthShowing = new JButton("4:00 - Director's Cut");
        fourthShowing.setBounds(145,300,300,35);

        // Return
        JButton exit = new JButton("Return");
        exit.setBounds(145,350,300,35);

        /*
        Initializing movie time selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(firstShowing);
        window.add(secondShowing);
        window.add(thirdShowing);
        window.add(fourthShowing);
        window.add(exit);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);

        /*
        Initializing action listener
         */

        // 1:00 time
        firstShowing.addActionListener(e -> {
            window.dispose();
            seatSelection();
        });

        // 2:00 time
        secondShowing.addActionListener(e -> {
            window.dispose();
            seatSelection();
        });

        // 3:00 time
        thirdShowing.addActionListener(e -> {
            window.dispose();
            seatSelection();
        });

        // 4:00 time
        fourthShowing.addActionListener(e -> {
            window.dispose();
            seatSelection();
        });

        // Return
        exit.addActionListener(e -> {
            window.dispose();
            movieSelection();
        });

    }

    // Vacant seat selection
    static void seatSelection() {

        // Asking how many user input is needed for seat reservation
        String userInput = JOptionPane.showInputDialog("How many seats would you like to reserve?");
        int userNumberOfSeats = Integer.parseInt(userInput);

        // Tracking the amount of seats reserved
        Integer[] reservedCount = {0};

        /*
        Initializing button thingy for seat selection menu
         */

        // Greetings message
        JLabel greetingsMessage = new JLabel(" Which seat will you be occupying?");
        greetingsMessage.setBounds(195,50,300,35);

        // First seat
        JButton firstSeat = new JButton("[1.]");
        firstSeat.setBounds(145,150,300,35);

        // Second seat
        JButton secondSeat = new JButton("[2.]");
        secondSeat.setBounds(145,200,300,35);

        // Third seat
        JButton thirdSeat = new JButton("[3.]");
        thirdSeat.setBounds(145,250,300,35);

        // Fourth seat
        JButton fourthSeat = new JButton("[4.]");
        fourthSeat.setBounds(145,300,300,35);

        // Return
        JButton exit = new JButton("Return");
        exit.setBounds(145,350,300,35);

        /*
        Initializing seat selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.add(firstSeat);
        window.add(secondSeat);
        window.add(thirdSeat);
        window.add(fourthSeat);
        window.add(exit);
        window.setSize(600,600);
        window.setLayout(null);
        window.setVisible(true);

        /*
        Initializing action listener
         */

        // First Seat
        firstSeat.addActionListener(e -> {
            if (reservedCount[0] < userNumberOfSeats) {
                seats[0] = true;
                firstSeat.setText("[1.] Reserved");
                firstSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                }
            }
        });

        // Second Seat
        secondSeat.addActionListener(e -> {
            if (reservedCount[0] < userNumberOfSeats) {
                seats[1] = true;
                secondSeat.setText("[1.] Reserved");
                secondSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                }
            }
        });
        // Third Seat
        thirdSeat.addActionListener(e -> {
            if (reservedCount[0] < userNumberOfSeats) {
                seats[2] = true;
                thirdSeat.setText("[1.] Reserved");
                thirdSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                }
            }
        });

        // Fourth Seat
        fourthSeat.addActionListener(e -> {
            if (reservedCount[0] < userNumberOfSeats) {
                seats[3] = true;
                fourthSeat.setText("[4.] Reserved");
                fourthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                }
            }
        });

        // Return
        exit.addActionListener(e -> {

            if (reservedCount[0] == 0) {
                window.dispose();
                movieTimeReservation();
            } else {
                window.dispose();
                JOptionPane.showMessageDialog(null, "Seats successfully reserved!");
            }

        });
    }

}
