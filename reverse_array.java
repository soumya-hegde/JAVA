// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44};
        int[] arrRev = new int[arr.length];
        int idx = 0;
        for(int i = arr.length-1; i>=0; i--){
            arrRev[idx] = arr[i];
            idx++;
        }
        System.out.println("Reverse the array:" +Arrays.toString(arrRev));
       }
    }

/*  reverse the array in place

import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44};
        int len = arr.length-1;
        for(int i = 0; i<arr.length/2; i++){
            int temp = arr[i];
            arr[i] = arr[len];
            arr[len] = temp;
            len--;
        }
        System.out.println("Reverse the array:" +Arrays.toString(arr));
      }
      
    } */

/* import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44,55};
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("Reverse the array:" +Arrays.toString(arr));
      }
      
    }
 */