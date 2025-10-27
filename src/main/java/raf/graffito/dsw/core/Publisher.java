package raf.graffito.dsw.core;

public interface Publisher {
    void subscribe(Subscriber s);
    void unsubscribe(Subscriber s);
    void notify(Message message);
}
