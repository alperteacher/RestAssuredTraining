package gorestcoin.POSTS;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GET_GetAllPosts {

    @Test
    public void apiTest(){
        RestAssured.baseURI = "https://www.gorest.co.in/public/v2";

        given().
                when().
                get("/posts").
                then().
                log().body();
    }
}
