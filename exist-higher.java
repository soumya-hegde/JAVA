//given an array and an integer. return true if the array contains atleast one ele grater then given n
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static boolean isExist(int[] arr, int n){
        for(int i = 0; i<arr.length;i++){
            if(arr[i] > n){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {5, 3, 15, 22, 4};
        int n = 10;
        boolean result = isExist(arr, n);
        System.out.println("is Exist?: " + result);
    }
}

/*
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static boolean isExist(int[] arr, int n){
        for(int i = 0; i<arr.length;i++){
            if(arr[i] > n){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        // int[] arr = {5, 3, 15, 22, 4};
        // int n = 10;
        // boolean result = isExist(arr, n);
        // System.out.println("is Exist?: " + result);
        System.out.println(isExist(new int[] {5, 3, 15, 22, 4}, 10));
        System.out.println(isExist(new int[] {5, 3, 15, 22, 4}, 30));
        System.out.println(isExist(new int[] {235, 332, 135, 220, 454}, 100));
    }
} */