package exercise1;

public class Parrot extends Bird {
	
	/**
	 * Default constructor
	 * Creates a nameless parrot
	*/
	public Parrot() {
		super();
		System.out.println("Parrot Constructor called");
	}
	
	/**
	 * Constructor
	 * Creates a parrot
	 * @param name (Name of the parrot)
	*/
	public Parrot(String name) {
		super(name);
		System.out.println("Parrot Constructor with name called");
	}
	
	/**Prints parrot sound*/
	public void makeSound() {
		System.out.println("Squawk!");
	}
	
	/**Returns animal type (Parrot)*/
	public String getAnimalType() {
		return "Parrot";
	}

}
