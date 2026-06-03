package exercise1;

public class Dog extends Mammal {
	
	/**
	 * Default constructor
	 * Creates a nameless dog
	*/
	public Dog() {
		super();
		System.out.println("Dog Constructor called");
	}
	
	/**
	 * Constructor
	 * Creates a dog
	 * @param name (Name of the dog)
	*/
	public Dog(String name) {
		super(name);
		System.out.println("Dog Constructor with name called");
	}
	
	/**Prints dog sound*/
	public void makeSound() {
		System.out.println("Woof!");
	}
	
	/**Returns animal type (dog)*/
	public String getAnimalType() {
		return "Dog";
	}

}
