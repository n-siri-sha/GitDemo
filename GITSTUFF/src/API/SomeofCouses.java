package API;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;

public class SomeofCouses {
	@Test
	//Verify if Sum of all Course prices matches with Purchase Amount
	public void sumvalidation()
	{
		JsonPath JS = new JsonPath(payload.compjsonresp());
		int purchaseamt = JS.get("dashboard.purchaseAmount");
		int size = JS.get("courses.size()");
		int sum = 0;
		for(int i=0; i<size; i++)
		{
			
			int title = JS.get("courses["+i+"].copies");
			int price = JS.get("courses["+i+"].price");
			int tot = title*price;
			sum+=tot;
				
		}
		System.out.println("sum@@@@@@"+sum);
		Assert.assertEquals(sum, purchaseamt);
	
	}

}
