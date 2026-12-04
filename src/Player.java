// Player class that contributes cookies to the shared CookieClicker game total
public class Player {

    private final CookieClicker game;

    public Player(CookieClicker game) {
        this.game = game;
    }

    // Add 1 cookie to the shared total count in CookieClicker
    public void addCookies() {
        game.addCookiesToTotal(1);
    }
}
