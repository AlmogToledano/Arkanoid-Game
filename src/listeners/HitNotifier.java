// 314710575 Almog Toledano

package listeners;


/**
 * The HitNotifier interface represents an object that can notify hit events
 * to registered listeners.
 */
public interface HitNotifier {
    /**
     * Adds a hit listener to receive notifications of hit events.
     *
     * @param hl the hit listener to add
     */
    void addHitListener(HitListener hl);

    /**
     * Removes a hit listener from the list of registered listeners.
     *
     * @param hl the hit listener to remove
     */
    void removeHitListener(HitListener hl);
}