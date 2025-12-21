package raf.graffito.dsw.core.commands;

import javax.sql.CommonDataSource;
import java.util.Stack;
import java.util.Deque;

public class CommandManager {

    private final Stack<Command> history = new Stack<>();
    private final Stack<Command> redoStack = new Stack<>();

    // Standardno: komanda se izvrši SAD, pa ide na undo
    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
        redoStack.clear();
    }

    public void undo() {
        if (history.isEmpty()) return;

        Command cmd = history.pop();
        cmd.undo();
        redoStack.push(cmd);
    }

    public void redo() {
        if (redoStack.isEmpty()) return;

        Command cmd = redoStack.pop();
        cmd.execute();
        history.push(cmd);
    }

    public void addExecutedCommand(Command cmd){
        if(cmd == null) return;

        history.push(cmd);
        redoStack.clear();
    }

}
