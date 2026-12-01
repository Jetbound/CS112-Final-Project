import javax.swing.JOptionPane;

public class MovieMenu {
    static void main(String[] args) {
    movieChoices();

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

        switch(userMenuChoices) {
            case 0:
                availableMovies();
                break;
            case 1:
                JOptionPane.showMessageDialog(null, "Work in progress.");
                break;
            case 2:
                availableSeats();
                break;
            case 3:
                System.exit(0);
                break;

        }

    }
    // Available Movies
    static void availableMovies() {

        Integer[] options = {1, 2, 3, 4, 5};
        int userMovieChoices = JOptionPane.showOptionDialog(null,
                "Select a movie:\n" +
                        "1. Action Blast\n" +
                        "2. Comedy Hour\n" +
                        "3. Drama Nights\n" +
                        "4. Sci-Fi Saga\n" +
                        "5. Exit",
                "Ticket Booking System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

        switch(userMovieChoices) {
            case 0:
                availableShowtimes();
                break;
            case 1:
                availableShowtimes();
                break;
            case 2:
                availableShowtimes();
                break;
            case 3:
                availableShowtimes();
                break;
            case 4:
                System.exit(0);
                break;
        }

    }

    // Available Showtime
    static void availableShowtimes() {

        Integer[] options = {1, 2, 3, 4, 5};
        int userMovieTimeChoices = JOptionPane.showOptionDialog(null,
                "Select a time:\n" +
                        "1. 1:00 - Regular (450)\n" +
                        "2. 3:00 - Regular (450)\n" +
                        "3. 5:00 - 3D (950)\n" +
                        "4. 7:00 - Director's Cut (1500)\n" +
                        "5. Exit\n",
                "Ticket Booking System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

    }

    // Available Seats:
   static void availableSeats() {

       Integer[] options = {1, 2, 3, 4, 5};
       int userMovieTimeChoices = JOptionPane.showOptionDialog(null,
               "Available seats to reserve:\n" +
                       "[1.] Vacant\n" +
                       "[2.] Vacant\n" +
                       "[3.] Vacant\n" +
                       "[4.] Vacant\n" +
                       "[5.] Exit\n",
               "Ticket Booking System",
               JOptionPane.DEFAULT_OPTION,
               JOptionPane.INFORMATION_MESSAGE,
               null,
               options,
               options[0]);

       switch(userMovieTimeChoices) {
           case 0:
               JOptionPane.showMessageDialog(null, "Work in progress.");
               break;
           case 1:
               JOptionPane.showMessageDialog(null, "Work in progress.");
               break;
           case 2:
               JOptionPane.showMessageDialog(null, "Work in progress.");
               break;
           case 3:
               JOptionPane.showMessageDialog(null, "Work in progress.");
               break;
           case 4:
               System.exit(0);
               break;
       }
   }
}
