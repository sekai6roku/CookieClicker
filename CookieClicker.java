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
    private static final Path COUNT_FILE = Paths.get(System.getProperty("user.home"), ".cookie_clicker_count");
    private long count;

    public CookieClicker() {
        count = loadCount();

        JFrame frame = new JFrame("Cookie Clicker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel counterLabel = new JLabel("Clicks: " + count, SwingConstants.CENTER);
        counterLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JButton cookieButton = new JButton("Cookie");
        cookieButton.setFont(new Font("SansSerif", Font.PLAIN, 20));
        cookieButton.addActionListener(e -> {
            count++;
            saveCount(count);
            counterLabel.setText("Clicks: " + count);
        });

        panel.add(counterLabel, BorderLayout.NORTH);
        panel.add(cookieButton, BorderLayout.CENTER);

        frame.add(panel);
        frame.setVisible(true);
    }

    private long loadCount() {
        if (Files.exists(COUNT_FILE)) {
            try {
                return Long.parseLong(Files.readString(COUNT_FILE).trim());
            } catch (IOException | NumberFormatException ignored) {
            }
        }
        return 0;
    }

    private void saveCount(long value) {
        try {
            Files.writeString(COUNT_FILE, Long.toString(value));
        } catch (IOException ignored) {
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CookieClicker::new);
    }
}
