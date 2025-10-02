package API;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static  io.restassured.RestAssured.*;

import java.io.File;

import java.io.File;
public class AddBug {
	
	@Test
	public void addbug()
	{
		RestAssured.baseURI = "https://nagiripatisirisha215.atlassian.net/";
		
		String response = given().log().all().header("Content-Type", "application/json").
				header("Authorization", "Basic bmFnaXJpcGF0aXNpcmlzaGEyMTVAZ21haWwuY29tOkFUQVRUM3hGZkdGMGh6a3BFeFR4Y0NINXdnenNTRjNHNmtTSTNjanBJd1d0ZG1DbkVTN28wOGl5R2JRTF9DM2JGOGE5cWJMRElMeGJxbmNPQ1FGVTE0OTd0bExnR0xjWTEycmtmdDh0MHVIT19hS19FNERxVzdBMFhqbEFUSnRXdUFOZF81MzBWNlQxcV9vV001YnFfS0VJei12c09BdUozb01XTDF4TENKSHRDSVZqcnRNV3JzZz1FNjBGMDNGOA==")
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"SCRUM\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"test1 while login\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}").when().post("rest/api/3/issue").then().log().all().assertThat().statusCode(201).extract().response().asString();
		System.out.println(response);
		
		JsonPath JS = new JsonPath(response);
		String ID = JS.get("id");
		String key = JS.get("key");
		System.out.println("ID@@@@"+ID);
		
		String addatt=  given().log().all().pathParam("key", key)
				.header("Authorization", "Basic bmFnaXJpcGF0aXNpcmlzaGEyMTVAZ21haWwuY29tOkFUQVRUM3hGZkdGMGh6a3BFeFR4Y0NINXdnenNTRjNHNmtTSTNjanBJd1d0ZG1DbkVTN28wOGl5R2JRTF9DM2JGOGE5cWJMRElMeGJxbmNPQ1FGVTE0OTd0bExnR0xjWTEycmtmdDh0MHVIT19hS19FNERxVzdBMFhqbEFUSnRXdUFOZF81MzBWNlQxcV9vV001YnFfS0VJei12c09BdUozb01XTDF4TENKSHRDSVZqcnRNV3JzZz1FNjBGMDNGOA==")
				.header("X-Atlassian-Token", "no-check")
				.multiPart("file", new File("C:\\Users\\Mohan\\Pictures\\Screenshots\\Screenshot 2024-11-25 192717.png"))
				.when().post("rest/api/3/issue/{key}/attachments").then().log().all().extract().response().asString();
		
		System.out.println(addatt);
	}

}
