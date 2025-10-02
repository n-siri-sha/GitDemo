package files;

import io.restassured.path.json.JsonPath;

public class Reuasablemethods {
	
	public static JsonPath rawtojson(String response)
	{
		JsonPath JS = new JsonPath(response);
		return JS;
		
	}

}
