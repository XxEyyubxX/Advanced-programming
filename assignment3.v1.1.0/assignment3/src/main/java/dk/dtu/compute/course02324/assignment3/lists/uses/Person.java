package dk.dtu.compute.course02324.assignment3.lists.uses;

import dk.dtu.compute.course02324.assignment3.lists.implementations.GenericComparator;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class Person implements Comparable<Person>{

    final public String name;

    final public double weight;

    private int age;


    Person(@NotNull String name, @NotNull double weight, @NotNull int age) {
        if (name == null || name.isEmpty() || weight < 0 || age < 0) {
            throw new IllegalArgumentException("A persons must be initialized with a" +
                    "(non null) and a name and an weight greater than 0\n" +
                        " The age must also be greater than 0\n");
        }
        this.name = name;
        this.weight = weight;
        this.age=age;
    }

    // Helps getting the name in PersonsGUI
    public String getName() {
        return this.name;
    }

    // Helps getting the weight in PersonsGUI
    public double getWeight() {
        return this.weight;
    }

    // Changed the return statement for the weight comparison so it
    // will sort people with the same name but different weights


    // for returning the age
    public int getAge(){ return this.age;}

    @Override
    public int compareTo(@NotNull Person o) {
        if (o == null) {
            throw new IllegalArgumentException("...");
        }
        int result = this.name.compareTo(o.name);
        if (result != 0) {
            return result;
        }
        return Double.compare(this.weight, o.weight);
    }

    /**
     * Computes a simple string representation of this object.
     *
     * @return a string representation of this object
     */
    @Override
    public String toString() {
        // This could be automatically generated, but this automatically
        // generated representation is a bit too verbose. Therefore, we
        // chose a simpler representation here.
        return name + ", " + weight + "kg, " + age + "years";
    }

    /*
     * The following two methods must be implemented in order to respect the contract of objects
     * with respect to equals(), hashCode() and compareTo() methods. The details and reasons
     * as to why will be discussed much later.
     *
     * The implementations can be done fully automatically my IntelliJ (using the two attributes
     * of person).
     *
     * @param o
     * @return
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Person person = (Person) o;
        return Double.compare(weight, person.weight) == 0 && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weight);
    }


}