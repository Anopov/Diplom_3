package com.example.diplom3.tests;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.example.UserApi;
import org.example.UserLoginRequest;
import org.example.UserRegisterRequest;
import org.example.diplom3.pages.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.example.UserApi.userLogin;
import static org.example.UserApi.userRegister;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BrowserBaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private PersonalAccountPage personalAccountPage;
    private RegistrationPage registrationPage;
    private PasswordRecoveryPage passwordRecoveryPage;

    private String uniqueEmail;
    private String uniquePassword ;
    private String uniqueName;
    private String accessToken;

    /* Перед каждым тестом формируем уникальные значения email, password и name.
      И выполняем регистрацию пользователя.
      Открываем браузер */
    @BeforeEach
    void setUp() {
        String browser = System.getProperty("browser"); // Получаем  настройку браузера из базового класса
        setUpDriver(browser); // Передаём тип браузера в метод setUpDriver

        uniqueEmail = "Email" + System.currentTimeMillis() + "@yandex.ru";
        uniquePassword = "Pass" + System.currentTimeMillis();
        uniqueName = "Name" + System.currentTimeMillis();

        // Создаем и выполняем запрос регистрации пользователя
        UserRegisterRequest requestBody = new UserRegisterRequest(uniqueEmail, uniquePassword, uniqueName);
        Response response = userRegister(requestBody);
    }

    /* Удаление пользователя после каждого теста
       Закрытие браузера */
    @AfterEach
    public void tearDown() {
        // Создаем и выполняем запрос авторизации зарегистрированного пользователя с уникальными данными
        UserLoginRequest requestBody = new UserLoginRequest(uniqueEmail, uniquePassword);
        Response response = userLogin(requestBody);

        if(response.getStatusCode() == SC_OK){
            this.accessToken = response.jsonPath().getString("accessToken").replaceFirst("^Bearer\\\\s+", "");

            if (!accessToken.isEmpty()) {
                UserApi.deleteUserByAccessToken(accessToken); // Удаляем пользователя, если токен существует
            }
        }
        if (driver != null) {
            driver.quit();
        }
    }

    /* 1. Тест для проверки успешной авторизации пользователя
        по кнопке «Войти в аккаунт» на главной странице */
    @DisplayName("Проверка авторизации пользователя с главной страницы - в chrome или yandex") //
    @Description("Авторизация пользователя с главной страницы выполняется успешно")
    @Test
    public void testAuthorizationThroughLogInAccount() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickLoginAccountButton();// кликаем по кнопке Войти в аккаунт

        loginPage = new LoginPage(driver);
        // Проверяем, что открылась форма входа
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается");
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        Thread.sleep(5000);
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");
    }

    /* 2. Тест для проверки успешной авторизации пользователя
            через «Личный кабинет» на главной странице */
    @DisplayName("Проверка авторизации пользователя через Личный кабинет - в chrome или yandex") //
    @Description("Авторизация пользователя через Личный кабинет выполняется успешно")
    @Test
    public void testAuthorizationThroughPersonalAccount() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickPersonaAccountButton();// кликаем по кнопке Личный кабинет

        loginPage = new LoginPage(driver);
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        Thread.sleep(5000);
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");
    }

    /* 3. Тест для проверки успешной авторизации пользователя
        через кнопку Войти в форме регистрации */
    @DisplayName("Проверка авторизации пользователя через Войти из формы регистрации - в chrome или yandex") //
    @Description("Авторизация пользователя из формы регистрации выполняется успешно")
    @Test
    public void testAuthorizationViaRegistrationForm() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickPersonaAccountButton();// кликаем по кнопке Личный кабинет

        loginPage = new LoginPage(driver);
        loginPage.clickOnRegisterButton();// кликаем по кнопке Зарегистрироваться

        registrationPage = new RegistrationPage(driver);
        registrationPage.clickOnSignButton();// кликаем по кнопке Войти

        loginPage = new LoginPage(driver);
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        Thread.sleep(5000);
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");
    }

    /* 4. Тест для проверки успешной авторизации пользователя
       через кнопку Войти в форме восстановления */
    @DisplayName("Проверка авторизации пользователя через Войти из формы восстановления пароля - в chrome и yandex") //
    @Description("Авторизация пользователя из формы восстановления пароля выполняется успешно")
    @Test
    public void testAuthorizationViaPasswordRecovery() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickPersonaAccountButton();// кликаем по кнопке Личный кабинет

        loginPage = new LoginPage(driver);
        loginPage.clickOnRegisterButton();// кликаем по кнопке Восстановить пароль

        passwordRecoveryPage = new PasswordRecoveryPage(driver);
        passwordRecoveryPage.clickOnSignButton();// кликаем по кнопке Войти

        loginPage = new LoginPage(driver);
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        Thread.sleep(5000);
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");
    }
}

