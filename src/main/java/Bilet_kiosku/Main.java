package Bilet_kiosku;

public class Main {

    public static void main(String[] args) {

        // Kiosk oluştur
        Kiosk kiosk = new Kiosk();

        // Command History oluştur
        CommandHistory history = new CommandHistory();

        // 1. Bilet ekle
        AddTicketCommand command1 =
                new AddTicketCommand(kiosk, 2);

        history.run(command1);

        // 2. Toplam tutarı hesapla
        kiosk.pay();

        // 3. Durumu göster
        System.out.println("Durum: " + kiosk.status());

        // 4. Bilet bas
        kiosk.print();

        // 5. Son durumu göster
        System.out.println("Durum: " + kiosk.status());

        // 6. Geri alma
        history.undo();

        System.out.println("Bilet sayisi: "
                + kiosk.getTicketCount());
    }
}