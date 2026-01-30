// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static int calculate(int[] arr) {
        int sum = 0;
        for(int i = 0; i<arr.length;i++){
            sum += arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int[] a1 = {10, 30, 20};
        int sum1 = calculate(a1);
        System.out.println("sum:" +sum1);
    }
}

/*
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static int calculate(int[] arr) {
        int sum = 0;
        for(int i = 0; i<arr.length;i++){
            sum += arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int[] a1 = {10, 30, 20};
        int[] a2 = {40,50,60,70};
        int sum1 = calculate(a1);
        int sum2 = calculate(a2);
        int total = sum1 + sum2;
        System.out.println("sum:" + total);
    }
} */