package Day_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.Reader;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;



public class WaytoCreatePostRequestBodyUsingExternalJsonFile {
	POJOClass Data = new POJOClass();
	@Test(priority=2)
	void GetResponseBody() {
		when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.log().all();
		}
	@Test(priority=3)
	void PostUsingJsonOrg() throws FileNotFoundException {
		 File f = new File(".\\body.json");
		    FileReader fr = new FileReader(f);
		    JSONTokener jt = new JSONTokener(fr);
		    JSONObject Data = new JSONObject(jt);

		given()
		.header("Content-Type","application/json")
		.body(Data.toString())
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201)
		.log().all();
	}
	@Test(priority=1)
	void DeleteMetod() {
		when()
		.delete("http://localhost:3000/students/"+"4c0a")
		.then()
		.statusCode(200)
		.log().all();
	}
	@Test(priority=5)
	void postGetResponseBody() {
		when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.log().all();
		}

}
