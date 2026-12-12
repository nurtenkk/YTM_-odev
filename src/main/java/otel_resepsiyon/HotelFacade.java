package otel_resepsiyon;

public class HotelFacade {
    private final PaymentServices paymentService;
    private final RoomService roomService;
    private final KeyService keyService;

    public HotelFacade(PaymentServices paymentService) {
        this.paymentService = paymentService;
        this.roomService = new RoomService();
        this.keyService = new KeyService();
    }

    public Key checkIn(String guestName, String cardNo, int amountTl, Lock lock) {
        System.out.println("--- Check-In: " + guestName + " ---");
        if (!paymentService.pay(cardNo, amountTl)) {
            System.out.println("Ödeme başarısız! Check-in iptal edildi.");
            return null;
        }

        int room = roomService.allocateRoom();
        System.out.println("Tahsis edilen oda: " + room);
        return keyService.createGuestKey(lock, room);
    }
}
