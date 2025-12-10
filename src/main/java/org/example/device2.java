package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class device2 {

    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@id='«r1»'])[1]");
    private By passwordField = By.xpath("(//input[@id='«r2»'])[1]");
    private By Login = By.xpath("(//button[normalize-space()='LOGIN'])[1]");
    private By ForgotPassword =By.xpath("//a[text()='Forgot Password']");
    private By ClickDevice =By.xpath("(//a[@aria-label='Devices'])[1]");
    private By ClickOnDeviceInDevice =By.xpath("(//a[contains(text(),'Devices')])[1]");
//Lamp Post
 private By ClickLampPost =By.xpath("//div[contains(text(),'Lamp Post')]");
private By ClickAddLampPost =By.xpath("(//button[normalize-space()='Add'])[1]");
private By ClickDeviceModelInLampPost =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[1]");
private By SelectDeviceModelInLampPost=By.xpath("(//li[normalize-space()='IRONPOLE20'])[1]");
private By EnterNameOfLampPost =By.xpath("//input[@name='deviceName']");
private By EnterPoleNoInLampPost=By.xpath("//input[@name='deviceCode']");
private By ClickOnStatusOfLampPost =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[5]");
private By SelectStatusOfLampPost=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickSubmitInAddLampPost =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickSelectLampInAddLampPost =By.xpath("//*[@id=\"add-pole-form\"]/div/div[14]/div/div[1]/div/div[1]/div");
private By SelectLampInLampPost=By.xpath("(//li[normalize-space()='PHILPSK23'])[1]");
private By EnterLampPoleName =By.xpath("(//input[@class='MuiInputBase-input MuiOutlinedInput-input css-1pk1fka'])[6]");
private By ClickEditLampPost=By.xpath("(//button[@aria-label='expand row'])[1]");
    private By ClickSearchInLampPost =By.xpath("(//input[@placeholder='Name'])[1]");
    private By EnterDeviceInSearchLampPost =By.xpath("//input[@placeholder='Name']");
    //Delete Device In LampPost
    private By SelectDeviceForDeleteLampPost =By.xpath("//tbody/tr[1]/td[1]/span[1]");
    private By ClickDeleteInLampPost =By.xpath("(//button[normalize-space()='Delete'])[1]");
    private By ClickSubmitDeleteLampPost =By.xpath("(//button[normalize-space()='Submit'])[1]");
    //PowerCabineet FILTER
    private By ClickStatusOfLampPost =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
    private By SSelectStatusOfLampPost=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
    private By ClickSelectDeviceModelOfLampPost=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[3]");
    private By SSelectDeviceModelInLampPost=By.xpath("(//li[@role='option'])[1]");
    private By ClickRegionInLampPost=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
    private By SelectRegionInLampPost=By.xpath("(//li[@role='option'])[1]");
    private By ClickSideInLampPost=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[5]");
    private By SelectSideInLampPost=By.xpath("(//li[normalize-space()='East'])[1]");
    private By ClickResetInLampPost =By.xpath("(//button[normalize-space()='Reset'])[1]");
//Lamp Laterns
    private By ClickLampandLaterns =By.xpath("(//div[contains(text(),'Lamps & Lanterns')])[1]");
