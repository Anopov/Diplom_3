package com.example.diplom3.tests;

import io.restassured.response.Response;
import org.example.UserApi;
import org.example.UserLoginRequest;
import org.example.diplom3.pages.HomePage;
import org.example.diplom3.pages.LoginPage;
import org.example.diplom3.pages.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.example.UserApi.userLogin;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class RegistrationVerificationTest extends BrowserBaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;

    private String uniqueEmail;
    private String uniquePassword;
    private String incorrectPassword;
    private String uniqueName;
    private String accessToken;

    // Перед каждым тестом формируем уникальные значения email, password и firstname
    @BeforeEach
    void setUp() {
        String browser = System.getProperty("browser"); // Получаем  настройку браузера из базового класса
        setUpDriver(browser); // Передаём тип браузера в метод setUpDriver
        uniqueName = "Name" + System.currentTimeMillis();
        uniqueEmail = "Email" + System.currentTimeMillis() + "@example.com";
        uniquePassword = "Pass" + System.currentTimeMillis();
    }

    // Удаление пользователя после каждого теста, если получен AccessToken
    @AfterEach
    public void tearDown() {
        // Создаем и выполняем запрос авторизации зарегистрированного пользователя с уникальными данными
        UserLoginRequest requestBody = new UserLoginRequest(uniqueEmail, uniquePassword);
        Response response = userLogin(requestBody);

        if (response.getStatusCode() == SC_OK) {
            this.accessToken = response.jsonPath().getString("accessToken").replaceFirst("^Bearer\\\\s+", "");

            if (accessToken != null && !accessToken.isEmpty()) {
                UserApi.deleteUserByAccessToken(accessToken); // Удаляем пользователя, если токен существует
            }
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Регистрация пользователя выполняется успешно")
    public void testSuccessfulRegistration() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickLoginAccountButton();// кликаем по кнопке Войти в аккаунт

        loginPage = new LoginPage(driver);
        // Проверяем, что открылась форма входа
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается");
        loginPage.clickOnRegisterButton();// кликаем по кнопке Зарегистрироваться

        registrationPage = new RegistrationPage(driver);
        // Проверяем, что открылась форма регистрации
        assertTrue(registrationPage.openingRegistrationForm(), "Форма регистрации не отображается");

        // Заполняем данные о пользователе в форме регистрации
        registrationPage.fillRegistrationForm(uniqueName, uniqueEmail, uniquePassword);
        registrationPage.clickOnRegisterButton();// кликаем по кнопке Зарегистрироваться
        // Проверим, что регистрация выполнена успешно
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается"); // Проверяем, что открылась форма входа
    }

    @Test
    @DisplayName("Регистрация пользователя с некорректным паролем неуспешна")
    public void testErrorRegistrationWithIncorrectPassword() throws InterruptedException {

        incorrectPassword = "12345";

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickLoginAccountButton();// кликаем по кнопке Войти в аккаунт

        loginPage = new LoginPage(driver);
        // Проверяем, что открылась форма входа
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается");
        loginPage.clickOnRegisterButton();// кликаем по кнопке Зарегистрироваться

        registrationPage = new RegistrationPage(driver);
        // Проверяем, что открылась форма регистрации
        assertTrue(registrationPage.openingRegistrationForm(), "Форма регистрации не отображается");

        // Заполняем данные о пользователе в форме регистрации
        registrationPage.fillRegistrationForm(uniqueName, uniqueEmail, incorrectPassword);
        registrationPage.clickOnRegisterButton();// кликаем по кнопке Зарегистрироваться
        assertTrue(registrationPage.incorrectPasswordError(), "Ошибка с некорректным ПАРОЛЕМ не отображается");
    }
}

