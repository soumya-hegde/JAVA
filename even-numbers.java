// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
       int[] arr = {10,11,12,12,14};
       int eCount = 0;
       for(int i = 0; i<arr.length; i++){
           if(arr[i] % 2 == 0){
              eCount++;
           }
       }
       System.out.println("Even Count:" + eCount);
       
       int[] result = new int[eCount];
       System.out.println(Arrays.toString(result));
       int idx = 0;
       
       for(int i = 0;i<arr.length;i++){
           if(arr[i]%2 == 0){
               result[idx] = arr[i];
               idx++;
           }
       }
       System.out.println("result:" + Arrays.toString(result));
    }
}