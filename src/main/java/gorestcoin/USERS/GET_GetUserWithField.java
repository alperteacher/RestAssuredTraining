package gorestcoin.USERS;

import static gorestcoin.User_CONFIG.*;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GET_GetUserWithField {

    @Test
    public void apiTest(){
        RestAssured.baseURI = "https://gorest.co.in/public/v2";

        String field = "?email=" + user.email();

        given().
                auth().oauth2(token).
        when().
                get("/users/" + field).
                then().
        log().body();
    }

}
