package strategy;

import java.io.IOException;
import java.io.PrintWriter;

public class CommandLogTxtFileStrategy implements CommandLogStr {

	@Override
	public void saveLog(String logText, String path) {
		// TODO Auto-generated method stub
        try (PrintWriter writer = new PrintWriter(path)) {
            writer.print(logText);
        } catch (IOException e) {
            e.printStackTrace();
        }

	}

}
