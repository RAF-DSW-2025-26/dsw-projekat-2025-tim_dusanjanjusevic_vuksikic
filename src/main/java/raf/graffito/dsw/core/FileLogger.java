package raf.graffito.dsw.core;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.FileWriter;
import java.io.IOException;
import java.text.AttributedCharacterIterator;

public class FileLogger extends Logger{
    public FileLogger() {
    }

    @Override
    public void onMessage(Message message) {
        String path = "src/main/resources/log.txt";
        try {
            FileWriter fileWriter = new FileWriter(path, true);
            BufferedWriter writer = new BufferedWriter(fileWriter);
            writer.write(message.toString());
            writer.newLine();
            writer.flush();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
