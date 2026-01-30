// Online Java Compiler
// Use this editor to write, compile and run your Java code online
/*A group of friends have decided to start a secret society. The name will be 
the first letter of each of their names, sorted in alphabetical order.
Create a function that takes in an array of names and returns the name of 
the secret society.
Examples
societyName(["Adam", "Sarah", "Malcolm"]) ➞ "AMS"
societyName(["Harry", "Newt", "Luna", "Cho"]) ➞ "CHLN*/

import java.util.Arrays;
class Main {
    public static String secretSociety(String[] arr){
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        String result = "";
        for(int i = 0; i<arr.length;i++){
            result += arr[i].charAt(0);
        }
    return result;
    }
    public static void main(String[] args) {
        System.out.println(secretSociety(new String[] {"Adam","Sarah","Malcom"}));
        System.out.println(secretSociety(new String[] {"Cdam","Zarah","Palcom"}));
    }
}