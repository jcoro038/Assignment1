package exercise1;

public class Animal implements SoundsMaker {
	/**Declare class variables (animal names and overall count)*/
	private static int numberOfAnimals = 0;
	private String name;
	
	/**
	 * Default constructor
	 * Creates an animal named "Unknown animal"
	*/
	public Animal() {
		numberOfAnimals++;
		System.out.println("Animal Constructor called");
		this.name = "Unknown animal";
	}
	
	/**
	 * Constructor
	 * Creates animal
	 * @param name (Name of the animal)
	*/
	public Animal(String name) {
		numberOfAnimals++;
		System.out.println("Animal Constructor with name called");
		this.name = name;
	}
	
	/**Returns the total number of animals*/
	public int getNumberOfAnimals() {
		return numberOfAnimals;
	}
	
	/**Returns the animal type (unknown)*/
	public String getAnimalType() {
		return "Unknown animal";
	}
	
	/**Prints out animal's sound effect*/
	public void makeSound() {
		System.out.println(name + " sound");
	}
}
