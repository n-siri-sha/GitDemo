package Ecommerce;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import POJO.ECOMLoginResponse;
import POJO.ECOMOrder;
import POJO.EcomLogin;
import POJO.EcomOrderList;

public class Login {
	@Test
	public void checklogin()
	{
		//Login
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
		
		EcomLogin p= new EcomLogin();
		p.setUserEmail("sirisha.n1994@gmail.com");
		p.setUserPassword("Login@4321");
		
		//relaxedHTTPSValidation()-SSL Certification
		RequestSpecification req1 = given().relaxedHTTPSValidation().spec(req).body(p);
		ECOMLoginResponse respo = req1.when().post("/api/ecom/auth/login").then().log().all().extract().response().as(ECOMLoginResponse.class);
		System.out.println(respo);
		
		String token = respo.getToken();
		String usid = respo.getUserId();
		
		//add product
		RequestSpecification ap = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token).build();
		
		String createres= given().log().all().spec(ap).param("productName", "qwerty")
		.param("productAddedBy", usid)
		.param("productCategory", "fashion")
		.param("productSubCategory", "shirts")
		.param("productDescription", "Addias Originals")
		.param("productPrice", "11500")
		.param("productFor", "women")
		.multiPart("productImage", new File("C:\\Users\\Mohan\\Pictures\\Screenshots\\Screenshot 2024-11-25 185638.png")).when().post("/api/ecom/product/add-product").then().extract().response().asString();
		System.out.println(createres);
		
		JsonPath JS = new JsonPath(createres);
		String pid = JS.get("productId");
		System.out.println(pid);
		
		//create order
		
		RequestSpecification cr = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token).setContentType(ContentType.JSON).build();
		
		EcomOrderList od = new EcomOrderList();
		od.setCountry("India");
		od.setProductOrderedId(pid);
		
		List<EcomOrderList> orderdetaillist = new ArrayList<EcomOrderList>();
		orderdetaillist.add(od);
		
		ECOMOrder order = new ECOMOrder();
		order.setOrders(orderdetaillist);
		
		
		String orderresp = given().log().all().spec(cr).body(order).when().post("/api/ecom/order/create-order").then().log().all().extract().response().asString();
		System.out.println(orderresp);
		JsonPath JS2 = new JsonPath(orderresp);
//		String productOrderId = JS2.get("productOrderId");
		
		//delete product
		
		RequestSpecification del = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token).setContentType(ContentType.JSON).build();
		String deleteres = given().spec(del).pathParam("productId", pid).when().delete("/api/ecom/product/delete-product/{productId}").then().log().all().extract().response().asString();
		
		System.out.println(deleteres);
		
		JsonPath js3 = new JsonPath(deleteres);
		String msg= js3.get("message");
		Assert.assertEquals(msg,"Product Deleted Successfully");
	}
	
	
	

	

}
