public class PetDog {
  
    private String name;
    private int age;
    private String breed;
    
  
    public PetDog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }
    

    public void bark() {
        System.out.println(name + " is barking: Woof! Woof!");
    }
    
    public void spin() {
        System.out.println(name + " is spinning around!");
    }
    
    public void run() {
        System.out.println(name + " is running fast!");
    }
    
    public void displayInfo() {
        System.out.println("Dog Name: " + name);
        System.out.println("Age: " + age + " years");
        System.out.println("Breed: " + breed);
    }
    
   
    public static void main(String[] args) {
      
        PetDog myDog = new PetDog("Tommy", 3, "Golden Retriever");
        
      
        myDog.displayInfo();
        
       
        myDog.bark();
        myDog.spin();
        myDog.run();
    }
}