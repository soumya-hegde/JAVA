// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
       String name = "dct";
       String revName = "";
       for(int i = name.length()-1 ;i>=0; i--){
           revName += name.charAt(i);
       }
       System.out.println("Reverse of name:" +revName);
    }
}