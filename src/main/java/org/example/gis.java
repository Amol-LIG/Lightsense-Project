package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class gis {
    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@id='«r1»'])[1]");
    private By passwordField = By.xpath("(//input[@id='«r2»'])[1]");
    private By Login = By.xpath("(//button[normalize-space()='LOGIN'])[1]");
    private By ForgotPassword =By.xpath("//a[text()='Forgot Password']");
    private By ClickDevice =By.xpath("(//a[@aria-label='Devices'])[1]");
    private By ClickOnDeviceInDevice =By.xpath("(//a[contains(text(),'Devices')])[1]");
//GIS
    private By ClickOnGIS=By.xpath("//a[@aria-label='GIS']//div[@class='MuiListItemIcon-root css-1l38lzp']//*[name()='svg']");
    private By ClickOnDeviceReview=By.xpath("(//a[normalize-space()='Device Overview'])[1]");
private By ClickOnConcentrator=By.xpath("(//div[contains(text(),'Concentrator')])[1]");
private By ClickOnGateway =By.xpath("(//div[contains(text(),'Gateway')])[1]");





    // Constructor to initialize driver
    public gis(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        userField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passField.sendKeys(password);
    }

    public void clickLogin() {
        WebElement loginclick = wait.until(ExpectedConditions.visibilityOfElementLocated(Login));
        loginclick.click();
    }
    public void clickOnForgotPassword() {
        WebElement FORGOTPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(ForgotPassword));
        FORGOTPASSWORD.click();
    }
    public void clickOnTheDevice() {
        WebElement CLICKDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDevice));
        CLICKDEVICE.click();
    }
    public void clickOnTheDeviceInDevice() {
        WebElement CLICKDEVICEINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnDeviceInDevice));
        CLICKDEVICEINDEVICE.click();
    }
    public void clickOnTheGIS() {
        WebElement CLICKGIS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnGIS));
        CLICKGIS.click();
    }
    public void clickOnTheDeviceReivewInGIS() {
        WebElement CLICKDEVICEREVIEWGIS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnDeviceReview));
        CLICKDEVICEREVIEWGIS.click();
    }
    public void ClickOnTheConcentrator() {
        WebElement CLICKCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnConcentrator));
        CLICKCONCENTRATOR.click();
    }
    public void ClickOnTheGateway() {
        WebElement CLICKGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnGateway));
        CLICKGATEWAY.click();
    }






















}
