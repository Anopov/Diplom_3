package com.example.diplom3.tests;


import io.qameta.allure.Description;
import org.example.diplom3.pages.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorTest extends BrowserBaseTest{

    private HomePage homePage;
    String browser = System.getProperty("browser"); // Получаем настройку браузера из базового класса

    // Перед каждым тестом запускаем браузер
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

     /* 1. Параметризованный тест для проверки перехода между
        разделами конструктора (Булки, Соусы, Начинки )
        */
    @DisplayName("Проверка перехода между разделами в конструкторе - в chrome или yandex") //
    @Description("Переход между разделами Конструктора выполняется успешно")
    @Test
    public void testTransitionBetweenSectionsConstructor() throws InterruptedException {

            homePage = new HomePage(driver);
            homePage.openHomePage(); // Открываем стартовую страницу
            homePage.clickConstructorButton();// кликаем по кнопке Конструктор

            // Проверим наличие Кратерной булки на странице
            assertTrue(homePage.isCraterBunButtonPresent(), "Элемент Кратерная булка не отображается");

            Thread.sleep(3000);
            homePage.clickSaucesButton();// кликаем по кнопке Соусы
            Thread.sleep(3000);
            homePage.scrollToSauceWithSpikes();// прокручиваем вниз, пока не появится элемент "Соус с шипами"

            homePage.clickFillingButton() ;// кликаем по кнопке Начинки
            Thread.sleep(3000);
            homePage.scrollToFillingCrispyMineralRings();// прокручиваем вниз, пока не появится элемент "Хрустящие минеральные кольца"
    }
}
