package akilli_otopark_sistemi;

public class ParkingFacade {

    private final PaymentService paymentService;
    private final ParkingSpaceService parkingSpaceService;
    private final TicketService ticketService;

    public ParkingFacade(PaymentService paymentService) {

        this.paymentService = paymentService;
        this.parkingSpaceService = new ParkingSpaceService();
        this.ticketService = new TicketService();
    }

    public void girisYap(double tl, String cardNo, Acces acces) {


        boolean sonuc = paymentService.pay(tl, cardNo);


        if (!sonuc) {
            System.out.println("Ödeme başarısız!");
            return;
        }

        // 3. Park alanı tahsis et
        parkingSpaceService.assignSpace();

        // 4. Giriş bileti oluştur
        ticketService.createTicket();


        acces.girisYap();

        System.out.println("Otopark girişi tamamlandı!");
    }
}