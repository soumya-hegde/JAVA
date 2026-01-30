
class Student{
   private int id;
   private String name;
   private String email;
    
    Student(int id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setEmail(String email){
        this.email = email;
    }
    
    @Override
    public String toString(){
        return "Student[id=" + id +", name=" + name + ", email=" + email + "]";
    } 
}
class Main {
    public static void main(String[] args) {
        Student s1 = new Student(1, "ravi", "ravi@gmail.com");
        System.out.println(s1);
        System.out.println(s1.getId());
        System.out.println(s1.getName());
        System.out.println(s1.getEmail());
        
        s1.setName("surya");
        System.out.println(s1);
        
        s1.setEmail("surya@gmail.com");
        System.out.println(s1);
    }
}


//toString method is bydefault called here. so externally havent called