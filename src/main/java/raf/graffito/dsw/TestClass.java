package raf.graffito.dsw;

import raf.graffito.dsw.core.MessageGenerator;

public class TestClass {
    public static void main(String[] args) {
        MessageGenerator mg = new MessageGenerator();
        mg.subscribe(message -> System.out.println("Primljeno: " + message));
        mg.error("Workspace ne može biti obrisan.");
    }
}
