package Polymorphism;

class Customer{
    protected String name;
    protected String email;
    public void delivery(){
        System.out.println("Normal Delivery");
    }
}

class PrimeCustomer extends Customer{
    private boolean isActive = true;
    int startDate;
    int endDate;
    public boolean getIsActive(){
        return isActive;
    }
    @Override
    public void delivery(){
        if(isActive == true){
            System.out.println("Speed Delivery");
        }else{
            super.delivery();
        }
        
    }
}

class Regular extends Customer{

}
public class CustomerDelivery {
    public static void main(String[] args){
        PrimeCustomer p = new PrimeCustomer();
        p.delivery();
        Regular r = new Regular();
        r.delivery();
    }
}
