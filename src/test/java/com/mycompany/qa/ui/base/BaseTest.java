package com.mycompany.qa.ui.base;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    @BeforeEach
    public void setUp(){
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 5000; // (в миллисекундах)
        Configuration.headless = true;
    }

    @AfterEach
    public void tearDown(){
        Selenide.closeWebDriver();
    }
}
