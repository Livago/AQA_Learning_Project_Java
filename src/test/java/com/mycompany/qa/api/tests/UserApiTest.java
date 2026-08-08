package com.mycompany.qa.api.tests;

import com.mycompany.qa.api.clients.UserApiClient;
import com.mycompany.qa.api.models.UserDto;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

@Epic("Управление пользователями (API)")
@Feature("CRUD операции сущности User")
public class UserApiTest {

    private UserApiClient userApiClient;
    private UserDto testUser;

    @BeforeEach
    public void setUp() {
        userApiClient = new UserApiClient();

        // Паттерн Builder для удобной генерации тестовых данных
        testUser = UserDto.builder()
                .id(10500L)
                .username("test_java_sdet")
                .firstName("Григорий")
                .email("grigory@example.com")
                .password("SuperSecret123")
                .userStatus(1)
                .build();
    }

    @Test
    @DisplayName("Успешное создание нового пользователя и проверка его данных")
    @Description("Тест проверяет метод POST /user и последующий GET /user/{username} для валидации сохранения в БД")
    public void shouldCreateAndRetrieveUserSuccessfully() {

        // 1. Action (Выполняем POST запрос)
        Response createResponse = userApiClient.createUser(testUser);

        // Assert (Проверяем статус-код создания)
        assertThat(createResponse.statusCode())
                .as("Ожидался статус код 200 OK при создании")
                .isEqualTo(200);

        // 2. Action (Выполняем GET запрос, чтобы убедиться, что данные реально сохранились)
        Response getResponse = userApiClient.getUserByUsername(testUser.getUsername());

        // Десериализуем JSON-ответ обратно в Java-объект для удобных проверок
        UserDto createdUser = getResponse.as(UserDto.class);

        // 3. Assert (Множественные проверки с помощью assertAll из JUnit 5)
        assertAll("Проверка консистентности полей пользователя",
                () -> assertThat(getResponse.statusCode()).isEqualTo(200),
                () -> assertThat(createdUser.getUsername()).isEqualTo(testUser.getUsername()),
                () -> assertThat(createdUser.getFirstName()).isEqualTo(testUser.getFirstName()),
                () -> assertThat(createdUser.getEmail()).isEqualTo(testUser.getEmail())
        );
    }
}