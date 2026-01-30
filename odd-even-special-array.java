/*An array is special if every even index contains an even number and every 
odd index contains an odd number. Create a function that returns true if an 
array is special, and false otherwise.
Examples
isSpecialArray([2, 7, 4, 9, 6, 1, 6, 3] ➞ true
// Even indices: [2, 4, 6, 6]; Odd indices: [7, 9, 1, 3]
isSpecialArray([2, 7, 9, 1, 6, 1, 6, 3] ➞ false
// Index 2 has an odd number 9*/
import java.util.Arrays;
class Main {
    public static boolean isSpecialArray(int[] arr){
        System.out.println(Arrays.toString(arr));
        for(int i = 0; i<arr.length;i++){
            if (i % 2 != arr[i] % 2) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isSpecialArray(new int[] {2, 7, 4, 9, 6, 1, 6, 3}));
        System.out.println(isSpecialArray(new int[] {2, 7, 9, 1, 6, 1, 6, 3}));
    }
}