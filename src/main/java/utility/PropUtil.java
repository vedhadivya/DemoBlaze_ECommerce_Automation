package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropUtil {

	public String toReadPropData(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./src/main/resources/project.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String data = prop.getProperty(key);
		return data;
	}
	
}
