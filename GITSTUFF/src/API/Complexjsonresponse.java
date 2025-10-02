package API;

import files.payload;
import io.restassured.path.json.JsonPath;

public class Complexjsonresponse {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		JsonPath JS = new JsonPath(payload.compjsonresp());
		
		//Print No of courses returned by API
		
		int size = JS.get("courses.size()");
		System.out.println(size);
		
		//Print Purchase Amount
		
		int purchaseamt = JS.get("dashboard.purchaseAmount");
		System.out.println(purchaseamt);
		
		//Print Title of the first course
		
		String tit1 = JS.get("courses[0].title");
		
		System.out.println(tit1);
		
		//Print All course titles and their respective Prices
		for(int i=0; i<size; i++)
		{
			String title = JS.get("courses["+i+"].title");
			int price = JS.get("courses["+i+"].price");
//			int copies = JS.get("courses["+i+"].copies");
			System.out.println(title+":"+price);
			
			//Print no of copies sold by RPA Course
//			if (title.equalsIgnoreCase("RPA"))
//			{
//			System.out.println("RPA copies:"+copies);
//			}
		}
		
		//Print no of copies sold by RPA Course
		
		for(int i=0; i<size; i++)
		{
			String title = JS.get("courses["+i+"].title");

			if (title.equalsIgnoreCase("RPA"))
			{
			int copies = JS.get("courses["+i+"].copies");
			System.out.println("RPA copies:"+copies);
			break;  //if condition satisfy loop will stop
			}
		}
		
//		Verify if Sum of all Course prices matches with Purchase Amount

		

	}

}
