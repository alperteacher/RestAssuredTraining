package gorestin;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GET_GetUserWithID {

    @Test
    public void test1(){
        given().
        when().
                get("/users/"  + API_CONFIG.user_id).
        then().
                log().body();
    }
}
