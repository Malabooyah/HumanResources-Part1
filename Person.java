//Represents a person with a name, height, weight

public class Person {
	private String name;
	private double height;
	private double weight;
	//person constructor
	public Person(String name, double height, double weight) {
		this.name = name;
		this.height = height;
		this.weight = weight;
	}
	
	public Person(Person other) {
		this.name = other.name;
		this.height = other.height;
		this.weight = other.weight;
	}
	
	public String getName() {
		return name;
	}
	
	public double getHeight() {
		return height;
	}
	
	public double getWeight() { 
		return weight;
	}
	//Updates height
	public void setHeight(double height) {
		this.height = height;
	}
	//Updates weight
	public void setWeight(double weight) {
		this.weight = weight;
	}
	
	@Override
    public String toString() {
        return String.format("%10s \ t%-10.2f\t%-10.2f", name, height, weight);
    }

	//For duplicate detection
	@Override
	public boolean equals(Object o ) {
		
		if (o == null)
			return false;
		
		if (o == this)
			return true;
		
		if (!(o instanceof Person))
			return false;
		
		Person p = (Person) o;
		
		return this.name.equals(p.name)
			&& Double.compare(this.height, p.height) == 0
			&& Double.compare(this.weight, p.weight) == 0;
	}
	//Sorting by name
	@Override
	public int compareTo(Person p) {
		return this.name.compareToIgnoreCase(p.name);
	}
}
	