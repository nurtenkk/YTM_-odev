package org.example;

public record AddTicketCommand(Kiosk kiosk, int count) implements Command {
    @Override
    public void execute() {
        kiosk.addTickets(count);
    }

    @Override
    public void undo() {
        kiosk.addTickets(-count);
    }
}
