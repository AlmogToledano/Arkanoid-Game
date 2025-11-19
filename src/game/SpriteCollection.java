// 314710575 Almog Toledano
package game;

import core.Sprite;
import biuoop.DrawSurface;
import java.util.ArrayList;
import java.util.List;

/**
 * The SpriteCollection class represents a collection of sprites.
 * It stores a list of all the sprites and provides methods to add sprites to
 * the collection, retrieve the list of sprites, call the timePassed() method
 * on all sprites in the collection, and draw all sprites on a given DrawSurface
 * object by calling their drawOn(d) method.
 */
public class SpriteCollection {
    private List<Sprite> sprites;

    /**
     * Instantiates a new Sprite collection.
     * Initializes a new empty list of sprites.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    /**
     * Adds the given sprite to the collection.
     * @param s the sprite to add
     */
    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }
    /**
     * removes the given sprite from the collection.
     * @param s the sprite to remove
     */
    public void removeSprite(Sprite s) {
        this.sprites.remove(s);
    }

    /**
     * Gets the list of all sprites in the collection.
     * @return the list of sprites
     */
    public List<Sprite> getSprites() {
        return sprites;
    }

    /**
     * Calls the timePassed() method on all sprites in the collection.
     */
    public void notifyAllTimePassed() {
        List<Sprite> spritesCopy = new ArrayList<>(sprites);
        for (Sprite s : spritesCopy) {
            s.timePassed();
        }
    }
    /**
     * Calls the drawOn(d) method on all sprites in the collection, using the
     * given DrawSurface object.
     * @param d the DrawSurface object to draw on
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite s : sprites) {
            s.drawOn(d);
        }
    }
}