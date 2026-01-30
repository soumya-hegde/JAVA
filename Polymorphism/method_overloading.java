package Polymorphism;

class Math{
    public int add(int a, int b){
        return a+b;
    }

    public int add(int a, int b, int c){
        return a+b+c;
    }
}
public class method_overloading {
    public static void main(String[] args){
        Math obj = new Math();
        System.out.println(obj.add(10,20));
        System.out.println(obj.add(10,20,30));
    }
}
