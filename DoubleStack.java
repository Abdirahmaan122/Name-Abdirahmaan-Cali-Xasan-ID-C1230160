import java.util.Arrays;
import java.util.EmptyStackException;



public class DoubleStack {
    private static final int INITIAL_CAPACITY = 3;
    private double[] elements;
    private int count;

    public DoubleStack() {
        this(INITIAL_CAPACITY);
    }

    public DoubleStack(int capacity) {
        elements = new double[capacity];
        count = 0;
    }

    public int getCount() {
        return count;
    }

    public void add(double value) {
        if (count == elements.length)
            grow();
        elements[count++] = value;
    }

    public double remove() {
        if (isVacant())
            throw new EmptyStackException();
        double val = elements[--count];
        elements[count] = 0; // optional: memory clear
        return val;
    }

    public double topValue() {
        if (isVacant())
            throw new EmptyStackException();
        return elements[count - 1];
    }

    public boolean isVacant() {
        return count == 0;
    }

    private void grow() {
        elements = Arrays.copyOf(elements, elements.length * 2);
    }

    public void showItems() {
        if (isVacant()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Double stack elements:");
        for (int i = 0; i < count; i++)
            System.out.println(elements[i]);
    }
}
