package ApiTests;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GET_GetAllUsers {

    @Test
    public void test1(){
        RestAssured.baseURI = "https://gorest.in/public/v2";

        given().
                queryParam("per_page","100").
        when().
                get("/users").
        then().
                log().body();
    }

    /*
        given.queryParam("key","value")

        -> endpointin sonune query eklemesi yapar
        -> www.xyz.com/search?key=value
    */
}
