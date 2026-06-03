package exercise1;

public class Bird extends Animal {
	/**Declare int class variable for overall count*/
	private static int numberOfBirds = 0;
	
	/**
	 * Default constructor
	 * Creates a nameless bird
	*/
	public Bird() {
		super();
		numberOfBirds++;
		System.out.println("Bird Constructor called");
	}
	
	/**
	 * Constructor
	 * Creates a bird
	 * @param name (Name of the bird)
	*/
	public Bird(String name) {
		super(name);
		numberOfBirds++;
		System.out.println("Bird Constructor with name called");
	}
	
	/**Prints bird sound*/
	public void makeSound() {
		System.out.println("Bird sound");
	}
	
	/**Returns animal type (bird)*/
	public String getAnimalType() {
		return "Bird";
	}
	
	/**Returns total number of birds*/
	public int getNumberOfBirds() {
		return numberOfBirds;
	}

}
