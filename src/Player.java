// Class representing a player who contributes cookies to the shared game total
public class Player {

    // Reference to the shared CookieClicker game instance
    private final CookieClicker game;

    // Constructor that connects this player to the shared CookieClicker instance
    public Player(CookieClicker game) {
        // Store the shared game reference
        this.game = game;
    }

    // Single function allowing this player to add cookies to the total count
    public void addCookies() {
        // Add 1 cookie to the shared total count in CookieClicker
        game.addCookiesToTotal(1);
    }
}
