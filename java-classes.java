
/*
class Student{
    int id;
    String name;
    String email;
}
class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println("id:" +s1.id);
        System.out.println("name:" +s1.name);
        System.out.println("email:" +s1.email);
        s1.id = 1;
        s1.name = "ravi";
        s1.email = "ravi@gmail.com";
        System.out.println("id:" +s1.id);
        System.out.println("name:" +s1.name);
        System.out.println("email:" +s1.email);
    }
}
*/
class Instructor{
    int instructorid;
    String instructorName;
    String instructorEmail;
    String specialization;
    
    public void details2(){
        System.out.println("instructorid:" +instructorid);
        System.out.println("instructorName:" +instructorName);
        System.out.println("instructorEmail:" +instructorEmail);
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
        s1.details();
        s1.id = 1;
        s1.name = "ravi";
        s1.email = "ravi@gmail.com";
        s1.details();
        System.out.println("===========Instructor Details==========");
        Instructor i1 = new Instructor();
        i1.details2();
        i1.instructorid = 2;
        i1.instructorName = "raksha";
        i1.instructorEmail = "raksha@gmail.com";
        i1.specialization = "PCMB";
        i1.details2();
    }
}
 


