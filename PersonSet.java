import java.util.ArrayList;

//Stores a collection of unique Person objects.
//Implements PersonList interface.

public class PersonSet implements PersonList {

    // Protected so subclasses (Part 2) can access it
    protected ArrayList<Person> people;

    
     //Initializes the internal list.
    
    public PersonSet() {
        people = new ArrayList<>();
    }

    //Adds a Person only if not already present (no duplicates).
     
    @Override
    public void add(Person p) {
        if (!people.contains(p)) {
            people.add(p);
        }
    }

    //Returns Person at specified index.
    @Override
    public Person get(int index) {
        return people.get(index);
    }

    //Converts all Person objects into formatted string output.
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Person p : people) {
            sb.append(p).append(System.lineSeparator());
        }

        return sb.toString();
    }

    //Prepends a header to the dataset.
    
    public String getFormattedData(String header) {
        return header + System.lineSeparator() + toString();
    }
}