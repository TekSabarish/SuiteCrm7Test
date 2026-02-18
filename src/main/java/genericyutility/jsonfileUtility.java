package genericyutility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.google.protobuf.TextFormat.ParseException;

public class jsonfileUtility {
	
	public String getDataFromJsonFile() throws Throwable , ParseException  {
		
		FileReader filer=new FileReader("./configAppData/data.json");
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(filer);
        JSONObject map=  (JSONObject)obj;
        String data= (String) map.get(map);
        return data;
      
		
	}

}
                     



