package akilli_otopark_sistemi;

import otel_resepsiyon.LegecyPos;

public class Adapter implements PaymentService{

    private final LegacyPayment legacyPayment;

    public Adapter(LegacyPayment legacyPayment) {
        this.legacyPayment = legacyPayment;
    }

    @Override
    public boolean pay(double tl, String cardNo) {
        long kurus=Math.round(tl*100);
        int sonuc = legacyPayment.legacyPay(kurus, cardNo);

        return sonuc == 0;
    }
}
