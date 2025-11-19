// 314710575 Almog Toledano

package score;

/**
 * The Counter class represents a simple counter.
 */
public class Counter {
    private int counter;
    /**
     * Creates a new Counter with the given initial value.
     *
     * @param counter the initial value of the counter
     */
    public Counter(int counter) {
        this.counter = counter;
    }
    /**
     * Increases the counter value by the given number.
     *
     * @param number the number to increase the counter by
     */
    public void increase(int number) {
        this.counter += number;
    }

    /**
     * Decreases the counter value by the given number.
     *
     * @param number the number to decrease the counter by
     */
    public void decrease(int number) {
        this.counter -= number;
    }

    /**
     * Returns the current value of the counter.
     *
     * @return the current value of the counter
     */
    public int getValue() {
        return this.counter;
    }
}