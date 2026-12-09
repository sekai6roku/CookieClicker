// Import RNG
import java.util.Random;
// Player class that contributes cookies to the shared CookieClicker game total
public class Player {

    private final CookieClicker game;
    private final Random random = new Random();

    // Player Stats
    private long cookieCount;
    private long cookieMilestone;
    private double cookieFortune = 1.0;

    public Player(CookieClicker game) {
        this.game = game;
    }

    // Add cookies to the shared total count in CookieClicker based on cookieFortune
    public void addCookies() {
        int amount = (int) cookieFortune;
        // * roll an rng using the decimals of cookieFortune as a percentage chance to gain an extra cookie. eg. 6.5 cookie fortunes gives 6 guaranteed cookies and 50% chance to gain an extra.
        if (random.nextDouble() < (cookieFortune - amount)) {
            amount++;
        }
        game.addCookiesToTotal(amount);
    }

    // Add cookies directly to count, separate from the rolled count
    public void addCookies(int amount) {
        game.addCookiesToTotal(amount);
    }
}
