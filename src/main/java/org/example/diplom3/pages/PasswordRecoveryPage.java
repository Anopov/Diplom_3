package org.example.diplom3.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PasswordRecoveryPage {

    private WebDriver driver;

    // Локаторы для соответствующих элементов
    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/form/fieldset/div/div/input")
    private WebElement emailField;// Локатор поля для ввода email

    @FindBy(xpath="//*[@id=\"root\"]/div/main/div/div/p/a")
    private WebElement loginButton;// Локатор для кнопки Войти

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div")
    private WebElement PasswordRecoveryForm;// Локатор для формы восстановления пароля

    public PasswordRecoveryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Метод проверки открытия формы входа
    public void clickOnSignButton() {
        loginButton.sendKeys(Keys.ENTER);
    } // Метод клика по кнопке Войти
}
