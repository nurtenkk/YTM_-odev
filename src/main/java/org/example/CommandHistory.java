package org.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
    private final Deque<Command> done = new ArrayDeque<>();

    public void run(Command command) {
        command.execute();
        done.push(command);
    }

    public void undo() {
        if (!done.isEmpty()) {
            done.pop().undo();
        }
    }
}
