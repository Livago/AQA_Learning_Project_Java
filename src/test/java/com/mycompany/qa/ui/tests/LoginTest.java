package com.mycompany.qa.ui.tests;

import com.mycompany.qa.ui.pages.LoginPage;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;

public class LoginTest {

    //public final String BASE_URL = "https://www.saucedemo.com/";
    public final String BASE_URL = "https://sauce-demo.myshopify.com/account/login";
    private final LoginPage loginPage = new LoginPage();

    @Test
    public void successfulLoginTest() {
        loginPage.open(BASE_URL)
                .loginAs("standard_user", "secret_sauce");

        // Проверка: мы должны оказаться на странице товаров,
        // например, проверив наличие элемента корзины на следующей странице (InventoryPage)
        // Для примера используем простой локатор
        com.codeborne.selenide.Selenide.$(".shopping_cart_link").shouldBe(visible);
    }

}
