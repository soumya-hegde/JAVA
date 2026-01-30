package Inheritance;

class One{
    int one = 10;
}
class Two extends One{
    int two = 5;
}
class Three extends Two{
    int three = 7;
}

public class Add {
    public static void main(String[] args){
        Three t3 = new Three();
        int sum = t3.one + t3.two + t3.three;
        System.out.println(sum);
    }
}


// package Inheritance;

// class One{
//     int one = 10;
// }
// class Two extends One{
//     int two = 5;
// }
// class Three extends Two{
//     int three = 7;
//     int sum = one+two+three;
//      public void add(){
//         System.out.println(sum);
// }
// // @Override
// // public String toString() {
// //     return "Sum = " + (one + two + three);
// // }   
// }
// public class Add {
//     public static void main(String[] args){
//         Three t3 = new Three();
//         t3.add();
//       //  System.out.println(t3);
//     }
// }
