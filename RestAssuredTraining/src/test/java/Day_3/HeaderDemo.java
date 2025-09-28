package Day_3;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class HeaderDemo {
	
//text/html; charset=ISO-8859-1
	
	//@Test
	
	void DemoHeader() {
		
		given()
		
		.when()
		.get("https://www.google.com/")
		.then()
		.header("Content-type","text/html; charset=ISO-8859-1")
		.header("Server","gws");
		
}
	
@Test(priority=1)
	
	void Multipleheader() {
		
		Response res = given()
		
		.when()
		.get("https://www.google.com/");
		
		String Header = res.getHeader("Content-type");
		System.out.println("Header value is ====> " + Header);
		
		Headers myheaders = res.getHeaders();
		for(Header hd:myheaders) {
			System.out.println(hd.getName()+"====>"+hd.getValue());
		}
		
}
	
}
