//Extends PersonSet to convert metric values to imperial.
public class PersonImperialSet extends PersonSet {

    //Converts values before adding to the set.

    @Override
    public void add(Person p) {
        p.setHeight(convertHeight(p.getHeight()));
        p.setWeight(convertWeight(p.getWeight()));
        super.add(p); // must be last
    }

    //convert centimeter to inches
    private double convertHeight(double height) {
        return height / 2.54;
    }

    //Converts kilograms to pounds.
    
    private double convertWeight(double weight) {
        return weight * 2.20462;
    }
}