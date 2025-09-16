package org.example.diplom3.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.By.xpath;

//Класс личного кабинета
public class PersonalAccountPage {

    private WebDriver driver;

    // Локаторы для соответствующих элементов

    @FindBy(xpath="//*[@id=\"root\"]/div/header/nav/a/p")
    private WebElement personalAccountButton;// Локатор кнопки Личный кабинет

    @FindBy(xpath="//*[@id=\"root\"]/div/header/nav/ul/li[1]/a")
    private WebElement ConstructorButton;// Локатор для кнопки Конструктор

    @FindBy(xpath="//*[@id=\"root\"]/div/header/nav/ul/li[1]/a/p")
    private WebElement logoStellarBurgers;// Локатор логотипа Stellar Burgers

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/nav/ul/li[3]/button")  // Использование XPath
    private WebElement exitButton; // Локатор кнопки Выход

    @FindBy(xpath="//*[@id=\"root\"]/div/main/div/nav/ul/li[1]/a")
    private WebElement ProfileButton;// Локатор надписи Профиль

    public PersonalAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public void clickConstructorButton() { ConstructorButton.click(); } // Метод клика по кнопке Конструктор
    public void clickLogoStellarBurgers() { logoStellarBurgers.click(); } // Метод клика по кнопке логотипа Stellar Burgers
    public void clickExitButton() { exitButton.sendKeys(Keys.ENTER); } // Метод клика по кнопке Выход

    // Проверка видимости надписи Профиль
    public boolean visibilityProfileLabel() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(ProfileButton));
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }
}
