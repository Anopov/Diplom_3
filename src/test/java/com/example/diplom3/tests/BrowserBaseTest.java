package com.example.diplom3.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public abstract class BrowserBaseTest {

    public WebDriver driver;

    String driverPath = "C:/Program Files (x86)/Yandex/YandexBrowser/yandexdriver.exe";
    String browserPath = "C:/Users/User/AppData/Local/Yandex/YandexBrowser/Application/browser.exe";

    public void setUpDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "yandex":
                System.setProperty("webdriver.chrome.driver", driverPath);
                ChromeOptions options = new ChromeOptions();
                options.setBinary(browserPath);
                driver = new ChromeDriver(options);
                break;
            default:
                throw new IllegalArgumentException("Данный тип браузера не поддерживается");
        }
    }

}
