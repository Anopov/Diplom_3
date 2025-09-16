package org.example.diplom3.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Класс страницы регистрации
public class RegistrationPage {

    private WebDriver driver;

    // Локаторы для соответствующих элементов
    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset[1]/div/div/input")
    private WebElement nameField;// Локатор поля для ввода Имени

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset[2]/div/div/input")
    private WebElement emailField;// Локатор поля для ввода Email

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset[3]/div/div/input")
    private WebElement passwordField;// Локатор поля для ввода пароля

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/div/p/a")
    private WebElement loginButton;// Локатор кнопки Войти

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/button")
    private WebElement registerButton;// Локатор кнопки Зарегистрироваться

    @FindBy(xpath = "//*[@id=\"root\"]/div/header/nav/a/p")
    private WebElement personalAccountButton;// Локатор кнопки Личный кабинет

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form")
    private WebElement registrationForm;// Локатор формы регистрации

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset[3]/div/p")
    private WebElement incorrectPasswordError;// Локатор ошибки с некорректным паролем

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // метод ожидания загрузки страницы
    public void waitForLoadHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(registrationForm));
    }

    // Метод проверки открытия формы регистрации
    public boolean openingRegistrationForm() {
        return registrationForm.isDisplayed();
    }

    // Метод заполнения формы регистрации (имя, email, password)
    public void fillRegistrationForm(String name, String email, String password) {
        nameField.sendKeys(name);
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
    }

    public void clickOnSignButton() {
        loginButton.click();
    } // Метод клика по кнопке Войти

    public void clickOnRegisterButton() {
        registerButton.click();
    } // Метод клика по кнопке Зарегистрироваться

    public boolean incorrectPasswordError() {
        return incorrectPasswordError.isDisplayed();
    }
}
