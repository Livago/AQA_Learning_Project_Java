package com.mycompany.qa.ui.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement usernameField = $("[data-test='username']");
    private final SelenideElement usernameFieldId = $("#customer_email");

    private final SelenideElement passwordField = $("[data-test='password']");
    private final SelenideElement loginButton = $("[data-test='login-button']");
    private final SelenideElement errorMessage = $("[data-test='error']");


    public LoginPage open(String url) {
        com.codeborne.selenide.Selenide.open(url);
        return this;
    }

    public LoginPage enterUsername(String username) {
        usernameFieldId.setValue(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordField.setValue(password);
        return this;
    }

    public void clickLogin() {
        loginButton.click();
    }

    // Метод, объединяющий шаги для удобства
    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Геттер для получения элемента ошибки (чтобы проверять его в тесте)
    public SelenideElement getErrorMessage() {
        return errorMessage;
    }


}
