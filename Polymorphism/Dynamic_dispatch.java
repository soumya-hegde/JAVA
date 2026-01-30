package Polymorphism;

class Animal{
    public void makeSound(){
        System.out.println("animal is making sound...");
    }
}
class Dog extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Bark");
    }
}

class Cat extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Meow");
    }
} 
public class Dynamic_dispatch {
    public static void main(String[] args){
        // Animal a;
        // a = new Dog();
        // a.makeSound();
        Animal a= new Dog();
        a.makeSound();
        
        a = new Cat();
        a.makeSound();
    }
}
