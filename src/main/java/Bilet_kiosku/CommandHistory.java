package Bilet_kiosku;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {

    private Deque<Command> history = new ArrayDeque<>();

    public void run(Command command) {

        command.execute();
        history.push(command);
    }

    public void undo() {

        if (!history.isEmpty()) {

            Command command = history.pop();

            command.undo();

        } else {
            System.out.println("Geri alinacak islem yok!");
        }
    }
}