private By ClearNameInLampandLaterns=By.xpath("//input[@id='«r32»']");
private By AgainEnterNmaeInLampandLaterns =By.xpath("(//input[@id='«r32»'])[1]");
private By ClickSubmitInLampandLaterns=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickLCUBondInLampandLaterns=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
private By SelectLCUBondInLampandLaterns=By.xpath("(//li[normalize-space()='Yes'])[1]");





    // Constructor to initialize driver
    public device2(WebDriver driver) {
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
    public void clickOnTheLampPostInDevice() {
        WebElement CLICKLAMPPOSTINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLampPost));
        CLICKLAMPPOSTINDEVICE.click();
    }
    public void clickOnTheAddLampPostInDevice() {
        WebElement CLICKADDLAMPPOSTINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddLampPost));
        CLICKADDLAMPPOSTINDEVICE.click();
    }
    public void ClickOnTheDeviceModelInAddLampPostInDevice() {
        WebElement CLICKDEVICEMODELADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeviceModelInLampPost));
        CLICKDEVICEMODELADDLAMPPOST.click();
    }
    public void SelectOnTheDeviceModelInAddLampPostInDevice() {
        WebElement SELECTDEVICEMODELADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInLampPost));
        SELECTDEVICEMODELADDLAMPPOST.click();
    }
    public void EnterTheNameInAddLampPostInDevice(String EnLampPost) {
        WebElement ENTERNAMEINADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfLampPost));
        ENTERNAMEINADDLAMPPOST.sendKeys(EnLampPost);
    }
    public void EnterThePoleNoInAddLampPostInDevice(String EPoleNLampPost) {
        WebElement ENTERPOLENOINADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterPoleNoInLampPost));
        ENTERPOLENOINADDLAMPPOST.sendKeys(EPoleNLampPost);
    }
    public void ClearEnterThePoleNoInAddLampPostInDevice() {
        WebElement CLEARENTERPOLENOINADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterPoleNoInLampPost));
        CLEARENTERPOLENOINADDLAMPPOST.clear();
    }
    public void ClickOnTheStatusInAddLampPostInDevice() {
        WebElement CLICKSATATUSADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatusOfLampPost));
        CLICKSATATUSADDLAMPPOST.click();
    }
    public void SelectTheStatusInAddLampPostInDevice() {
        WebElement SELECTSATAUSADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfLampPost));
        SELECTSATAUSADDLAMPPOST.click();
    }
    public void ClickSubmitInAddLampPostInDevice() {
        WebElement CLICKSUBMITADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInAddLampPost));
        CLICKSUBMITADDLAMPPOST.click();
    }
    public void ClickOnTheLampInAddLampPostInDevice() {
        WebElement CLICKLAMPADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectLampInAddLampPost));
        CLICKLAMPADDLAMPPOST.click();
    }
    public void SelectTheLampInAddLampPostInDevice() {
        WebElement SELECTLAMPADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLampInLampPost));
        SELECTLAMPADDLAMPPOST.click();
    }
    public void EnterTheLampPoleNameInAddLampPostInDevice(String LampPole) {
        WebElement ENTERLAMPPOLENAMEADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLampPoleName));
        ENTERLAMPPOLENAMEADDLAMPPOST.sendKeys(LampPole);
    }
    public void ClickOnTheEditLampInAddLampPostInDevice() {
        WebElement CLICKEDITLAMPADDLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditLampPost));
        CLICKEDITLAMPADDLAMPPOST.click();
    }


    public void ClickOnSearchInLampPost() {
        WebElement CLICKSEARCHLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchInLampPost));
        CLICKSEARCHLAMPPOST.click();
    }
    public void EnterDeviceNameSearchInLampPost(String ENSearch) {
        WebElement ENTERNAMESEARCHLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDeviceInSearchLampPost));
        ENTERNAMESEARCHLAMPPOST.sendKeys(ENSearch);
    }
    public void SelectDeviceInDeleteLampPost() {
        WebElement SELECTDEVICEDELETELAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceForDeleteLampPost));
        SELECTDEVICEDELETELAMPPOST.click();
    }
    public void ClickOnInDeleteLampPost() {
        WebElement CLICKDELETELAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInLampPost));
        CLICKDELETELAMPPOST.click();
    }
    public void ClickOnSubmitInDeleteLampPost() {
        WebElement CLICKSUBMITDELETELAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDeleteLampPost));
        CLICKSUBMITDELETELAMPPOST.click();
    }
    public void ClickOnTheStatusOfTheLampPost() {
        WebElement CLICKONSTATUSOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfLampPost));
        CLICKONSTATUSOFLAMPPOST.click();
    }
    public void SelectOnTheStatusOfTheLampPost() {
        WebElement SELECTONSTATUSOFWHETHELAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfLampPost));
        SELECTONSTATUSOFWHETHELAMPPOST.click();
    }
    public void ClickOnTheDeviceModelOfTheLampPost() {
        WebElement CLICKONSDEVICEMODELOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectDeviceModelOfLampPost));
        CLICKONSDEVICEMODELOFLAMPPOST.click();
    }
    public void SelectOnTheDeviceModelOfTheLampPost() {
        WebElement SELECTONDEVICEMODELOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SSelectDeviceModelInLampPost));
        SELECTONDEVICEMODELOFLAMPPOST.click();
    }
    public void ClickOnTheRegionOfTheLampPost() {
        WebElement CLICKONREGIONOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRegionInLampPost));
        CLICKONREGIONOFLAMPPOST.click();
    }
    public void SelectOnTheRegionOfTheLampPost() {
        WebElement SELECTONREGIONOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRegionInLampPost));
        SELECTONREGIONOFLAMPPOST.click();
    }
    public void ClickOnTheSideOfTheLampPost() {
        WebElement CLICKONSIDEOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSideInLampPost));
        CLICKONSIDEOFLAMPPOST.click();
    }
    public void SelectOnTheSideOfTheLampPost() {
        WebElement SELECTONSIDEOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSideInLampPost));
        SELECTONSIDEOFLAMPPOST.click();
    }
    public void ClickOnTheResetOfTheLampPost() {
        WebElement CLICKONRESETOFLAMPPOST= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetInLampPost));
        CLICKONRESETOFLAMPPOST.click();
    }
    public void ClickOnTheLampandLaternsInDevice() {
        WebElement CLICKLAMPANDLATERNS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLampandLaterns));
        CLICKLAMPANDLATERNS.click();
    }
    public void ClearNameTheLampandLaternsInDevice() {
        WebElement CLEARNAMELAMPANDLATERNS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClearNameInLampandLaterns));
        CLEARNAMELAMPANDLATERNS.clear();
    }
    public void EnterNameTheLampandLaternsInDevice(String ENLAMpL) {
        WebElement ENTERNAMELAMPANDLATERNS= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainEnterNmaeInLampandLaterns));
        ENTERNAMELAMPANDLATERNS.sendKeys(ENLAMpL);
    }
    public void ClickOnTheSubmitLampandLaternsInDevice() {
        WebElement CLICKSUBMITLAMPANDLATERNS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInLampandLaterns));
        CLICKSUBMITLAMPANDLATERNS.click();
    }
    public void ClickOnTheLCUBondInLampandLaternsInDevice() {
        WebElement CLICKLCUBONDINLAMPANDLATERNS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLCUBondInLampandLaterns));
        CLICKLCUBONDINLAMPANDLATERNS.click();
    }
    public void SelectTheLCUBondInLampandLaternsInDevice() {
        WebElement SELECTLCUBONDINLAMPANDLATERNS= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLCUBondInLampandLaterns));
        SELECTLCUBONDINLAMPANDLATERNS.click();
    }













}
