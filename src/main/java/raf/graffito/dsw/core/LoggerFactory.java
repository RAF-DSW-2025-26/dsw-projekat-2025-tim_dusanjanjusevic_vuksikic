package raf.graffito.dsw.core;

public class LoggerFactory {
    public LoggerFactory() {
    }

    public Logger createLogger(String type){
            if(type.toUpperCase().equals("FILE")) return new FileLogger();
        if(type.toUpperCase().equals("CONSOLE")) return new ConsoleLogger();
        throw new IllegalArgumentException("Ne postoji zadati logger");
    }
}
