package strategy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CommandLogTxtLoadStrategy implements CommandLogLoadStrategy {

    @Override
    public String loadLog(String path) {
        try {
            return Files.readString(Paths.get(path));
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }
}
