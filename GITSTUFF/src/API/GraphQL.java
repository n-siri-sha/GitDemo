package API;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

//import org.testng.annotations.Test;
@Test
public class GraphQL {
	
	public void querym()
	{
		String response=given().log().all().header("Content-Type", "Application/json")
		.body("{\"query\":\"query($characterId:Int!, $locationId:Int!){\\n  character(characterId:$characterId)\\n  {\\n    name\\n    image\\n    gender\\n  }\\n  location(locationId:$locationId)\\n  {\\n    name\\n    type\\n    residents{\\n      name\\n    }    \\n  }  \\n}\",\"variables\":{\"characterId\":17917,\"locationId\":24860}}").
		when().post("https://rahulshettyacademy.com/gq/graphql").then().log().all().extract().response().asString();
		
		System.out.println("query"+response);
		
		
		String responsem=given().log().all().header("Content-Type", "Application/json")
		.body("public void querym()\r\n"
				+ "	{\r\n"
				+ "		String response=given().log().all().header(\"Content-Type\", \"Application/json\")\r\n"
				+ "		.body(\"{\\\"query\\\":\\\"query($characterId:Int!, $locationId:Int!){\\\\n  character(characterId:$characterId)\\\\n  {\\\\n    name\\\\n    image\\\\n    gender\\\\n  }\\\\n  location(locationId:$locationId)\\\\n  {\\\\n    name\\\\n    type\\\\n    residents{\\\\n      name\\\\n    }    \\\\n  }  \\\\n}\\\",\\\"variables\\\":{\\\"characterId\\\":17917,\\\"locationId\\\":24860}}\").\r\n"
				+ "		when().post(\"https://rahulshettyacademy.com/gq/graphql\").then().log().all().extract().response().asString();\r\n"
				+ "		\r\n"
				+ "		System.out.println(response);\r\n"
				+ "		\r\n"
				+ "	}").
		when().post("https://rahulshettyacademy.com/gq/graphql").then().log().all().extract().response().asString();
		
		System.out.println("mutation"+responsem);
		
	}
	

}
