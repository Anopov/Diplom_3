package org.example;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site";
    public static String globalAccessToken;

    //  Метод создания нового пользователя
    @Step("Регистрация нового пользователя с параметрами email, password, name")
    public static Response userRegister(UserRegisterRequest requestBody) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/auth/register");
    }

    // Метод авторизации пользователя по email, password
    @Step("Авторизация пользователя по email и password")
    public static Response userLogin(UserLoginRequest requestBody) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/auth/login");
    }

    // Метод удаления пользователя
    @Step("Удаление пользователя по его accessToken из регистрации")
    public static void deleteUserByAccessToken(String accessToken) {
        given()
                .baseUri(BASE_URL)
                .header("Authorization", "Bearer " + accessToken)
                .delete("/api/auth/user"); // Выполняем DELETE-запрос на удаление пользователя
    }
}
