interface Payment{
    void pay();
}
class UPIpayment implements Payment{
    @Override
    public void pay(){
        System.out.println("Paid using UPI");
    }
}
class Cardpayment implements Payment{
    @Override
    public void pay() {
        System.out.println("{aid using card");
    }
}

public class interfaced10 {
    public static void main(String[] args){
        Payment a=new UPIpayment();
        Payment b=new Cardpayment();
        a.pay();
        b.pay();
    }
}
