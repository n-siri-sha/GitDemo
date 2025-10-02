package API;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.payload;

public class Day1 {
	@Test

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		//validate is POST API is working as expected
		//given - all input details
		//when - Submit the API
		//then - validate the response
		//AddPlace, UpdatePlace, Get place and validate
		RestAssured.baseURI = "https://rahulshettyacademy.com";
//		.param("Key", "qaclick123")
//		given().log().all(),then().log().all()--to log response
		String response= given().log().all().header("Content-Type", "application/json")
		.body(payload.Addplace()).when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println("Response;"+response);
		
		//extract placeid from response
		
		JsonPath js = new JsonPath(response); //for parsing json
		String placeid = js.getString("place_id"); //location.lat, place_id
		System.out.println("placeid:"+placeid);
		
		//update place
		String place = "Bangalore 560016";
		given().log().all().header("Content-Type", "application/json").body("{\r\n"
				+ "\"place_id\":\""+placeid+"\",\r\n"
				+ "\"address\":\""+place+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}").when().put("maps/api/place/update/json").then().log().all().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));
		//get place
		String getplace = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeid).when().get("maps/api/place/get/json").then().log().all().assertThat().statusCode(200).extract().response().asString();
		JsonPath JS1 = new JsonPath(getplace);
		
		System.out.println("getplace"+getplace);
		
		String actualadd = JS1.getString("address");
		System.out.println(actualadd);
		Assert.assertEquals(actualadd, place);
		
		

	}

}
