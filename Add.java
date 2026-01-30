public class Add {
    public static void main(String[] args){
        int total = 0;
        for(String ele : args){
            total = total + Integer.parseInt(ele);
        }
        System.out.println("total:" + total);
    }
}
