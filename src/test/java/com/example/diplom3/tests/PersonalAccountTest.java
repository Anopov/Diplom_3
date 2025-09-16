package com.example.diplom3.tests;

import io.restassured.response.Response;
import org.example.UserApi;
import org.example.UserLoginRequest;
import org.example.UserRegisterRequest;
import org.example.diplom3.pages.HomePage;
import org.example.diplom3.pages.LoginPage;
import org.example.diplom3.pages.PersonalAccountPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.example.UserApi.userLogin;
import static org.example.UserApi.userRegister;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonalAccountTest extends BrowserBaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private PersonalAccountPage personalAccountPage;

    private String uniqueEmail;
    private String uniquePassword;
    private String uniqueName;
    private String accessToken;
    String browser = System.getProperty("browser"); // Получаем  настройку браузера из базового класса

    /* Перед каждым тестом формируем уникальные значения email, password и name
       И выполняем регистрацию пользователя.
       Открываем браузер */
    @BeforeEach
    void setUp() {
        setUpDriver(browser); // Передаём тип браузера в метод setUpDriver
        uniqueEmail = "Email" + System.currentTimeMillis() + "@yandex.ru";
        uniquePassword = "Pass" + System.currentTimeMillis();
        uniqueName = "Name" + System.currentTimeMillis();

        // Создаем и выполняем запрос регистрации пользователя
        UserRegisterRequest requestBody = new UserRegisterRequest(uniqueEmail, uniquePassword, uniqueName);
        Response response = userRegister(requestBody);
    }

    /* Удаление пользователя после каждого теста
     */
    @AfterEach
    public void tearDown() {
        // Создаем и выполняем запрос авторизации зарегистрированного пользователя с уникальными данными
        UserLoginRequest requestBody = new UserLoginRequest(uniqueEmail, uniquePassword);
        Response response = userLogin(requestBody);

        if (response.getStatusCode() == SC_OK) {
            this.accessToken = response.jsonPath().getString("accessToken").replaceFirst("^Bearer\\\\s+", "");
            if (!accessToken.isEmpty()) {
                UserApi.deleteUserByAccessToken(accessToken); // Удаляем пользователя, если токен существует
            }
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Проверка перехода из Личного кабинета в конструктор по клику Конструктор")
    public void testAccountTransitionConstructor() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickLoginAccountButton();// кликаем по кнопке Личный кабинет

        // Выполняем авторизацию  зарегистрированным ранее пользователем
        loginPage = new LoginPage(driver);
        // Проверяем, что открылась форма входа
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается");
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");

        // Кликаем по кнопке Личный кабинет и выполняем вход в него авторизованным пользователем
        homePage.clickPersonaAccountButton();

        personalAccountPage = new PersonalAccountPage(driver);
        // Проверяем, что переход в Личный кабинет выполнен успешно (по наличию надписи Профиль )
        assertTrue(personalAccountPage.visibilityProfileLabel(), "Надпись Профиль не отображается");
        //Проверим переход из Личного кабинета в Конструктор
        personalAccountPage.clickConstructorButton();// кликаем по кнопке Конструктор
        homePage.waitForLoadHeader();
        assertTrue(homePage.inscriptionCollectBurgerVisible(),"Надпись Соберите бургер не отображается");
    }

    @Test
    @DisplayName("Проверка перехода из Личного кабинета в конструктор по клику логотипа Stellar Burgers")
    public void testAccountTransitionLogo() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickLoginAccountButton();// кликаем по кнопке Личный кабинет

        // Выполняем авторизацию  зарегистрированным ранее пользователем
        loginPage = new LoginPage(driver);
        // Проверяем, что открылась форма входа
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается");
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");

        // Кликаем по кнопке Личный кабинет и выполняем вход в него авторизованным пользователем
        homePage.clickPersonaAccountButton();

        personalAccountPage = new PersonalAccountPage(driver);
        // Проверяем, что переход в Личный кабинет выполнен успешно (по наличию надписи Профиль )
        assertTrue(personalAccountPage.visibilityProfileLabel(), "Надпись Профиль не отображается");
        //Проверим переход из Личного кабинета в Конструктор
        personalAccountPage.clickLogoStellarBurgers(); // кликаем по кнопке логотипа Stellar Burgers
        homePage.waitForLoadHeader();
        assertTrue(homePage.inscriptionCollectBurgerVisible(),"Надпись Соберите бургер не отображается");
    }

    @Test
    @DisplayName("Проверка выхода из личного кабинета")
    public void testLogOut() throws InterruptedException {

        homePage = new HomePage(driver);
        homePage.openHomePage(); // Открываем стартовую страницу
        homePage.clickLoginAccountButton();// кликаем по кнопке Личный кабинет

        // Выполняем авторизацию  зарегистрированным ранее пользователем
        loginPage = new LoginPage(driver);
        // Проверяем, что открылась форма входа
        assertTrue(loginPage.openingLoginForm(), "Форма входа не отображается");
        loginPage.fillUserLoginForm(uniqueEmail, uniquePassword);
        loginPage.clickOnSignButton();// кликаем по кнопке Войти
        // Проверяем, что регистрация выполнилась успешно (выполнен переход на стартовую страницу
        assertTrue(homePage.inscriptionCollectBurgerVisible(), "Надпись Соберите бургер не отображается");

        // Кликаем по кнопке Личный кабинет и выполняем вход в него авторизованным пользователем
        homePage.clickPersonaAccountButton();

        personalAccountPage = new PersonalAccountPage(driver);
        // Проверяем, что переход в Личный кабинет выполнен успешно (по наличию надписи Профиль )
        assertTrue(personalAccountPage.visibilityProfileLabel(), "Надпись Профиль не отображается");
        //Проверим переход из Личного кабинета в Конструктор
        personalAccountPage.clickExitButton(); // кликаем по кнопке Выход
        loginPage.waitForLoadPage();
        assertTrue(loginPage.openingLoginForm(),"Форма входа не отображается");
    }
}
