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
public class Method_override2 {
    public static void main(String[] args){
        Dog myDog = new Dog();
        myDog.makeSound();

        Cat myCat = new Cat();
        myCat.makeSound();
    }
}
