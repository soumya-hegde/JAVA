/*Cumulative Array Sum
Create a method that takes an array of integers and returns an array where 
each integer is the sum of itself + all previous numbers in the array.
Examples
cumulativeSum([1, 2, 3] -> [1, 3, 6]
cumulativeSum([1, -2, 3] -> [1, -1, 2] */

import java.util.Arrays;
class Main {
    public static int[] cumulative(int[] arr){
        System.out.println(Arrays.toString(arr));
        int sum = 0;
        int[] result = new int[arr.length];
        for(int i = 0; i<arr.length;i++){
            sum += arr[i];
            result[i] = sum;
        }
        return (result);
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(cumulative(new int[] {1,2,3})));
        System.out.println(Arrays.toString(cumulative(new int[] {1,-2,3})));
    }
}