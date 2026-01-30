package Inheritance;
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
class Person{
    String name;
    String email;
    
    public void talk(){
        System.out.println("Talking!!");
    }
}

class Student extends Person{
    // String name;
    // String email;
    int sId;
    String city;
    public void study(){
    System.out.println("Studying!!");
}
@Override // label
public String toString(){
    return "Student[sId=" +sId+ ", name=" +name + ", email" +email+ ",city=" +city+ "]";
}

}
class Instructor extends Person{
    // String name;
    // String email;
    int iId;
    String specialization;
    public void teach(){
    System.out.println("Teaching!!");
    }
    

public String toString(){
    return "Student[iId=" +iId+ ", name=" +name + ", email" +email+ ",specialization=" +specialization+ "]";
}
}

class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.talk();
        s1.study();
        System.out.println(s1);
        
        Instructor i1 = new Instructor();
        i1.talk();
        i1.teach();
        System.out.println(i1);
        
    }
}