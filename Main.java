import javax.swing.*;
import java.awt.*;


public class Main {

    // Seat Reservation Array
    static boolean[] seats = new boolean[16];

    static void main(String[] args) {
        mainMenu();
    }

    // Menu Background
    static JLabel createBackground(String imagePath) {
        ImageIcon rawIcon = new ImageIcon(imagePath);
        Image scaledImg = rawIcon.getImage().getScaledInstance(600, 600, Image.SCALE_SMOOTH);

        JLabel background = new JLabel(new ImageIcon(scaledImg));
        background.setLayout(null);
        return background;
    }

    // Ticket booking system main menu
    static void mainMenu() {

         /*
         Initializing buttons for main menu
         */

        // Background
        JLabel background = createBackground("src/assets/background.jpg");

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
        window.setSize(600,600);
        window.setLayout(null);
        window.setContentPane(background);

        background.add(greetingsMessage);
        background.add(reserveMovieTicket);
        background.add(cancelMovieReservation);
        background.add(checkAvailableSeats);
        background.add(exit);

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
            cancelMovieReservation();
        });

        // Check for available seats
        checkAvailableSeats.addActionListener(e -> {
            window.dispose();
            checkAvailableSeats();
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
        Initializing buttons for movie selection
         */

        // Background
        JLabel background = createBackground("src/assets/background.jpg");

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
        window.setSize(600,600);
        window.setLayout(null);
        window.setContentPane(background);

        background.add(greetingsMessage);
        background.add(action);
        background.add(drama);
        background.add(scifi);
        background.add(exit);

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
        Initializing buttons for movie time reservation
         */

        // Background
        JLabel background = createBackground("src/assets/background.jpg");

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
        window.setSize(600,600);
        window.setLayout(null);
        window.setContentPane(background);

        background.add(greetingsMessage);
        background.add(firstShowing);
        background.add(secondShowing);
        background.add(thirdShowing);
        background.add(fourthShowing);
        background.add(exit);

        window.setVisible(true);

        /*
        Initializing action listener
         */

        // 1:00 time
        firstShowing.addActionListener(e -> {
            window.dispose();
            seatSelection(450);
        });

        // 2:00 time
        secondShowing.addActionListener(e -> {
            window.dispose();
            seatSelection(450);
        });

        // 3:00 time
        thirdShowing.addActionListener(e -> {
            window.dispose();
            seatSelection(950);
        });

        // 4:00 time
        fourthShowing.addActionListener(e -> {
            window.dispose();
            seatSelection(1500);
        });

        // Return
        exit.addActionListener(e -> {
            window.dispose();
            movieSelection();
        });

    }

    // Vacant seat selection
    static void seatSelection(int ticketPrice) {

        // Asking how many user input is needed for seat reservation
        String userInput = JOptionPane.showInputDialog("How many seats would you like to reserve?");
        int userNumberOfSeats = Integer.parseInt(userInput);

        // Tracking the amount of seats reserved
        Integer[] reservedCount = {0};

        /*
        Initializing button thingy for seat selection menu
         */

        // Background
        JLabel background = createBackground("src/assets/background.jpg");

        // Greetings message
        JLabel greetingsMessage = new JLabel(" Which seat will you be occupying?");
        greetingsMessage.setBounds(195,50,300,35);

        // First seat
        JButton firstSeat = new JButton("[1.]");
        firstSeat.setBounds(145,150,60,35);

        // Second seat
        JButton secondSeat = new JButton("[2.]");
        secondSeat.setBounds(145,200,60,35);

        // Third seat
        JButton thirdSeat = new JButton("[3.]");
        thirdSeat.setBounds(145,250,60,35);

        // Fourth seat
        JButton fourthSeat = new JButton("[4.]");
        fourthSeat.setBounds(145,300,60,35);

        // Fifth seat
        JButton fifthSeat = new JButton("[5.]");
        fifthSeat.setBounds(220,150,60,35);

        // Sixth Seat
        JButton sixthSeat = new JButton("[6.]");
        sixthSeat.setBounds(220, 200, 60,35);

        // Seventh Seat
        JButton seventhSeat = new JButton ("[7.]");
        seventhSeat.setBounds(220, 250, 60, 35);

        // Eighth Seat
        JButton eighthSeat = new JButton("[8.]");
        eighthSeat.setBounds(220, 300, 60, 35);

        // Ninth Seat
        JButton ninthSeat = new JButton("[9.]");
        ninthSeat.setBounds(310, 150, 60, 35);

        // Tenth Seat
        JButton tenthSeat = new JButton("[10.]");
        tenthSeat.setBounds(310, 200, 60, 35);

        // Eleventh Seat
        JButton eleventhSeat = new JButton("[11.]");
        eleventhSeat.setBounds(310, 250, 60, 35);

        // Twelveth Seat
        JButton twelvethSeat = new JButton("[12.]");
        twelvethSeat.setBounds(310, 300, 60, 35);

        // Thirteenth Seat
        JButton thirteenthSeat = new JButton("[13.]");
        thirteenthSeat.setBounds(385, 150, 60, 35);

        // Fourteenth Seat
        JButton fourteenthSeat = new JButton("[14.]");
        fourteenthSeat.setBounds(385, 200, 60, 35);

        // Fifteenth Seat
        JButton fifteenthSeat = new JButton("[15.]");
        fifteenthSeat.setBounds(385, 250, 60,35);

        // Sixteenth Seat
        JButton sixteenthSeat = new JButton("[16.]");
        sixteenthSeat.setBounds(385, 300, 60, 35);

        // Return
        JButton exit = new JButton("Return");
        exit.setBounds(145,350,300,35);

        /*
        Initializing seat selection menu
         */

        JFrame window = new JFrame();
        window.add(greetingsMessage);
        window.setSize(600,600);
        window.setLayout(null);
        window.setContentPane(background);

        background.add(greetingsMessage);
        background.add(firstSeat);
        background.add(secondSeat);
        background.add(thirdSeat);
        background.add(fourthSeat);
        background.add(fifthSeat);
        background.add(sixthSeat);
        background.add(seventhSeat);
        background.add(eighthSeat);
        background.add(ninthSeat);
        background.add(tenthSeat);
        background.add(eleventhSeat);
        background.add(twelvethSeat);
        background.add(thirteenthSeat);
        background.add(fourteenthSeat);
        background.add(fifteenthSeat);
        background.add(sixteenthSeat);
        background.add(exit);

        window.setVisible(true);

        /*
        Initializing action listener
         */

        // First Seat Reserved
        firstSeat.addActionListener(e -> {
            if (seats[0] == false && reservedCount[0] < userNumberOfSeats) {
                seats[0] = true;
                firstSeat.setText("[1.]");
                firstSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Second Seat Reserved
        secondSeat.addActionListener(e -> {
            if (seats[1] == false && reservedCount[0] < userNumberOfSeats) {
                seats[1] = true;
                secondSeat.setText("[2.]");
                secondSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Third Seat Reserved
        thirdSeat.addActionListener(e -> {
            if (seats[2] == false && reservedCount[0] < userNumberOfSeats) {
                seats[2] = true;
                thirdSeat.setText("[3.]");
                thirdSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Fourth Seat Reserved
        fourthSeat.addActionListener(e -> {
            if (seats[3] == false && reservedCount[0] < userNumberOfSeats) {
                seats[3] = true;
                fourthSeat.setText("[4.]");
                fourthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Fifth Seat Reserved
        fifthSeat.addActionListener(e -> {
        if (seats[4] == false && reservedCount[0] < userNumberOfSeats) {
            seats[4] = true;
            fifthSeat.setText("[5.]");
            fifthSeat.setEnabled(false);
            reservedCount[0]++;
            exit.setText("Confirm");

            if (reservedCount[0] == userNumberOfSeats) {
                firstSeat.setEnabled(false);
                secondSeat.setEnabled(false);
                thirdSeat.setEnabled(false);
                fourthSeat.setEnabled(false);
                fifthSeat.setEnabled(false);
                sixthSeat.setEnabled(false);
                seventhSeat.setEnabled(false);
                eighthSeat.setEnabled(false);
                ninthSeat.setEnabled(false);
                tenthSeat.setEnabled(false);
                eleventhSeat.setEnabled(false);
                twelvethSeat.setEnabled(false);
                thirteenthSeat.setEnabled(false);
                fourteenthSeat.setEnabled(false);
                fifteenthSeat.setEnabled(false);
                sixteenthSeat.setEnabled(false);
            }
        }
    });

    // Sixth Seat Reserved
    sixthSeat.addActionListener(e -> {
    if (seats[5] == false && reservedCount[0] < userNumberOfSeats) {
        seats[5] = true;
        sixthSeat.setText("[6.]");
        sixthSeat.setEnabled(false);
        reservedCount[0]++;
        exit.setText("Confirm");

        if (reservedCount[0] == userNumberOfSeats) {
            firstSeat.setEnabled(false);
            secondSeat.setEnabled(false);
            thirdSeat.setEnabled(false);
            fourthSeat.setEnabled(false);
            fifthSeat.setEnabled(false);
            sixthSeat.setEnabled(false);
            seventhSeat.setEnabled(false);
            eighthSeat.setEnabled(false);
            ninthSeat.setEnabled(false);
            tenthSeat.setEnabled(false);
            eleventhSeat.setEnabled(false);
            twelvethSeat.setEnabled(false);
            thirteenthSeat.setEnabled(false);
            fourteenthSeat.setEnabled(false);
            fifteenthSeat.setEnabled(false);
            sixteenthSeat.setEnabled(false);
        }
    }

});

    // Seventh Seat Reserved
    seventhSeat.addActionListener(e -> {

            if (seats[6] == false && reservedCount[0] < userNumberOfSeats) {
                seats[6] = true;
                seventhSeat.setText("[7.]");
                seventhSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Eighth Seat Reserved
        eighthSeat.addActionListener(e -> {

            if (seats[7] == false && reservedCount[0] < userNumberOfSeats) {
                seats[7] = true;
                eighthSeat.setText("[8.]");
                eighthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Ninth Seat Reserved
        ninthSeat.addActionListener(e -> {

            if (seats[8] == false && reservedCount[0] < userNumberOfSeats) {
                seats[8] = true;
                ninthSeat.setText("[9.]");
                ninthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Tenth Seat Reserved
        tenthSeat.addActionListener(e -> {

            if (seats[9] == false && reservedCount[0] < userNumberOfSeats) {
                seats[9] = true;
                tenthSeat.setText("[10.]");
                tenthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Eleventh Seat Reserved
        eleventhSeat.addActionListener(e -> {

            if (seats[10] == false && reservedCount[0] < userNumberOfSeats) {
                seats[10] = true;
                eleventhSeat.setText("[11.]");
                eleventhSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Twelveth Seat Reserved
        twelvethSeat.addActionListener(e -> {

            if (seats[11] == false && reservedCount[0] < userNumberOfSeats) {
                seats[11] = true;
                twelvethSeat.setText("[12.]");
                twelvethSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Thirteenth Seat Reserved
        thirteenthSeat.addActionListener(e -> {

            if (seats[12] == false && reservedCount[0] < userNumberOfSeats) {
                seats[12] = true;
                thirteenthSeat.setText("[13.]");
                thirteenthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Fourteenth Seat Reserved
        fourteenthSeat.addActionListener(e -> {

            if (seats[13] == false && reservedCount[0] < userNumberOfSeats) {
                seats[13] = true;
                fourteenthSeat.setText("[14.]");
                fourteenthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Fifteenth Seat Reserved
        fifteenthSeat.addActionListener(e -> {

                    if (seats[14] == false && reservedCount[0] < userNumberOfSeats) {
                        seats[14] = true;
                        fifteenthSeat.setText("[15.]");
                        fifteenthSeat.setEnabled(false);
                        reservedCount[0]++;
                        exit.setText("Confirm");

                        if (reservedCount[0] == userNumberOfSeats) {
                            firstSeat.setEnabled(false);
                            secondSeat.setEnabled(false);
                            thirdSeat.setEnabled(false);
                            fourthSeat.setEnabled(false);
                            fifthSeat.setEnabled(false);
                            sixthSeat.setEnabled(false);
                            seventhSeat.setEnabled(false);
                            eighthSeat.setEnabled(false);
                            ninthSeat.setEnabled(false);
                            tenthSeat.setEnabled(false);
                            eleventhSeat.setEnabled(false);
                            twelvethSeat.setEnabled(false);
                            thirteenthSeat.setEnabled(false);
                            fourteenthSeat.setEnabled(false);
                            fifteenthSeat.setEnabled(false);
                            sixteenthSeat.setEnabled(false);
                        }
                    }
                });

        // Sixteenth Seat Reserved
        sixteenthSeat.addActionListener(e -> {

            if (seats[15] == false && reservedCount[0] < userNumberOfSeats) {
                seats[15] = true;
                sixteenthSeat.setText("[16.]");
                sixteenthSeat.setEnabled(false);
                reservedCount[0]++;
                exit.setText("Confirm");

                if (reservedCount[0] == userNumberOfSeats) {
                    firstSeat.setEnabled(false);
                    secondSeat.setEnabled(false);
                    thirdSeat.setEnabled(false);
                    fourthSeat.setEnabled(false);
                    fifthSeat.setEnabled(false);
                    sixthSeat.setEnabled(false);
                    seventhSeat.setEnabled(false);
                    eighthSeat.setEnabled(false);
                    ninthSeat.setEnabled(false);
                    tenthSeat.setEnabled(false);
                    eleventhSeat.setEnabled(false);
                    twelvethSeat.setEnabled(false);
                    thirteenthSeat.setEnabled(false);
                    fourteenthSeat.setEnabled(false);
                    fifteenthSeat.setEnabled(false);
                    sixteenthSeat.setEnabled(false);
                }
            }
        });

        // Return
        exit.addActionListener(e -> {

            // Seat reservation limit
            if (reservedCount[0] == 0) {
                window.dispose();
                movieTimeReservation();
            } else {
                window.dispose();
                int reservationFee = 200;
                int total = (ticketPrice + reservationFee) * reservedCount[0];

                int payment = 0;

                while (payment < total) {
                    String paymentInput = JOptionPane.showInputDialog(
                            "Total Amount: ₱" + total +
                                    "\nEnter your payment:"
                    );

                    payment = Integer.parseInt(paymentInput);

                    if (payment < total) {
                        JOptionPane.showMessageDialog(null,
                                "Insufficient payment! Please try again.");
                    }
                }

                // Calculate change
                int change = payment - total;

                // User name input
                String nameInput = JOptionPane.showInputDialog(null,
                        "Almost there! Enter your name for ticket confirmation.");

                // Payment confirmation
                JOptionPane.showMessageDialog(null,
                        "PAYMENT SUCCESSFUL!" +
                                "\nTotal Amount: " + total +
                                "\nAmount Paid: " + payment +
                                "\nChange: " + change +
                                "\nEnjoy the movie, "+nameInput+"!");

                window.dispose();
                mainMenu();
            }
        });
    }

    // Check Available Seats
    static void checkAvailableSeats() {

        int availableSeats = 0;

        for (int i = 0; i < seats.length; i++) {

            if (seats[i] == false) {
                availableSeats++;
            }

        }

        JOptionPane.showMessageDialog(null,
                "Available Seats: " + availableSeats +
                        "\nReserved Seats: " + (seats.length - availableSeats));

        mainMenu();
    }

    // Cancel Movie Reservation
    static void cancelMovieReservation() {

        String input = JOptionPane.showInputDialog(
                "Enter the seat number you want to cancel (1-16):"
        );

        int seatNumber = Integer.parseInt(input);

        if (seatNumber >= 1 && seatNumber <= 16) {

            if (seats[seatNumber - 1] == true) {

                seats[seatNumber - 1] = false;

                JOptionPane.showMessageDialog(null,
                        "Seat " + seatNumber + " successfully cancelled!");

                mainMenu();

            } else {

                JOptionPane.showMessageDialog(null,
                        "That seat is not reserved!");
                mainMenu();
            }

        } else {

            JOptionPane.showMessageDialog(null,
                    "Invalid seat number!");
            mainMenu();

        }
    }
}
