package org.example.diplom3.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Класс для авторизации пользователя
public class LoginPage {

    private WebDriver driver;

    // Локаторы для соответствующих элементов
    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset[1]/div/div/input")
    private WebElement emailField;// Локатор поля для ввода Email

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset[2]/div/div/input")
    private WebElement passwordField;// Локатор поля для ввода пароля

    @FindBy(xpath = "/html/body/div/div/main/div/form/button")
    private WebElement loginButton;

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/div/p[1]/a")
    private WebElement registerButton;// Локатор кнопки Зарегистрироваться

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/div/p[2]/a")
    private WebElement restorePasswordButton;// Локатор кнопки Восстановить пароль

    @FindBy(xpath = "//*[@id=\"root\"]/div/header/nav/a/p")
    private WebElement personalAccountButton;// Локатор кнопки Личный кабинет - не активна, возможно стоит удалить

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form")
    private WebElement loginForm;// Локатор формы входа

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    // метод ожидания загрузки страницы
    public void waitForLoadPage() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(loginForm));
    }

    // Метод проверки открытия формы входа
    public boolean openingLoginForm() {
        return loginForm.isDisplayed();
    }

    // Метод заполнения формы входа (email, password)
    public void fillUserLoginForm(String email, String password) {
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
    }

    public void clickOnSignButton() {
        loginButton.sendKeys(Keys.ENTER);
    } // Метод клика по кнопке Войти

    public void clickOnRegisterButton() {
        registerButton.click();
    } // Метод клика по кнопке Зарегистрироваться
}

