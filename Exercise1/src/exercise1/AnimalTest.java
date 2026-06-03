package exercise1;

public class AnimalTest extends Animal {
	
	public static void main(String[] args) {
		
		/**Create arrays for each class*/
		Animal[] animals = new Animal[4]; 
		Mammal[] mammals = new Mammal[4]; 
		Bird[] birds = new Bird[4]; 
		Dog[] dogs = new Dog[4];
		Parrot[] parrots = new Parrot[4];
		
		/**Instantiate each class constructor*/
		animals[0] = new Animal();
		animals[1] = new Animal();
		animals[2] = new Animal("Named animal");
		animals[3] = new Animal("Named animal");
		
		mammals[0] = new Mammal();
		mammals[1] = new Mammal();
		mammals[2] = new Mammal("a");
		mammals[3] = new Mammal("b");
		
		birds[0] = new Bird();
		birds[1] = new Bird();
		birds[2] = new Bird("a");
		birds[3] = new Bird("b");
		
		dogs[0] = new Dog();
		dogs[1] = new Dog();
		dogs[2] = new Dog("a");
		dogs[3] = new Dog("b");
		
		parrots[0] = new Parrot();
		parrots[1] = new Parrot();
		parrots[2] = new Parrot("a");
		parrots[3] = new Parrot("b");
		
		/**Traverse each instance's sound method*/
		System.out.println("Animals making sounds:");
		
		for (int i = 0; i < animals.length; i++) {
			animals[i].makeSound();
		}
		
		System.out.println("Mammals making sounds:");
		
		for (int i = 0; i < mammals.length; i++) {
			mammals[i].makeSound();
		}
		
		System.out.println("Birds making sounds:");
		
		for (int i = 0; i < birds.length; i++) {
			birds[i].makeSound();
		}
		
		System.out.println("Dogs making sounds:");
		
		for (int i = 0; i < dogs.length; i++) {
			dogs[i].makeSound();
		}
		
		System.out.println("Parrots making sounds:");
		
		for (int i = 0; i < parrots.length; i++) {
			parrots[i].makeSound();
		}
		
		/**Return the final count of each static variable*/
		System.out.println("Total number of animals: " + animals[3].getNumberOfAnimals());
		System.out.println("Total number of mammals: " + dogs[3].getNumberOfMammals());
		System.out.println("Total number of birds: " + parrots[3].getNumberOfBirds());
	}
	
}
