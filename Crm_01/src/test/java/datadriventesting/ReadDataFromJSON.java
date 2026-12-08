package datadriventesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJSON {

	public static void main(String[] args) throws Throwable, IOException, ParseException {
		//parse json physical file into java object using jsonparser class
		JSONParser parser=new JSONParser();
		FileReader fis=new FileReader("C:\\Users\\sdhan\\OneDrive\\Documents\\SeleniumHTMLFiles\\commonDATA.json");
		Object obj=parser.parse(fis);
		
		//convert object java into JSONObject using dowcasting
		JSONObject map=(JSONObject)obj;
		
		//reading the key using JsonObject 
		System.out.println(map.get("browser"));
		System.out.println(map.get("url"));

	}

}
