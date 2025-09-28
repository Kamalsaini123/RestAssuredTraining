package Day_5;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParsingXMLResponse {
   // @Test
    void testXMLresponse(){
        //approach 1
        given()
                .when()
                .get("http://localhost:8080/users")
                .then()
                .statusCode(200)
                .header("Content-Type","application/xml")
                .body("Response.Status",equalTo("Success"))
                .body("Response.Data.User.Userdetails[0].ID",equalTo("12345"));

        //approach 2
        Response res = given()
                .when()
                .get("http://localhost:8080/users");
        Assert.assertEquals(res.getStatusCode(),200);
        Assert.assertEquals(res.getHeader("Content-Type"),"application/xml");
        String xmlresponse = res.xmlPath().get("Response.Data.User.Userdetails[1].ID").toString();
        Assert.assertEquals(xmlresponse,"12346");
    }

    @Test
    void testXMLresponses(){
        //approach 1
        Response res = given()
                .when()
                .get("http://localhost:8080/users");

        XmlPath xmlobj = new XmlPath(res.asString());
        List<String> Userdetails=xmlobj.getList("Response.Data.User.Userdetails");
        System.out.println(Userdetails.size());
        Assert.assertEquals(Userdetails.size(),4);
        System.out.println("Usertails details are correct");


        //verify email id is present on response or not

        List<String> Userdetails_email = xmlobj.getList("Response.Data.User.Userdetails.Email");
        boolean status = false;
        for(String username:Userdetails_email){
            if(username.equals("pony.doe@example.com")){
                status = true;
                break;
            }
        }
        Assert.assertEquals(status,true);

    }
}
