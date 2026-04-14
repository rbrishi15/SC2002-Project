package control;

import boundary.GameUI;
import entity.combatant.Player;
import entity.item.Item;
import entity.level.Level;
import entity.level.LevelFactory;
import strategy.SpeedBasedOrder;
import util.CombatantFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the full game flow: setup, battle, end screen, replay.
 * SRP: handles game flow only — delegates battle to BattleEngine, display to GameUI.
 */
public class GameController {
    private GameUI ui;

    public GameController() {
        this.ui = new GameUI();
    }

    public void start() {
        boolean running = true;

        while (running) {
            ui.showWelcome();

            // 1. Player picks class
            int classChoice = ui.getClassChoice();

            // 2. Player picks 2 items (duplicates allowed)
            int[] itemChoices = new int[2];
            for (int i = 0; i < 2; i++) {
                itemChoices[i] = ui.getItemChoice(i + 1);
            }

            // 3. Player picks difficulty
            int diffChoice = ui.getDifficultyChoice();

            // Replay loop — same settings, fresh state
            boolean replay = true;
            while (replay) {
                // Create fresh player, items, and level for each attempt
                Player player = CombatantFactory.createPlayer(classChoice);
                List<Item> items = new ArrayList<>();
                for (int choice : itemChoices) {
                    items.add(CombatantFactory.createItem(choice));
                }
                player.setItems(items);

                Level level = LevelFactory.createLevel(diffChoice);

                ui.showBattleStart(player, level);

                // 4. Run battle
                BattleContext context = new BattleContext(player, level.getInitialSpawn());
                BattleEngine engine = new BattleEngine(context, new SpeedBasedOrder(), ui, level);
                BattleResult result = engine.runBattle();

                // 5. Show result
                if (result.isVictory()) {
                    ui.showVictory(result);
                } else {
                    ui.showDefeat(result);
                }

                // 6. End game options
                int endChoice = ui.getEndGameChoice();
                switch (endChoice) {
                    case 1:
                        // Replay with same settings — continue inner loop
                        break;
                    case 2:
                        // New game — break inner loop, continue outer loop
                        replay = false;
                        break;
                    case 3:
                        // Exit
                        replay = false;
                        running = false;
                        break;
                }
            }
        }

        ui.showGoodbye();
    }
}
