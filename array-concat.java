// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
       int[] arr = {10,20,30};
       int[] arr2 = {40,50,60};
       int newarrlen = arr.length + arr2.length;
       int[] newarr = new int[newarrlen];
       int[] revarr = new int[newarrlen];
       int[] altarr = new int[newarrlen];
       int idx = 0;
       
       System.out.println(Arrays.toString(newarr));
       for(int i = 0; i<arr.length;i++){
           newarr[i] = arr[i];
           newarr[arr2.length+i]=arr2[i];
       }
       System.out.println(Arrays.toString(newarr));
       
       System.out.println("===Reverse===");
       for(int i = newarr.length-1; i>=0; i--){
           revarr[idx] = newarr[i];
           idx++;
       }
       System.out.println(Arrays.toString(revarr));
       
       System.out.println("===Alternate==="); //10,40,20,50,30,60
       int j = 0;
       for(int i = 0; i<arr.length;i++){
           altarr[j] = arr[i];
           altarr[j+1]=arr2[i];
           j+=2;
       }
       System.out.println(Arrays.toString(altarr));
    }
}

/*
import java.util.Arrays;
class Main {
    public static void main(String[] args) { 
        int[] arr1 = {10, 20, 30};
        int[] arr2 = {40, 50, 60};
        int[] arr3 = new int[arr1.length + arr2.length];
        int idx = 0;
        //concat arr1 + arr2 = {10,20,30,40,50,60}
        // for(int i= 0 ; i< arr1.length; i++){
        //     arr3[idx]= arr1[i];
        //     idx++;
        // }
        // System.out.println(Arrays.toString(arr3));
        // //looping second array
        // for(int i=0; i< arr2.length;i++){
        //     arr3[idx] = arr2[i];
        //     idx++;            
        //  }
        //  System.out.println(Arrays.toString(arr3));
        for(int i =0; i< arr1.length ;i++){
            arr3[idx++] = arr1[i];
            arr3[idx++] = arr2[i];
        }
        System.out.println(Arrays.toString(arr3));
    }
} */