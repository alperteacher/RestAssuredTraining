package gorestcoin.USERS;

import static gorestcoin.User_CONFIG.*;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GET_GetUserWithID {

    @Test
    public void apiTest(){
        RestAssured.baseURI = "https://gorest.co.in/public/v2";

        given().
                auth().oauth2(token).
        when().
                get("/users/" + user.id()).
        then().
                log().body();
    }

}
