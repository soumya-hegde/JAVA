package course;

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