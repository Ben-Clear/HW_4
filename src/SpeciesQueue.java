import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A generic queue that manages elements based on their dominance level.
 * Elements with the same dominance are grouped together.
 *
 * @param <T> The type of elements in this queue, must be Comparable and Cloneable.
 */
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
        shiftRight(insertIndex);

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
        shiftLeft();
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

    /**
     * Returns an iterator over the elements in this queue.
     *
     * @return an iterator instance
     */
    @Override
    public Iterator<T> iterator() {
        return new QueueIterator();
    }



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
            int comparison = newElement.compareTo(currentElement);

            // If newElement has higher dominance, it should be inserted before currentElement
            if (comparison > 0) {
                return i;
            }

            // If dominance is equal, group by class
            if (comparison == 0) {
                if (newElement.getClass() == currentElement.getClass()) {
                    return i; // Insert at the beginning of the group
                }
            }
            insertIndex++;
        }
        return insertIndex; // Insert at the end if it has the lowest dominance
    }

    /**
     * Shifts elements to the right starting from the specified index.
     * Used when adding an element to the middle of the queue.
     *
     * @param index the position from which to start shifting
     */
    private void shiftRight(int index) {
        for (int i = this.size; i > index; i--) {
            this.elements[i] = this.elements[i - 1];
        }
    }

    /**
     * Shifts all elements in the internal array one position to the left,
     * starting from the beginning of the queue.
     * This operation is used to maintain the queue structure after an element is removed,
     * ensuring the head of the queue is always at index 0.
     * The last element's reference is cleared to prevent memory leaks.
     */
    private void shiftLeft() {
        for (int i = 0; i < this.size - 1; i++) {
            this.elements[i] = this.elements[i + 1];
        }
        this.elements[this.size - 1] = null; // Clear the last reference
    }

    /**
     * An iterator for the SpeciesQueue.
     */
    private class QueueIterator implements Iterator<T> {
        private int currentIndex = 0;

        /**
         * Checks if there are more elements in the queue.
         *
         * @return true if there are more elements, false otherwise
         */
        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element
         * @throws NoSuchElementException if no more elements exist
         */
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