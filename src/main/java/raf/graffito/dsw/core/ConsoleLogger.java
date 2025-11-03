package raf.graffito.dsw.core;

public class ConsoleLogger extends Logger{

    public ConsoleLogger() {
    }

    @Override
    public void onMessage(Message message) {
        System.out.println(message.toString());
    }
}
