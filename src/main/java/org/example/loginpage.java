package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginpage {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@id='«r1»'])[1]");
    private By passwordField = By.xpath("(//input[@id='«r2»'])[1]");
    private By Login = By.xpath("(//button[normalize-space()='LOGIN'])[1]");
    private By ForgotPassword =By.xpath("//a[text()='Forgot Password']");
private By EnterEmailForForgotpassword =By.xpath("(//input[@id='«r1»'])[1]");
private By ClickOnSubmitPassword=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickOnLanguage =By.xpath("//div[@class=\"MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-1kg9g2y\"]");
private By SelectLanguage =By.xpath("(//li[@role='option'])[2]");
private By ClickNotifications =By.xpath("(//button[@aria-label='Notifications'])[1]");
private By ClickOnSelectProject =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[1]");
private By SelectProject =By.xpath("(//li[@role='option'])[1]");
private By ClickProfile =By.xpath("//span[@aria-label='Account settings']//button[@type='button']");
private By ClickLogout =By.xpath("(//li[@role='menuitem'])[1]");
private By ClickViewSummeryAnalysis=By.xpath("(//button[normalize-space()='Summary Analysis'])[1]");
private By ClickConcentratorDetails=By.xpath("(//h2[normalize-space()='Concentrator'])[1]");
private By ClickLCU =By.xpath("(//h2[normalize-space()='LCU'])[1]");
private By ClickGateway =By.xpath("(//h2[normalize-space()='Gateway'])[1]");
private By ClickPole =By.xpath("(//h2[normalize-space()='Pole'])[1]");
private By ClickCelluarLCU =By.xpath("(//button[normalize-space()='Cellular LCU'])[1]");
private By ClickRTU =By.xpath("(//button[normalize-space()='RTU'])[1]");
private By CClickOnGateway =By.xpath("(//button[normalize-space()='Gateway'])[1]");



    // Constructor to initialize driver
    public loginpage(WebDriver driver) {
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
    public void EnterTheEmailForForgotPassword(String ENTEREmail) {
        WebElement ENTEREMAILFORGOTPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEmailForForgotpassword));
        ENTEREMAILFORGOTPASSWORD.sendKeys(ENTEREmail);
    }
    public void ClickOnSubmitForForgotPassword() {
        WebElement CLICKSUBMITFORGOTPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSubmitPassword));
        CLICKSUBMITFORGOTPASSWORD.click();
    }
    public void ClickOnTheLanguage() {
        WebElement CLICKONLANGUAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnLanguage));
        CLICKONLANGUAGE.click();
    }
    public void SelectTheLanguage() {
        WebElement SELECTLANGUAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLanguage));
        SELECTLANGUAGE.click();
    }
    public void ClickOnTheNotifications() {
        WebElement CLICKNOTIFICATIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickNotifications));
        CLICKNOTIFICATIONS.click();
    }
    public void ClickOnTheSelectProject() {
        WebElement CLICKSELECTPROJECT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSelectProject));
        CLICKSELECTPROJECT.click();
    }
    public void SelectTheProject() {
        WebElement SELECTPROJECT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectProject));
        SELECTPROJECT.click();
    }
    public void ClickOnTheProfile() {
        WebElement CLICKPROFILE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickProfile));
        CLICKPROFILE.click();
    }
    public void ClickOnTheLogout() {
        WebElement CLICKLOGOUT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLogout));
        CLICKLOGOUT.click();
    }
    public void ClickOnTheViewSummeryDetails() {
        WebElement CLICKVIEWSUMMERYDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickViewSummeryAnalysis));
        CLICKVIEWSUMMERYDETAILS.click();
    }
    public void ClickOnTheViewConcentratorDetails() {
        WebElement CLICKVIEWCONCENTRATORDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickConcentratorDetails));
        CLICKVIEWCONCENTRATORDETAILS.click();
    }
    public void ClickOnTheViewLCUDetails() {
        WebElement CLICKVIEWLCUDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLCU));
        CLICKVIEWLCUDETAILS.click();
    }
    public void ClickOnTheViewGatewayDetails() {
        WebElement CLICKVIEWGATEWAYDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGateway));
        CLICKVIEWGATEWAYDETAILS.click();
    }
    public void ClickOnTheViewPoleDetails() {
        WebElement CLICKVIEWPOLEDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPole));
        CLICKVIEWPOLEDETAILS.click();
    }
    public void ClickOnTheCellularLCUDetails() {
        WebElement CLICKLCUDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCelluarLCU));
        CLICKLCUDETAILS.click();
    }
    public void ClickOnTheRTUDetails() {
        WebElement CLICKRTUDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRTU));
        CLICKRTUDETAILS.click();
    }
    public void CClickOnTheGatewayDetails() {
        WebElement CLICKGATEWAYDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(CClickOnGateway));
        CLICKGATEWAYDETAILS.click();
    }
























}
