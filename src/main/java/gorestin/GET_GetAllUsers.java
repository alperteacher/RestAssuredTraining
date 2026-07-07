package gorestin;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GET_GetAllUsers {

    @Test
    public void test1(){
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
