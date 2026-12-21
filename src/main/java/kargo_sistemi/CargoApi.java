package kargo_sistemi;

public class CargoApi implements ShippingService{
    private int callCount=0;


    @Override
    public int quote(String city) {
       callCount++;
       System.out.println("kargo apiye istek gönderildi "+ city);
        return callCount;
    }
    public int getCallCount(){
        return callCount;

    }
}
