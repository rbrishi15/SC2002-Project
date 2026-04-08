package entity.level;

import entity.combatant.Enemy;
import entity.combatant.Goblin;
import entity.combatant.Wolf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Factory for creating level configurations.
 * Factory Pattern: centralizes level creation logic.
 */
public class LevelFactory {

    public static Level createLevel(int difficulty) {
        switch (difficulty) {
            case 1:
                return createEasy();
            case 2:
                return createMedium();
            case 3:
                return createHard();
            default:
                return createEasy();
        }
    }

    public static Level createEasy() {
        List<Enemy> initial = new ArrayList<>(Arrays.asList(
                new Goblin("Goblin A"),
                new Goblin("Goblin B"),
                new Goblin("Goblin C")
        ));
        List<Enemy> backup = new ArrayList<>();
        return new Level("Easy", initial, backup);
    }

    public static Level createMedium() {
        List<Enemy> initial = new ArrayList<>(Arrays.asList(
                new Goblin("Goblin A"),
                new Wolf("Wolf A")
        ));
        List<Enemy> backup = new ArrayList<>(Arrays.asList(
                new Wolf("Wolf B"),
                new Wolf("Wolf C")
        ));
        return new Level("Medium", initial, backup);
    }

    public static Level createHard() {
        List<Enemy> initial = new ArrayList<>(Arrays.asList(
                new Goblin("Goblin A"),
                new Goblin("Goblin B")
        ));
        List<Enemy> backup = new ArrayList<>(Arrays.asList(
                new Goblin("Goblin C"),
                new Wolf("Wolf A"),
                new Wolf("Wolf B")
        ));
        return new Level("Hard", initial, backup);
    }
}
