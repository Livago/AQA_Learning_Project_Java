package com.mycompany.qa.ui.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import org.openqa.selenium.By;

public class ProductsPage {

    private final SelenideElement backpackAddButton = $("[data-test='add-to-cart-sauce-labs-backpack']");
    private final SelenideElement cartButton = $("[data-test='shopping-cart-link']");
}
