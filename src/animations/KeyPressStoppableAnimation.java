// 314710575 Almog Toledano

package animations;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * The KeyPressStoppableAnimation class represents an animation that can be
 * stopped by pressing a key. It wraps another animation and stops it when the
 * specified key is pressed.
 */
public class KeyPressStoppableAnimation implements Animation {
    private KeyboardSensor keyboardSensor;
    private String key;
    private Animation animation;
    private boolean stop;
    private boolean isAlreadyPressed;
    /**
     * Constructs a new KeyPressStoppableAnimation object.
     *
     * @param sensor the keyboard sensor used to detect key presses.
     * @param key            the key that should stop the animation when pressed.
     * @param animation      the animation to be wrapped and stopped.
     */
    public KeyPressStoppableAnimation(KeyboardSensor sensor, String key, Animation animation) {
        this.keyboardSensor = sensor;
        this.key = key;
        this.animation = animation;
        this.stop = false;
        this.isAlreadyPressed = true;
    }
    /**
     * Performs one frame of the key press stoppable animation.
     *
     * @param d the DrawSurface to draw the animation on.
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        this.animation.doOneFrame(d);
        if (keyboardSensor.isPressed(key)) {
            if (isAlreadyPressed) {
                return;
            }
            this.stop = true;
        } else {
            this.isAlreadyPressed = false;
        }
    }
    /**
     * Checks if the key press stoppable animation should stop.
     *
     * @return true if the animation should stop, false otherwise.
     */
    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}