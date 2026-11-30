import javax.swing.JOptionPane;

public class MovieMenu {
    static void main(String[] args) {
    availableSeats();

    }

    // Menu Options
    static void movieChoices() {

        Integer[] options = {1, 2, 3, 4};
        int userMenuChoices = JOptionPane.showOptionDialog(null,
                "Select an option:\n" +
                        "1. Reserve Movie Ticket\n" +
                        "2. Cancel Movie Ticket\n" +
                        "3. Check Available Seats\n" +
                        "4. Exit",
                "Ticket Booking System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);


    }
    // Available Movies
    static void availableMovies() {

        Integer[] options = {1, 2, 3, 4};
        int userMovieChoices = JOptionPane.showOptionDialog(null,
                "Select a movie:\n" +
                        "1. Action Blast" +
                        "2. Comedy Hour" +
                        "3. Drama Nights" +
                        "4. Sci-Fi Saga",
                "Ticket Booking System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

    }

    // Available Showtime
    static void availableShowtimes() {

        Integer[] options = {1, 2, 3, 4};
        int userMovieTimeChoices = JOptionPane.showOptionDialog(null,
                "Select a time:\n" +
                        "1. 1:00 - Regular" +
                        "2. 3:00 - Regular" +
                        "3. 5:00 - 3D" +
                        "4. 7:00 - Director's Cut",
                "Ticket Booking System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

    }

    // Available Seats:
   static void availableSeats() {

       String userReservedSeatsInput = JOptionPane.showInputDialog(null,
               "Enter number of seats to reserve: ");

       int numberOfReservedSeats = Integer.parseInt(userReservedSeatsInput);
       
       Integer[] options = {1, 2, 3, 4};
       int userMovieTimeChoices = JOptionPane.showOptionDialog(null,
               "Available seats to reserve:\n" +
                       "[1.] Vacant\n" +
                       "[2.] Vacant\n" +
                       "[3.] Vacant\n" +
                       "[4.] Vacant\n",
               "Ticket Booking System",
               JOptionPane.DEFAULT_OPTION,
               JOptionPane.INFORMATION_MESSAGE,
               null,
               options,
               options[0]);


   }
}
