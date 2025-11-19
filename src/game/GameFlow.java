// 314710575 Almog Toledano

package game;

import animations.AnimationRunner;
import animations.EndGameScreen;
import animations.KeyPressStoppableAnimation;
import biuoop.KeyboardSensor;
import levels.LevelInformation;
import score.Counter;

import java.util.List;

/**
 * The GameFlow class is responsible for managing the flow of the game,
 * including running multiple levels, keeping track of the player's score,
 * and displaying the end game screen.
 */
public class GameFlow {

    private KeyboardSensor keyboardSensor;
    private AnimationRunner animationRunner;
    private Counter allGamesScore;
    private boolean win;

    /**
     * Constructs a new GameFlow instance.
     *
     * @param ar The AnimationRunner responsible for running the game animations.
     * @param ks  The KeyboardSensor used for user input.
     */
    public GameFlow(AnimationRunner ar, KeyboardSensor ks) {
            this.animationRunner = ar;
            this.keyboardSensor = ks;
            this.allGamesScore = new Counter(0);
            this.win = true;
    }

    /**
     * Runs the given list of levels sequentially.
     * For each level, it creates a GameLevel instance, initializes it, and runs
     * it until there are no remaining blocks or balls.
     * After playing all the levels, it displays an end game screen with the
     * final score and win/loss status.
     *
     * @param levels The list of LevelInformation objects representing the
     *               levels to be played.
     */
    public void runLevels(List<LevelInformation> levels) {
        for (LevelInformation levelInfo : levels) {
            // Create a GameLevel instance for the current level
            GameLevel level = new GameLevel(levelInfo, this.keyboardSensor,
                    this.animationRunner, this.allGamesScore);

            level.initialize();
            // Run the level until there are no remaining blocks or balls
            while (level.getRemainingBlocks().getValue() != 0
                    && level.getRemainingBalls().getValue() != 0) {
                level.run();
            }
            // Check if the player lost all the balls
            if (level.getRemainingBalls().getValue() == 0) {
                this.win = false;
                break;
            }
        }
        // Create the end game screen with the final score and win/loss status
        EndGameScreen eds = new EndGameScreen(this.allGamesScore, this.win, this.keyboardSensor);
        // Create a KeyPressStoppableAnimation to display the end game screen
        KeyPressStoppableAnimation keyPress = new KeyPressStoppableAnimation(this.keyboardSensor,
                KeyboardSensor.SPACE_KEY, eds);
        // Run the end game screen animation
        this.animationRunner.run(keyPress);
        // Close the GUI
        this.animationRunner.getGui().close();
    }
}