// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static int add(){
        return 0;
    }
    public static int add(int a, int b){
        return a+b;
    }
    public static int add(int a, int b, int c){
        return a+b+c;
    }
    public static String add(String a, String b){
        return a+b;
    }
    
    public static void main(String[] args) {
        int result = add();
        System.out.println(result);
        
        int result2 = add(10, 10);
        System.out.println(result2);
        
        int result3 = add(10, 10, 10);
        System.out.println(result3);
        
        String result4 = add("Abc", "def");
        System.out.println(result4);
    }
}