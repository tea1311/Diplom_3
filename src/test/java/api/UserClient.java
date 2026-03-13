package api;

import constants.Urls;
import data.TestUser;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient {

    @Step("Создание пользователя через API")
    public Response createUser (TestUser user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(Urls.USER_REGISTER);
    }

    @Step("Авторизация пользователя")
    public Response loginUser (TestUser user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(Urls.USER_LOGIN);
    }

    @Step("Удаление пользователя по токену")
    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(Urls.USER_DELETE);
    }
}