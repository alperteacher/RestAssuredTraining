package ApiTests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/*
    given()      ->   İsteği hazırlarız (parametre, header, token, body)      -> İstek sekmesini doldurmak
    when()       ->   İsteği göndeririz (get, post, put, delete, ...)         -> Send butonu
    then()       ->   Yanıtı doğrularız (assertion)                           -> test results / gözlem alanı
*/

public class POST_CreateAUser {

    @Test
    public void test1(){
        System.out.println("Test başladı");
        // Rest Assured Anatomisi

        // Base URL ana url dir, isteklerin en ön ekidir.
        RestAssured.baseURI = "https://gorest.in/public/v2";

        // Body kısmı, json olarak tanımlanır
        String json =
                """
                        {
                            "name": "Tester One",
                            "email": "alpe324234t@gmail.com",
                            "gender": "female",
                            "status": "active"
                        }
                """;

        given().
                body(json).
                header("Authorization", "Bearer demo-token")
                .contentType(ContentType.JSON).    // -> 1) Hazırlık Adımı (gönderliecek body verisi ve kimlik bilgisi burada tanımlanır)
        when().
                post("/users").                                                                   // -> 2) İstek gönder (post isteği) (METHOT + ENDPOINT burada tanımlanır)
        then().
                log().body().
                statusCode(201);                                                                  // -> 3) assertion yap, veri kontrol et (statü kodu doğru mu)

        System.out.println("Test bitti");
    }

    /*
        given.body(json) -> giden isteğin json verisi
        given.headers("key","value") -> giden isteğin headers verisi
        when().metod(/endpoint) -> metod = get,post,put,... send butonu
        then().log().all() -> tüm response loglar (.body() - .headers() olarak ta sadece bir kısım loglabilinir)
        then().statusCode(x) -> response statü kodunu doğrular
    */

}
