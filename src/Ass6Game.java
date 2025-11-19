// 314710575 Almog Toledano

import levels.WideEasyLevel;
import game.GameFlow;
import levels.Green3Level;
import levels.DirectHitLevel;
import animations.AnimationRunner;
import levels.LevelInformation;


import java.util.ArrayList;
import java.util.List;

/**
 * The main class for running the "Arkanoid" game.
 */
public class Ass6Game {
    /**
     * The entry point of the game.
     *
     * @param args command line arguments.
     */
    public static void main(String[] args) {
        List<LevelInformation> levels = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("1")) {
                levels.add(new DirectHitLevel());
            }
            if (args[i].equals("2")) {
                levels.add(new WideEasyLevel());
            }
            if (args[i].equals("3")) {
                levels.add(new Green3Level());
            }
        }
        if (levels.isEmpty()) {
            levels.add(new DirectHitLevel());
            levels.add(new WideEasyLevel());
            levels.add(new Green3Level());
        }
        AnimationRunner ar = new AnimationRunner();
        GameFlow gameFlow = new GameFlow(ar, ar.getGui().getKeyboardSensor());
        gameFlow.runLevels(levels);
    }
}
