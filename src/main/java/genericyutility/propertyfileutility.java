package genericyutility;

import java.io.FileInputStream;
import java.util.Properties;

public class propertyfileutility {
	
	public String getDataFromPropertiesFile(String key) throws Throwable
	{
		
		
		FileInputStream fis=new FileInputStream("C:\\Users\\Sabarish S\\OneDrive\\Desktop\\suitecrmproperty\\suite.property");
		
		Properties pobj=new Properties();
		pobj.load(fis);
		String data = pobj.getProperty(key);
		
		
		
		return data;
	}

}
