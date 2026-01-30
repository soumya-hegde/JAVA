// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void printNames(String[] arr) {
     for(String name: arr){
         System.out.println(name);
     }
    }
    public static void main(String[] args) {
        String[] names = {"dhoni", "virat", "rohit"};
        printNames(names);
        
        Arrays.sort(names);
        System.out.println("sorted array name(asc)");
        printNames(names);
        
        System.out.println("sorted array name(desc)");
        int start = 0;
        int end = names.length-1;
        while(start<end){
            String temp = names[start];
            names[start] = names[end];
            names[end] = temp;
            start++;
            end--;
        }
        printNames(names);
    }
}