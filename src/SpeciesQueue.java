import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class SpeciesQueue<T extends Comparable<T> & Cloneable> implements Iterable<T>, Cloneable {

    private static final int INITIAL_CAPACITY = 10;
    private static final int GROWTH_FACTOR = 2;

    private Object[] elements;
    private int size;

    /**
     * Default constructor initializing the queue with a capacity of 10.
     */
    public SpeciesQueue() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.size = 0;
    }

    /**
     * Adds a new element to the queue according to its dominance and group.
     *
     * @param element the element to add
     * @throws InvalidInputException if the element is null
     */
    public void add(T element) {
        if (element == null) {
            throw new InvalidInputException("Cannot add a null element to the queue.");
        }

        if (this.size == this.elements.length) {
            resize();
        }

        int insertIndex = findInsertIndex(element);

        // Shift elements to the right to make room for the new element
        for (int i = this.size; i > insertIndex; i--) {
            this.elements[i] = this.elements[i - 1];
        }

        this.elements[insertIndex] = element;
        this.size++;
    }

    /**
     * Removes and returns the element at the head of the queue.
     *
     * @return the removed element
     * @throws EmptyQueueException if the queue is empty
     */
    @SuppressWarnings("unchecked")
    public T remove() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot remove from an empty queue.");
        }
        T head = (T) this.elements[0];

        // Shift elements to the left
        for (int i = 0; i < this.size - 1; i++) {
            this.elements[i] = this.elements[i + 1];
        }
        this.elements[this.size - 1] = null; // Clear the last reference
        this.size--;

        return head;
    }

    /**
     * Returns the element at the head of the queue without removing it.
     *
     * @return the head element
     * @throws EmptyQueueException if the queue is empty
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot peek into an empty queue.");
        }
        return (T) this.elements[0];
    }

    /**
     * Returns the number of elements in the queue.
     *
     * @return the size of the queue
     */
    public int size() {
        return this.size;
    }

    /**
     * Checks if the queue is empty.
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Creates a deep copy of the queue.
     *
     * @return a cloned SpeciesQueue, or null if cloning fails
     */
    @Override
    @SuppressWarnings("unchecked")
    public SpeciesQueue<T> clone() {
        try {
            SpeciesQueue<T> clonedQueue = (SpeciesQueue<T>) super.clone();
            clonedQueue.elements = new Object[this.elements.length];
            clonedQueue.size = this.size;

            for (int i = 0; i < this.size; i++) {
                T originalElement = (T) this.elements[i];
                Method cloneMethod = originalElement.getClass().getMethod("clone");
                clonedQueue.elements[i] = cloneMethod.invoke(originalElement);
            }
            return clonedQueue;

        } catch (CloneNotSupportedException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            return null; // Return null on exception as per requirements
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new QueueIterator();
    }

    // --- Helper Methods ---

    /**
     * Doubles the size of the internal array when it is full.
     */
    private void resize() {
        Object[] newArray = new Object[this.elements.length * GROWTH_FACTOR];
        for (int i = 0; i < this.size; i++) {
            newArray[i] = this.elements[i];
        }
        this.elements = newArray;
    }

    /**
     * Finds the correct index to insert a new element based on dominance and class grouping.
     *
     * @param newElement the element to be inserted
     * @return the calculated insertion index
     */
    @SuppressWarnings("unchecked")
    private int findInsertIndex(T newElement) {
        int insertIndex = 0;

        for (int i = 0; i < this.size; i++) {
            T currentElement = (T) this.elements[i];

            // If newElement has higher dominance, it should be inserted before currentElement
            if (newElement.compareTo(currentElement) > 0) {
                return i;
            }

            // If dominance is equal, group by class
            if (newElement.compareTo(currentElement) == 0) {
                if (newElement.getClass() == currentElement.getClass()) {
                    return i; // Insert at the beginning of the group
                }
            }
            insertIndex++;
        }
        return insertIndex; // Insert at the end if it has the lowest dominance
    }

    // --- Inner Iterator Class ---

    /**
     * An iterator for the SpeciesQueue.
     */
    private class QueueIterator implements Iterator<T> {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return (T) elements[currentIndex++];
        }
    }
}
