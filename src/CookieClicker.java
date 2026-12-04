// Swing, AWT, and file I/O imports for building the window and persisting the click count
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CookieClicker {

    // Persistent save file path, game state, UI labels, and player instance
    private static final Path COUNT_FILE = Paths.get(System.getProperty("user.home"), ".cookie_clicker_count");
    private long count;
    private int milestone;
    private final JLabel counterLabel;
    private final JLabel milestoneLabel;
    private final Player player;

    public CookieClicker() {
        // Initialize saved click count, starting milestone, and player instance
        count = loadCount();
        setMilestone();
        player = new Player(this);

        // Configure the main application window and layout panel
        JFrame frame = new JFrame("Cookie Clicker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        JPanel panel = new JPanel(new BorderLayout());

        // Create and style the click counter label
        counterLabel = new JLabel("Clicks: " + count, SwingConstants.CENTER);
        counterLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        // * Create text label for cookie milestone
        milestoneLabel = new JLabel("Milestone: " + milestone, SwingConstants.CENTER);
        milestoneLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        // Create the cookie button and wire clicks to the player's cookie contribution
        JButton cookieButton = new JButton("Cookie");
        cookieButton.setFont(new Font("SansSerif", Font.PLAIN, 20));
        cookieButton.addActionListener(e -> {
            player.addCookies();
        });

        // Assemble all components into the panel and display the window
        panel.add(counterLabel, BorderLayout.NORTH);
        // * adds milestone panel
        panel.add(milestoneLabel, BorderLayout.SOUTH);
        panel.add(cookieButton, BorderLayout.CENTER);
        frame.add(panel);
        frame.setVisible(true);
    }

    // Thread-safe method called by any Player to update, persist, and display the shared cookie total
    public synchronized void addCookiesToTotal(long amount) {
        count += amount;
        // * Check and change milestone if count reaches a certain value (if possible, update milestone every time count is updated)
        setMilestone();
        saveCount(count);
        long updatedCount = count;
        int updatedMilestone = milestone;
        SwingUtilities.invokeLater(() -> {
            counterLabel.setText("Clicks: " + updatedCount);
            // * Update display text
            milestoneLabel.setText("Milestone: " + updatedMilestone);
        });
    }

    // * Calculate milestone based on cookie count
    private void setMilestone() {
        // * Milestone is based on digits of 6: 6, 66, 666...
        // * Loop for calculating milestone
        long countNeeded = 0;
        for (int i = 0; count >= countNeeded; i++) {
            milestone = i;
            countNeeded += 6 * (long) Math.pow(10, i);
        }
    }

    // Load the saved click count from disk, or start at 0 if no valid save file exists
    private long loadCount() {
        if (Files.exists(COUNT_FILE)) {
            try {
                return Long.parseLong(Files.readString(COUNT_FILE).trim());
            } catch (IOException | NumberFormatException ignored) {
            }
        }
        return 0;
    }

    // Save the current click count to disk so it never resets
    private void saveCount(long value) {
        try {
            Files.writeString(COUNT_FILE, Long.toString(value));
        } catch (IOException ignored) {
        }
    }

    // Launch the Swing GUI on the Event Dispatch Thread
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CookieClicker::new);
    }
}
