package API;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
public class test {
	
	@Test
    public void addbug() {
        RestAssured.baseURI = "https://nagiripatisirisha215.atlassian.net/";
        
        String response = given().log().all()
            .header("Content-Type", "application/json")
            .header("Authorization", "Basic bmFnaXJpcGF0aXNpcmlzaGEyMTVAZ21haWwuY29tOkFUQVRUM3hGZkdGMGh6a3BFeFR4Y0NINXdnenNTRjNHNmtTSTNjanBJd1d0ZG1DbkVTN28wOGl5R2JRTF9DM2JGOGE5cWJMRElMeGJxbmNPQ1FGVTE0OTd0bExnR0xjWTEycmtmdDh0MHVIT19hS19FNERxVzdBMFhqbEFUSnRXdUFOZF81MzBWNlQxcV9vV001YnFfS0VJei12c09BdUozb01XTDF4TENKSHRDSVZqcnRNV3JzZz1FNjBGMDNGOA==")
            .body("{\r\n"
                + "    \"fields\": {\r\n"
                + "       \"project\": {\r\n"
                + "          \"key\": \"SCRUM\"\r\n"
                + "       },\r\n"
                + "       \"summary\": \"Links are not working\",\r\n"
                + "       \"issuetype\": {\r\n"
                + "          \"name\": \"Bug\"\r\n"
                + "       }\r\n"
                + "   }\r\n"
                + "}")
            .when().post("rest/api/3/issue")   // ✅ use POST
            .then().log().all()
            .assertThat().statusCode(201)
            .extract().response().asString();   // ✅ extract response body
        
        System.out.println("Response: " + response);
	}

}
