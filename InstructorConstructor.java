// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Instructor{
    int id;
    String name;
    String email;
    String specialization;
    
    //constructor
    public Instructor(int id, String name, String email, String specialization) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.specialization = specialization;
    }
    
    public void details2(){
        System.out.println("id:" +id);
        System.out.println("name:" +name);
        System.out.println("email:" +email);
        System.out.println("specialization:" +specialization);
    }
}

class Student{
    int id;
    String name;
    String email;
    
    public void details(){
        System.out.println("id:" +id);
        System.out.println("name:" +name);
        System.out.println("email:" +email);
    }
}
class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println("===========Instructor Details==========");
        Instructor i1 = new Instructor(1,"raksha", "raksha@gmail.com", "PCMB");
        i1.details2();
    }
}


/*Check -
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Student{
    int id;
    String name;
    String email;
    
    //constructor
    public Student() {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
    public void details2(int id, String name, String email){
        System.out.println("id:" +id);
        System.out.println("name:" +name);
        System.out.println("email:" +email);
    }
}

class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
    //    Student s2 = new Student(2,"ravi", "ravi@gmail.com");
        System.out.println("===========Student Details==========");
        s1.details2(1,"raksha", "raksha@gmail.com");
     //   s2.details2();
    }
}
*/