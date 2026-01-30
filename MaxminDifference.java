/*Difference of Max and Min Numbers in Array
Create a function that takes an array and returns the difference between 
the biggest and smallest numbers.
Examples
differenceMaxMin([10, 4, 1, 4, 10, 50, 32, 21 ➞ 82
// Smallest number is 50, biggest is 32.
differenceMaxMin([44, 32, 86, 19 ➞ 67
// Smallest number is 19, biggest is 86. */

import java.util.Arrays;
class MaxminDifference {
    public static int differenceMaxMin(int[] arr){
        System.out.println(Arrays.toString(arr));
        int sum = 0;
        Arrays.sort(arr);
        sum = arr[arr.length-1] - arr[0];
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(differenceMaxMin(new int[] {10, 4, 1, 4, -10, -50, 32, 21}));
        System.out.println(differenceMaxMin(new int[] {44, 32, 86, 19}));
    }
}