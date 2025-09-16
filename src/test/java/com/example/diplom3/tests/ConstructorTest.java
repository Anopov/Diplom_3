package com.example.diplom3.tests;


import org.example.diplom3.pages.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConstructorTest extends BrowserBaseTest {

    private HomePage homePage;

    String browser = System.getProperty("browser"); // Получаем настройку браузера из базового класса

    @BeforeEach
    void setUp() {
        setUpDriver(browser); // Передаём тип браузера в метод setUpDriver
    }

    // Закрытие браузера после каждого теста
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Проверка перехода на вкладку Соусы")
    public void testConstructorTransitionSauces() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickSaucesButton();// кликаем по кнопке Соусы
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.attributeContains(homePage.getSaucesButton(), "class", "tab_tab_type_current__2BEPc"));
    }

    @Test
    @DisplayName("Проверка перехода на вкладку Начинки")
    public void testConstructorTransitionFilling() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickFillingButton();// кликаем по кнопке Соусы
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.attributeContains(homePage.getFillingButton(), "class", "tab_tab_type_current__2BEPc"));
    }

    @Test
    @DisplayName("Проверка перехода на вкладку Булки")
    public void testConstructorTransitionBun() throws InterruptedException {
        // По дефолту при открытии констуктора установлен выбор на "Булки", поэтому сначала кликаем на Начинки
        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickFillingButton();// кликаем по кнопке Соусы
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.attributeContains(homePage.getFillingButton(), "class", "tab_tab_type_current__2BEPc"));
        homePage.clickBunButton(); //кликаем по кнопке Булки
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.attributeContains(homePage.getBunButton(), "class", "tab_tab_type_current__2BEPc"));

    }
}
