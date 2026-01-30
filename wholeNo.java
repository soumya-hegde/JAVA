/*Is the Average of All Elements a Whole Number?
Create a function that takes an array as an argument and returns true or 
false depending on whether the average of all elements in the array is a 
whole number or not.
Example
isAvgWhole([1, 3 ➞ true
isAvgWhole([1, 2, 3, 4 ➞ false
isAvgWhole([1, 5, 6 ➞ true*/
import java.util.Arrays;
class Main {
    public static boolean isAvgWhole(int[] arr){
        System.out.println(Arrays.toString(arr));
        int sum = 0;
        for(int i = 0; i<arr.length;i++){
            sum += arr[i];
        }
        if(sum % arr.length == 0){
            return true;
        }
    return false;
    }
    public static void main(String[] args) {
        System.out.println(isAvgWhole(new int[] {1,3}));
        System.out.println(isAvgWhole(new int[] {1,2,3,4}));
    }
}