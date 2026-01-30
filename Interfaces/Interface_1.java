package Interfaces;

interface Animal{
    public void makeSound();
}
class Dog implements Animal{
    public void makeSound(){
        System.out.println("Bark");
    }
}
public class Interface_1 {
    public static void main(String[] args){
        Dog myDog = new Dog();
        myDog.makeSound();
    }
}
