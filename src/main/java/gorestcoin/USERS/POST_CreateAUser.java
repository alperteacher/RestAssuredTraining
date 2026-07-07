package gorestcoin.USERS;

import gorestcoin.HelperFunctions;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static gorestcoin.HelperFunctions.*;
import static io.restassured.RestAssured.given;


public class POST_CreateAUser {

    @Test
    public void apiTest(){
        RestAssured.baseURI = "https://www.gorest.co.in/public/v2";
        String bearerToken = "0b13c1e416b2b4c451089a35320a3c7edec52ad04f5098c40f31d38355c85905";

        String json = """
             {
                  "name": "%s",
                  "email": "%s",
                  "gender": "female",
                  "status": "active"
        }""".formatted(getFakeName(), getFakeEmail());

        given().
                auth().oauth2(bearerToken).
                contentType(ContentType.JSON).
                body(json).
        when().
                post("/users").
        then().
                log().body();
    }
}
