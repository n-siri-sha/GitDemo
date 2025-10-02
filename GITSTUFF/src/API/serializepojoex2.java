package API;

import org.testng.annotations.Test;

import POJO.AddPlaceexample2;
import POJO.Location;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

public class serializepojoex2 {
	
	@Test
	public void map()
	{
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		AddPlaceexample2 p =  new AddPlaceexample2();
		p.setAccuracy(50);
		p.setAddress("29, side layout, cohen 09");
		p.setLanguage("French-IN");
		p.setPhone_number("(+91) 983 893 3937");
		p.setName("Frontline house");
		p.setWebsite("http://google.com");
		
		List<String> mylist = new ArrayList<String>();
		mylist.add("shoe park");
		mylist.add("shop");
		p.setTypes(mylist);
		
		Location l =new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		p.setLocation(l);
		
		
		Response res = given().queryParam("key", "qaclick123").body(p).when().post("/maps/api/place/add/json").then().assertThat().statusCode(200).extract().response();
		
		String response = res.asString();
		System.out.println(response);
	}
	

}
