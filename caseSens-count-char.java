//for case-sensitive need to use Character.toLowerCase() - for every primitive datatype java gives Object Type / equivalent class
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
       String name = "BAngalore";
       char ch = 'a';
       int count = 0;
       System.out.println("Name Lenght :" +name.length());
       for(int i = 0; i<name.length();i++){
           System.out.println(name.charAt(i));
           if(Character.toLowerCase(name.charAt(i)) == ch){
               count++;
           }
       }
       System.out.println("Count of A :" + count);
    }
}