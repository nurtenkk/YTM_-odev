package e_ticaret_kargo;

public class CargoApi implements ShippingService{
    private int callCount=0;

    @Override
    public int quote(String city) {
        callCount++;
        if (city.equals("Ankara")) {
            return 55;
        }

        if (city.equals("İzmir")) {
            return 70;
        }

        return 85;

    } public int getCallCount() {
        return callCount;
    }
}
