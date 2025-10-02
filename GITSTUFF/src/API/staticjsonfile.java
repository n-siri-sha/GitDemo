package API;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import files.payload;
import io.restassured.RestAssured;

public class staticjsonfile {
	@Test
	public void addplace() throws IOException
	{
	
	RestAssured.baseURI = "https://rahulshettyacademy.com";
	String response= given().log().all().header("Content-Type", "application/json")
	.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Mohan\\Downloads\\addplace.txt")))).when().post("maps/api/place/add/json")
	.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
	
	System.out.println("Response;"+response);
	}
	

}
