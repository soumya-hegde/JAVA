package Inheritance;

class Person{
    public String name;
    protected int age;
    private int aadhar;
    public int getAadhar(){
        return aadhar;
    }
    Person(String name, int age, int aadhar){
        this.name = name;
        this.age = age;
        this.aadhar = aadhar;
    }
}
class Employee extends Person{
    public int eId;
    public int salary;

    Employee(String name, int age, int aadhar, int eId,int salary){
        super(name, age, aadhar);
        this.eId = eId;
        this.salary = salary;
    }

    public void details(){
        System.out.println("name=" +name+ ",age=" +age+ ",aadhar=" +getAadhar()+ ",eId=" +eId+ ",salary=" +salary );
    }
}
public class Access_Specifier {
    public static void main(String[] args){
        Employee e1 = new Employee("soumya", 25, 789987789, 1, 1000000);
        e1.details();
    }
}


//run - PS F:\JAVASCRIPT\java> java Inheritance.Access_Specifier