package org.example;

public class Main {
    public static void main(String[] args) {
        Kiosk kiosk = new Kiosk();
        CommandHistory history = new CommandHistory();

        history.run(new AddTicketCommand(kiosk, 2));
        history.run(new AddTicketCommand(kiosk, 1));
        System.out.println("Bilet eklendi -> " + kiosk.status());

        history.undo();
        System.out.println("Geri Al -> " + kiosk.status());

        // Öğrenci tarifesi (ör. 60 TL)
        kiosk.setPricing(tickets -> tickets * 60);
        System.out.println("Tarife değişti -> " + kiosk.status());

        // Ödeme yapılmadan basım denenirse reddedilir
        try {
            kiosk.print();
        } catch (IllegalStateException e) {
            System.out.println("Hata (beklenen): " + e.getMessage());
        }

        kiosk.pay();
        System.out.println("Ödeme -> " + kiosk.status());

        kiosk.print();
        System.out.println("Basım -> " + kiosk.status());
    }
}
