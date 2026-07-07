package gorestin;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static gorestin.HelperFunctions.*;
import static io.restassured.RestAssured.given;

public class PUT_EditUserData {

    @Test
    public void test1(){
        String json =
                """
                {
                    "name": "%s",
                    "email": "%s",
                    "gender": "male",
                    "status": "inactive"
                }
                """.formatted(getFakeName(), getFakeEmail());

        given().
                body(json).
                header("Authorization", API_CONFIG.header).
                contentType(ContentType.JSON).
        when().
                put("/users/" + API_CONFIG.user_id).
        then().
                log().body();
    }

}
