/**
 * Represents the ark that manages the entry of animals.
 * The ark employs a SpeciesQueue to organize animals based on their dominance.
 */
public class Ark {
    private SpeciesQueue<Animal> queue;

    /**
     * Constructs a new Ark with an empty queue.
     */
    public Ark() {
        this.queue = new SpeciesQueue<>();
    }

    /**
     * Adds a new animal to the ark's entry queue.
     *
     * @param animal the animal to add to the queue
     */
    public void add(Animal animal) {
        this.queue.add(animal);
    }

    /**
     * Enters the first animal in the queue into the ark and prints a confirmation message.
     * The animal is removed from the queue in the process.
     */
    /**
     * Enters the first animal in the queue into the ark and prints a confirmation message.
     * The animal is removed from the queue in the process.
     *
     * @throws EmptyQueueException if the queue is empty, as defined by the underlying remove operation
     */
    public void enterToArk() {
        Animal animal = this.queue.remove();
        System.out.println("A " + animal.toString() + " entered the ark");
    }

    /**
     * Enters all animals currently in the queue into the ark, one by one.
     */
    public void enterAllToArk() {
        while (!this.queue.isEmpty()) {
            this.enterToArk();
        }
    }

    /**
     * Displays the current state of the queue to the standard output.
     * The names of the animals are printed in order, separated by commas.
     */
    public void showQueue() {
        final String SEPARATOR = ", ";
        String result = "";
        boolean isFirst = true;
        // Iterate through the queue using the iterator provided by SpeciesQueue
        for (Animal animal : this.queue) {
            if (!isFirst) {
                result += SEPARATOR;
            }
            result += animal.toString();
            isFirst = false;
        }

        System.out.println(result);
    }
}