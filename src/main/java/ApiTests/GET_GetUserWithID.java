package ApiTests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GET_GetUserWithID {

    @Test
    public void test1(){
        RestAssured.baseURI = "https://gorest.in/public/v2";

        given().
        when().
                get("/users/1025").
        then().
                log().body();
    }
}
