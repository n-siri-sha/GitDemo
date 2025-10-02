package API;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.Reuasablemethods;
import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class Dynamicjson {
	@Test(dataProvider = "collectdata")
	public void name(String isbn, String aisle) {
		//AddBOok
		RestAssured.baseURI= "http://216.10.245.166";
		String response = given().log().all().header("Content-Type", "application/json").body(payload.addbook(isbn, aisle)).
		when().post("/Library/Addbook.php").
		then().log().all().assertThat().statusCode(200).extract().response().asString();
		JsonPath js = Reuasablemethods.rawtojson(response);
		String ID =js.get("ID");
		System.out.println("ID@@@"+ID);
		//deleteBOok
		
	}
	
	//array=collection of elements

	//multidimensional array= collection of arrays
	@DataProvider
	public Object[][] collectdata()
	{
		return new Object[][] {{"adad", "987"},{"ewegeg", "987"},{"edwvwv", "987"}};
	}
	

}
