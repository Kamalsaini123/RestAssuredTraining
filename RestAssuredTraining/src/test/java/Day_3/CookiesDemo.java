package Day_3;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class CookiesDemo {
	
//	@Test(priority=1)
//	void TestCookies() {
//		
//		given()
//		
//		.when()
//		.get("https://www.google.com/")
//		.then()
//		.cookie("AEC","AEC=AaJma5v2biTnKVAYa-zm6Gv5tqf6PuXbWcUqAxNvOfZiMtxXZUmRWDAnSIs")
//		.log().all();
//	}
	
	@Test(priority=1)
	void GetCookiesInfo() {
		
		Response res = given()
		
		.when()
		.get("https://www.google.com/");
		//for single cookies
		String value = res.getCookie("AEC");
		System.out.println("value of cookie name is =====> " + value);
		
		//for multiple cookies
		Map<String,String> multiplecookies = res.getCookies();
		System.out.println(multiplecookies.keySet());
		
		for(String K:multiplecookies.keySet()) {
			String cookies_value = res.getCookie(K);
			System.out.println(K+"=====>"+cookies_value);
		}
	}


}
