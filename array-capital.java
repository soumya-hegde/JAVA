/*
Capitalize the Names
Create a method that takes an array of names and returns an array where 
only the first letter of each name is capitalized.
Examples
capMe(["mavis", "senaida", "letty"]) ➞ ["Mavis", "Senaida", "Letty"]
capMe(["samuel", "MABELLE", "letitia", "meridith"]) ➞ ["Samuel", "Mab
elle", "Letitia", "Meridith" */

import java.util.Arrays;
class Main {
    public static String[] capMe(String[] arr){
        System.out.println(Arrays.toString(arr));
        String result[] = new String[arr.length];
        for(int i = 0; i<arr.length; i++){
            String word = arr[i];
            result[i] =
                word.substring(0, 1).toUpperCase() +
                word.substring(1).toLowerCase();
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(capMe(new String[] {"mavis", "senaida", "letty"})));
        System.out.println(Arrays.toString(capMe(new String[] {"samuel", "MABELLE", "letitia", "meridith"})));
    }
}