public abstract class Animal implements Comparable<Animal>, Cloneable {
    private int dominance;

    /**
     * Constructor for the Animal class.
     *
     * @param dominance the dominance level of the animal
     */
    public Animal(int dominance) {
        this.dominance = dominance;
    }

    /**
     * Returns the dominance level of the animal.
     *
     * @return the dominance level as an integer
     */
    public int getDominance() {
        return this.dominance;
    }

    @Override
    public int compareTo(Animal other) {
        // Returns a positive value if this animal has a higher dominance (priority in queue)
        return Integer.compare(this.dominance, other.dominance);
    }

    @Override
    public Animal clone() {
        try {
            return (Animal) super.clone();
        } catch (CloneNotSupportedException e) {
            return null; // Safe exception handling without throwing checked exceptions
        }
    }

    @Override
    public String toString() {
        // Automatically returns the class name (e.g., "Lion", "Tiger")
        return this.getClass().getSimpleName();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Animal animal = (Animal) obj;
        return this.dominance == animal.dominance;
    }
}