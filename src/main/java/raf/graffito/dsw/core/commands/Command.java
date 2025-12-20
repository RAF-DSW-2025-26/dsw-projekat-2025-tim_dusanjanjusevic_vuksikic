package raf.graffito.dsw.core.commands;

public interface Command {
    void execute();
    void undo();
}
