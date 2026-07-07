package gorestin;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DELETE_DeleteAUser {

    @Test
    public void test1(){
        given().
                header("Authorization", API_CONFIG.header).
        when().
                delete("/users/" + API_CONFIG.user_id).
        then().
                log().body();
    }
}
