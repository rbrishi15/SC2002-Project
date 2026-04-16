import control.GameController;

/**
 * Entry point for the Turn-Based Combat Arena game.
 */
public class Main {
    public static void main(String[] args) {
        GameController controller = new GameController();
        controller.start();
    }
}
