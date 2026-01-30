/* Find the Smallest and Biggest Numbers
Create a function that takes an array of numbers and return both the 
minimum and maximum numbers, in that order.
Examples
minMax([1, 2, 3, 4, 5] ➞ [1, 5]
minMax([2334454, 5] ➞ [5, 2334454]
minMax([1]) ➞ [1, 1] */

import java.util.Arrays;
class Main {
    public static int[] minMax(int[] arr){
        System.out.println(Arrays.toString(arr));
        int min = arr[0];
        int max = arr[0];
        // int[] result = new int[2];
        for(int i = 1; i<arr.length;i++){
            if(min>arr[i]){
                min=arr[i];
            }
            if(max<arr[i]){
                max=arr[i];
            }
        }
        // result[0]=min;
        // result[1]=max;
        // return result;
        return new int[]{min, max};
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(minMax(new int[] {1,2,3,4,5})));
        System.out.println(Arrays.toString(minMax(new int[] {2334454,5})));
        System.out.println(Arrays.toString(minMax(new int[] {1})));
    }
}