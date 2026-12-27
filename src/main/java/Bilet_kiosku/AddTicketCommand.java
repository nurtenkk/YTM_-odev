package Bilet_kiosku;

public class AddTicketCommand implements Command{
    private Kiosk kiosk;
    private int count;

    public AddTicketCommand(Kiosk kiosk, int count) {
        this.kiosk = kiosk;
        this.count = count;
    }

    @Override
    public void execute() {
        kiosk.addTicket(count);
    }

    @Override
    public void undo() {
    kiosk.removeTicket(count);
    }
}
