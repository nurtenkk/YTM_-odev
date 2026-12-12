package otel_resepsiyon;

public class PosAdapter implements PaymentServices{
    private final LegecyPos legecyPos;

    public PosAdapter(LegecyPos legecyPos) {
        this.legecyPos = legecyPos;
    }

    @Override
    public boolean pay(String cardNo, int amount) {
        long kurus= Math.round(amount*100);
        int code = legecyPos.makeSale(kurus,cardNo);

        return code ==0;
    }
}
