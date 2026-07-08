package gorestcoin.USERS;

import static gorestcoin.User_CONFIG.*;
import static gorestin.HelperFunctions.getFakeEmail;
import static gorestin.HelperFunctions.getFakeName;
import static io.restassured.RestAssured.given;

import gorestcoin.UserResponse;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class POST_CreateAUser {

    @Test
    public void apiTest(){
        RestAssured.baseURI = "https://gorest.co.in/public/v2";

        String json =
                """
                        {
                            "name": "%s",
                            "email": "%s",
                            "gender": "female",
                            "status": "active"
                        }
                """.formatted(getFakeName(), getFakeEmail());

        user = given().
                auth().oauth2(token).
                contentType(ContentType.JSON).
                body(json).
        when().
                post("/users").
        then().
                log().body().
                extract().as(UserResponse.class);
    }
}
