// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        String[] movies = new String[3];
        int[] numbers = new int[5];
        numbers[0] = 10;
        numbers[1] = 11;
        numbers[2] = 12;
        numbers[3] = 13;
        numbers[4] = 14;
        System.out.println("numbers "+ Arrays.toString(numbers));
        for(int n : numbers){
            System.out.println("Numbers :" +n);
        }
        
        
        System.out.println("movies "+Arrays.toString(movies));
        movies[0] = "ABC1";
        movies[1] = "ABC2";
        movies[2] = "ABC3";
        System.out.println(Arrays.toString(movies));
        for(int i = 0; i<movies.length;i++){
            System.out.println(movies[i]);
        }
        
        //enhanced for loop
        for(String movieName : movies){
            System.out.println("Name :" + movieName);
        }
        
    }
}