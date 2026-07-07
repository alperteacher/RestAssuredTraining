package gorestcoin.USERS;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;


public class GET_GetAllUsers {

    @Test
    public void apiTest(){
        RestAssured.baseURI = "https://www.gorest.co.in/public/v2";

        given().
        when().
                get("/users").
        then().
                log().body();
    }
}
