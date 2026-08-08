package com.mycompany.qa.api.clients;

import com.mycompany.qa.api.models.UserDto;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private static final String USER_ENDPOINT = "/user";

    public UserApiClient() {
        // Базовая настройка RestAssured
        RestAssured.baseURI = BASE_URL;
    }

    @Step("Отправка POST запроса на создание пользователя: {user.username}")
    public Response createUser(UserDto user) {
        return given()
                .contentType(ContentType.JSON)
                .body(user) // RestAssured сам сериализует объект в JSON через Jackson
                .when()
                .post(USER_ENDPOINT)
                .then()
                .extract().response(); // Возвращаем сырой Response для проверок в тесте
    }

    @Step("Отправка GET запроса для получения пользователя: {username}")
    public Response getUserByUsername(String username) {
        return given()
                .pathParam("username", username)
                .when()
                .get(USER_ENDPOINT + "/{username}")
                .then()
                .extract().response();
    }
}