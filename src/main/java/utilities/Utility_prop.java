package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utility_prop {
	
	public static Properties prop;
	
	public static Properties readProperty() throws IOException{
		String path = System.getProperty("user.dir")+"\\src\\main\\java\\configuration\\confic.propeties";
		FileInputStream fis = new FileInputStream(path);
		prop = new Properties();
		prop.load(fis);
		return prop;
	}

}
