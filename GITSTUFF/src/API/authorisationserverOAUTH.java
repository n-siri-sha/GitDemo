package API;

import org.testng.Assert;
import org.testng.annotations.Test;

import POJO.GetCoursePOJO;
import POJO.apichildpojo3;
import POJO.coursessubminipogo2;
import POJO.webautomationchildpojo3;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class authorisationserverOAUTH {
	
	@Test
	public void oauth()
	{
		String[] couretit = {"Selenium Webdriver Java","Cypress","Protractor"};
		String response = given()
		.formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParams("grant_type", "client_credentials")
		.formParams("scope", "trust")
		.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();	
		
		System.out.println(response);
		JsonPath JS = new JsonPath(response);
		String token = JS.get("access_token");
		
		GetCoursePOJO gc = given()
		.queryParam("access_token", token).when().log().all().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCoursePOJO.class);
		
		System.out.println(gc.getInstructor());
		
		System.out.println(gc.getLinkedIn());
		System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
		List<apichildpojo3> getcourse= gc.getCourses().getApi();
		
		for(int i=0; i<getcourse.size();i++)
		{
			if(getcourse.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
			{
				System.out.println(getcourse.get(i).getPrice());
			}
		}
		
		ArrayList<String> a = new ArrayList<String>();
		List<webautomationchildpojo3> wb = gc.getCourses().getWebAutomation();
		for(int i=0;i<wb.size();i++)
		{
			System.out.println(wb.get(i).getCourseTitle());
			a.add(wb.get(i).getCourseTitle());
		}
		
		List<String> exp = Arrays.asList(couretit);
		Assert.assertTrue(a.equals(exp));
		
	}

}
