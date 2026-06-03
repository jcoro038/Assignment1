package exercise1;

public class Mammal extends Animal {
	private static int numberOfMammals = 0;
	
	/**
	 * Default constructor
	 * Creates a nameless mammal
	*/
	public Mammal() {
		super();
		numberOfMammals++;
		System.out.println("Mammal Constructor called");
	}
	
	/**
	 * Constructor
	 * Creates a mammal
	 * @param name (Name of the mammal)
	*/
	public Mammal(String name) {
		super(name);
		numberOfMammals++;
		System.out.println("Mammal Constructor with name called");
	}
	
	/**Prints mammal sound*/
	public void makeSound() {
		System.out.println("Mammal sound");
	}
	
	/**returns animal type (Mammal)*/
	public String getAnimalType() {
		return "Mammal";
	}
	
	/**returns total number of Mammals*/
	public int getNumberOfMammals() {
		return numberOfMammals;
	}

}
