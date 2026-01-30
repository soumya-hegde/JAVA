// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static void main(String[] args) {
       int[] arr = {10,20,30};
       int[] arr2 = {10,30,50};
       int sum = 0;
       int sum2 = 0;
       int total = 0;
      for(int i = 0; i<arr.length;i++){
          sum += arr[i];
      }
      for(int i = 0; i<arr2.length;i++){
          sum2 += arr2[i];
      }
       total = sum + sum2;
       
       //enhanced for loop - for each
    //    for(int n : arr){
    //        sum += n;
    //    }
    //    System.out.println("sum :" + sum);
       System.out.println("sum :" + total);
    }
}