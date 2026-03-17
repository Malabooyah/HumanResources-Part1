import java.util.Collections;

//Extends PersonSet to maintain alphabetical order.

public class PersonOrderedSet extends PersonSet {

    //Adds Person and sorts list afterward.
 
    @Override
    public void add(Person p) {
        super.add(p);
        sort();
    }

    //Sorts the list using Person.compareTo().
    private void sort() {
        Collections.sort(people);
    }
}