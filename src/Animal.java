import java.util.Objects;

/**
 * An abstract base class representing an animal in Noah's Ark.
 * Animals are comparable based on their dominance level and can be cloned.
 */
public abstract class Animal implements Comparable<Animal>, Cloneable {
    private int dominance;

    /**
     * Constructs a new Animal with the specified dominance level.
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

    /**
     * Compares this animal with another animal based on their dominance.
     *
     * @param other the other animal to compare to
     * @return a negative integer, zero, or a positive integer as this animal's
     *         dominance is less than, equal to, or greater than the specified animal's
     */
    @Override
    public int compareTo(Animal other) {
        // Returns a positive value if this animal has a higher dominance (priority in queue)
        return Integer.compare(this.dominance, other.dominance);
    }

    /**
     * Creates and returns a copy of this animal.
     *
     * @return a clone of this Animal instance, or null if cloning is not supported
     */
    @Override
    public Animal clone() {
        try {
            return (Animal) super.clone();
        } catch (CloneNotSupportedException e) {
            return null; // Safe exception handling without throwing checked exceptions
        }
    }

    /**
     * Returns the simple class name of this animal (e.g., "Lion", "Tiger").
     *
     * @return the name of the animal's species
     */
    @Override
    public String toString() {
        // Automatically returns the class name (e.g., "Lion", "Tiger")
        return this.getClass().getSimpleName();
    }

    /**
     * Checks if this animal is equal to another object.
     * Two animals are equal if they belong to the same class and have the same dominance level.
     *
     * @param object the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Animal animal = (Animal) object;
        return this.dominance == animal.dominance;
    }

    /**
     * Returns a hash code value for this animal.
     * The hash code is based on the dominance level and the class of the animal.
     *
     * @return a hash code value for this object
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.dominance, this.getClass());
    }
}