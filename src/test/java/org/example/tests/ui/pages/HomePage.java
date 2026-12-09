package org.example.tests.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    private static final By HOME_LINK = By.cssSelector("[data-test='nav-home']");
    private static final By VIEWPORT_META = By.cssSelector("meta[name='viewport']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_LINK));
    }

    public boolean isNavigationItemVisible(String item) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='" + item + "']"))
        ).isDisplayed();
    }

    public void openContactPage() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-test='nav-contact']"))
        ).click();
        wait.until(ExpectedConditions.urlContains("/contact"));
    }

    public String getViewportMetadata() {
        WebElement meta = driver.findElement(VIEWPORT_META);
        return meta.getDomAttribute("content");
    }

    public boolean hasHorizontalOverflow() {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return document.documentElement.scrollWidth > document.documentElement.clientWidth;"
        );
    }
}
