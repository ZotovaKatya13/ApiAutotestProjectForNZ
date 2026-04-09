package api;

import constants.Constants;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.auth.request.AuthRequest;

import static io.restassured.RestAssured.given;

public class Auth {
    private final Constants constants = new Constants();

    public Response confirmCode(AuthRequest request){
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Accept", "application/json")
                .body(request)
                .when()
                .post(constants.AUTH + "/" + constants.CONFIRMCODE)
                .then()
                .log()
                .all()
                .extract().response();
    }

    public <T> T login(AuthRequest request, Class<T> expectedClass){
//        Response response = given()
//                .log().all()
//                .contentType(ContentType.JSON)
//                .accept(ContentType.JSON)
//                .header("Accept", "application/json")
//                .body(request)
//                .when()
//                .post(constants.AUTH + "/" + constants.LOGIN);
//        // Логируем полный ответ сервера
//        response.then().log().all();
//        // Теперь проверяем статус
//        response.then().statusCode(200);
//        return response.as(expectedClass);

        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Accept", "application/json")
                .body(request)
                .when()
                .post(constants.AUTH + "/" + constants.LOGIN)
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(expectedClass);
    }
}
