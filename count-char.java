// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
       String name = "Bangalore";
       char ch = 'a';
       int count = 0;
       System.out.println("Name Lenght :" +name.length());
       for(int i = 0; i<name.length();i++){
           System.out.println(name.charAt(i));
           if(name.charAt(i) == ch){
               //count++;
               System.out.println("Count of A :" + count);
           }
       }
       System.out.println("Count of A :" + count);
    }
}