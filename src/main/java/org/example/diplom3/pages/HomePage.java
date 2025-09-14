package org.example.diplom3.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

// Класс для стартовой страницы https://stellarburgers.nomoreparties.site/
public class HomePage {

    private WebDriver driver;

    // Локаторы для соответствующих элементов
    @FindBy(xpath = "/html/body/div/div/header/nav/a")
    private WebElement personalAccountButton;// Локатор кнопки "Личный кабинет"

    @FindBy(xpath = "/html/body/div/div/main/section[2]/div/button")
    private WebElement loginAccountButton;// Локатор кнопки "Войти в аккаунт"

    @FindBy(xpath = "//*[@id=\"root\"]/div/header/nav/ul/li[1]/a/p")
    private WebElement constructorButton;// Локатор кнопки "Конструктор"

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/section[1]/div[1]/div[1]/span")
    private WebElement bunButton;// Локатор кнопки "Булки"

    @FindBy(xpath = " //*[@id=\"root\"]/div/main/section[1]/div[2]/ul[1]/a[2]/p")
    private WebElement craterBunButton;// Локатор "Краторной булки"

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/section[1]/div[1]/div[2]")
    private WebElement saucesButton;// Локатор кнопки "Соусы"

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/section[1]/div[2]/ul[2]/a[4]/p")
    private WebElement  sauceWithSpikes;// Локатор "Соуса с шипами"

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/section[1]/div[1]/div[3]")
    private WebElement fillingButton;// Локатор кнопки "Начинки"

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/section[1]/div[2]/ul[3]/a[5]/p")
    private WebElement  fillingСrispyMineralRings;// Локатор начинки "Хрeстящие минеральные кольца"

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/section[1]/h1")
    private WebElement  inscriptionCollectBurger;// Локатор "Cоберите бургер"


    // Конструктор принимает драйвер
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Инициализация локаторов
    }

    // метод ожидания загрузки страницы
    public void waitForLoadHeader(){
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#root > div > main > section.BurgerIngredients_ingredients__1N8v2 > h1")));
    }
    // Открытие стартовой страницы
    public void openHomePage() {
        driver.get("https://stellarburgers.nomoreparties.site/");
        waitForLoadHeader();
    }

    public void clickPersonaAccountButton() { personalAccountButton.click(); } // Метод клика по кнопке Личный кабинет
    public void clickLoginAccountButton() { loginAccountButton.click(); } // Метод клика по кнопке Войти в аккаунт
    public void clickConstructorButton() { constructorButton.click(); } // Метод клика по кнопке Конструктор
    public void clickBunButton() { bunButton.click(); } // Метод клика по кнопке Булки
    public void clickSaucesButton() { saucesButton.click(); } // Метод клика по кнопке Соусы
    public void clickFillingButton() { fillingButton.click(); } // Метод клика по кнопке Начинки

    // Метод для проверки видимости "Соберите бургер"
    public boolean inscriptionCollectBurgerVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(inscriptionCollectBurger));
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }
   // Метод для проверки наличия Кратерной булки
   public boolean isCraterBunButtonPresent() {
       try {
           return craterBunButton.isDisplayed();
       } catch (Exception e) {
           return false;
       }
   }

     // Метод прокручивает страницу вниз до появления элемента "Соус с шипами".
    public void scrollToSauceWithSpikes() {
        WebElement targetElement = sauceWithSpikes; // Получаем элемент "Соус с шипами"
        // Выполняем прокрутку до элемента
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                targetElement
        );
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(targetElement));
    }

    // Метод прокручивает страницу вниз до появления элемента "Хрустящие минеральные кольца"
    public void scrollToFillingCrispyMineralRings() {
        WebElement targetElement = fillingСrispyMineralRings; // Получаем элемент "Хрустящие минеральные кольца"
        // Выполняем прокрутку до элемента
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                targetElement
        );
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(targetElement));
    }
}
