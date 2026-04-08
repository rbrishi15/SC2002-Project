package entity.level;

import entity.combatant.Enemy;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a difficulty level with initial and backup enemy spawns.
 */
public class Level {
    private String difficultyName;
    private List<Enemy> initialSpawn;
    private List<Enemy> backupSpawn;

    public Level(String difficultyName, List<Enemy> initialSpawn, List<Enemy> backupSpawn) {
        this.difficultyName = difficultyName;
        this.initialSpawn = new ArrayList<>(initialSpawn);
        this.backupSpawn = new ArrayList<>(backupSpawn);
    }

    public String getDifficultyName() {
        return difficultyName;
    }

    public List<Enemy> getInitialSpawn() {
        return initialSpawn;
    }

    public List<Enemy> getBackupSpawn() {
        return backupSpawn;
    }

    public boolean hasBackupSpawn() {
        return !backupSpawn.isEmpty();
    }
}
