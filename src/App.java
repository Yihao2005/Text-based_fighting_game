import ui.FightingGame;
import ui.Login;

public class App {
    public static void main(String[] args) {
        /*
        Login  login = new Login();
        login.start();
         */

        FightingGame game = new FightingGame();
        game.gameStart("AAA");
    }
}
