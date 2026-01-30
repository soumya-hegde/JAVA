/*
Match the Last Item
Create a function that takes an array of items and checks if the last item 
matches the rest of the array concatenated together.
Examples
matchLastItem(["i", "love", "tesh", "ilovetesh"]) ➞ true
// The last item is the rest joined.
matchLastItem(["i", "am", "into", "her", "world", "iamintoherworld"]) ➞ t
rue
// The last item is the rest joined.
matchLastItem(["1", "1", "1", "11"]) ➞ false
// The last item should be "111"*/
import java.util.Arrays;
class Main {
    public static boolean matchLastItem(String[] arr){
        System.out.println(Arrays.toString(arr));
        System.out.println(arr[arr.length-1]);
        String result = "";
        for(int i = 0; i<arr.length-1;i++){
            result += arr[i];
        }
        return result.equals(arr[arr.length-1]);
    }
    public static void main(String[] args) {
        System.out.println(matchLastItem(new String[] {"i", "love", "tesh", "ilovetesh"}));
        System.out.println(matchLastItem(new String[] {"i", "m", "into", "her", "world", "iamintoherworld"}));
    }
}