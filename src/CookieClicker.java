// Import Swing components used to build the graphical window, button, label, and panel
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

// Import AWT classes for layout management and font styling
import java.awt.BorderLayout;
import java.awt.Font;

// Import file I/O classes to save and load the click count on disk so it never resets
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// Main class for the Cookie Clicker application
public class CookieClicker {

    // Path to the hidden file in the user's home folder where the click total is stored permanently
    private static final Path COUNT_FILE = Paths.get(System.getProperty("user.home"), ".cookie_clicker_count");

    // Variable that holds the current number of clicks in memory
    private long count;
    private int milestone;

    // Constructor that sets up the saved count and builds the game window
    public CookieClicker() {
        // Load the previously saved click count from disk when the game starts
        count = loadCount();

        // Create the main application window with the title "Cookie Clicker"
        JFrame frame = new JFrame("Cookie Clicker");
        // Stop the Java program completely when the user closes the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Set the window dimensions to 300 pixels wide by 200 pixels tall
        frame.setSize(300, 200);
        // Center the window in the middle of the screen
        frame.setLocationRelativeTo(null);

        // Create a container panel using BorderLayout to arrange the counter on top and the button in the center
        JPanel panel = new JPanel(new BorderLayout());

        // Create the text label showing the current click count, centered horizontally
        JLabel counterLabel = new JLabel("Clicks: " + count, SwingConstants.CENTER);

        // Set the counter text font to bold, size 24
        counterLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        // * Create text label for cookie milestone
        JLabel milestoneLabel = new JLabel("Milestone: " + milestone, SwingConstants.CENTER);
        milestoneLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        // Create the clickable "Cookie" button
        JButton cookieButton = new JButton("Cookie");
        // Set the button label font to plain, size 20
        cookieButton.setFont(new Font("SansSerif", Font.PLAIN, 20));
        // Attach a click listener that runs every time the user clicks the Cookie button
        cookieButton.addActionListener(e -> {
            // Increase the click counter by 1
            count++;
            // * Check and change milestone if count reaches a certain value (if possible, update milestone every time count is updated)
            setMilestone();
            // Immediately save the updated count to the file on disk so it is never lost
            saveCount(count);
            // Update the text label on screen to display the new count
            counterLabel.setText("Clicks: " + count);
            // * Update display text
            milestoneLabel.setText("Milestone: " + milestone);
        });

        // Place the counter label at the top (NORTH) of the panel
        panel.add(counterLabel, BorderLayout.NORTH);
        // * adds milestone panel
        panel.add(milestoneLabel, BorderLayout.SOUTH);
        // Place the cookie button in the middle (CENTER) of the panel
        panel.add(cookieButton, BorderLayout.CENTER);

        // Add the panel into the main window frame
        frame.add(panel);
        // Make the window visible on screen
        frame.setVisible(true);
    }

    // * Calculate milestone based on cookie count
    private void setMilestone() {
        // * Milestone is based on digits of 6: 6, 66, 666...
        // * Loop for calculating milestone
        int countNeeded = 0;
        for (int i = 0; count >= countNeeded; i++) {
            milestone = i;
            countNeeded += 6 * Math.pow(10, i);
        }
    }


    // Helper method that reads the saved click count from the file on disk
    private long loadCount() {
        // Check if the save file already exists from a previous run
        if (Files.exists(COUNT_FILE)) {
            try {
                // Read the text from the file, remove extra whitespace, and convert it into a long number
                return Long.parseLong(Files.readString(COUNT_FILE).trim());
            } catch (IOException | NumberFormatException ignored) {
                // If the file cannot be read or isn't a valid number, fall back to 0 below
            }
        }
        // Start at 0 only if no saved count file exists yet
        return 0;
    }

    // Helper method that writes the current click count to the file on disk
    private void saveCount(long value) {
        try {
            // Convert the count number into text and write it to the save file
            Files.writeString(COUNT_FILE, Long.toString(value));
        } catch (IOException ignored) {
            // Ignore write errors so the game keeps running smoothly
        }
    }

    // Program entry point that Java calls when starting the application
    public static void main(String[] args) {
        // Launch the Swing GUI safely on the Event Dispatch Thread
        SwingUtilities.invokeLater(CookieClicker::new);
    }
}
