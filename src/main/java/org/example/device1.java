package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class device1 {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@id='«r1»'])[1]");
    private By passwordField = By.xpath("(//input[@id='«r2»'])[1]");
    private By Login = By.xpath("(//button[normalize-space()='LOGIN'])[1]");
    private By ForgotPassword =By.xpath("//a[text()='Forgot Password']");
    private By ClickDevice =By.xpath("(//a[@aria-label='Devices'])[1]");
    private By ClickOnDeviceInDevice =By.xpath("(//a[contains(text(),'Devices')])[1]");
    //Gateway
    private By ClickGateway =By.xpath("//div[@class='MuiBox-root css-o54tox']//div[1]//div[1]//div[1]//div[1]//div[1]//button[3]");
private By ClickAddGateway =By.xpath("(//button[normalize-space()='Add'])[1]");
private By ClickDeviceModelInAddGateway =By.xpath("//*[@id=\"add-gateway-form\"]/div/div[3]/div/div");
private By SelectDeviceModelInAddGateway=By.xpath("(//li[normalize-space()='GTW11'])[1]");
private By EnterTheNameInAddGateway =By.xpath("//input[@name=\"deviceName\"]");
private By EnterTheUIDInAddGateway =By.xpath("//input[@name=\"uid\"]");
private By ClickOnSubmitInAddGateway =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickStatusInAddGateway =By.xpath("//*[@id=\"add-gateway-form\"]/div/div[14]/div/div");
private By SelectStatusInAddGateway =By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickEditTheGateway =By.xpath("(//button[@aria-label='expand row'])[1]");
    private By ClickSearchTheDeviceInGateway=By.xpath("(//input[@placeholder='Device UID/Name'])[1]");
    private By EnterDeviceNameInSearchGateway =By.xpath("//input[@placeholder='Device UID/Name']");
//Filter Gateway
private By ClickStatusOfGateway =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
private By SelectStatusOfGateway=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
    private By ClickSelectDeviceModelOfGateway=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[3]");
    private By SelectDeviceModelInGateway=By.xpath("(//li[normalize-space()='RTU 4512'])[1]");
   private By ClickSideInGateway=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
    private By SelectSideInGateway=By.xpath("(//li[normalize-space()='East'])[1]");
    private By ClickResetInGateway =By.xpath("(//button[normalize-space()='Reset'])[1]");
    private By SelectDeviceForDeleteGateway =By.xpath("//tbody/tr[1]/td[1]/span[1]");
    private By ClickOnDeleteGateway =By.xpath("(//button[normalize-space()='Delete'])[1]");
    private By ClickSubmitDeleteTheGateway=By.xpath("(//button[normalize-space()='Submit'])[1]");
//Whether Station
    private By ClickWhetherStation=By.xpath("//div[@class='MuiBox-root css-o54tox']//div[1]//div[1]//div[1]//div[1]//div[1]//button[4]");
private By ClickAddWhetherStation =By.xpath("(//button[normalize-space()='Add'])[1]");
private By ClickAddDeviceModelInWhetherStation =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[1]");
private By SelectDeviceModelInWhetherStation =By.xpath("(//li[normalize-space()='WSMDU'])[1]");
private By EnterNameInWhetherStation =By.xpath("//input[@name='deviceName']");
private By EnterUIDInWhetherStation=By.xpath("//input[@name='sensorUid']");
private By EnterSensorAddressInWhetherStaion=By.xpath("//input[@name='transducerAddr']");
private By ClickTypeInWhetherStation =By.xpath("//*[@id=\"add-weather-form\"]/div/div[8]/div/div");
private By SelectTypeInWhetherStation =By.xpath("(//li[normalize-space()='7 Element Sensor'])[1]");
private By ClickStatusInWhetherStation=By.xpath("//*[@id=\"add-weather-form\"]/div/div[15]/div/div");
private By SelectStatusInWhetherStation =By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickSubmitInAddWhetherStation =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickEditTheWhetherStation =By.xpath("(//button[@aria-label='Edit'])[1]");
//DELETE WHETHER STATION
    private By SelectDeviceForDeleteWhetherStation =By.xpath("//tbody/tr[1]/td[1]/span[1]");
    private By ClickDeleteInWhetherStation =By.xpath("(//button[normalize-space()='Delete'])[1]");
    private By ClickSubmitDeleteWhetherStation=By.xpath("(//button[normalize-space()='Submit'])[1]");
    //WHETHERSTATIONFILTER
    private By ClickStatusOfWhetherStation =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
    private By SelectStatusOfWhetherStation=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
    private By ClickSelectDeviceModelOfWhetherStation=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[3]");
    private By SSelectDeviceModelInWhetherStation=By.xpath("(//li[normalize-space()='RTU 4512'])[1]");
    private By ClickRegionInWhetherStation=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
    private By SelectRegionInWhetherStation=By.xpath("(//li[@role='option'])[1]");
    private By ClickSideInWhetherStation=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[5]");
    private By SelectSideInWhetherStation=By.xpath("(//li[normalize-space()='East'])[1]");
    private By ClickResetInWhetherStation =By.xpath("(//button[normalize-space()='Reset'])[1]");
//power cabinet
private By ClickPowerCabinet =By.xpath("//body/div[@id='root']/div[@class='MuiBox-root css-s92abg']/div[@class='MuiBox-root css-hvjlj4']/main[@class='MuiBox-root css-hrrmrn']/div[@class='MuiBox-root css-10klw3m']/div[@class='MuiGrid-root MuiGrid-container MuiGrid-direction-xs-row MuiGrid-spacing-xs-2 css-ea039o']/div[@class='MuiGrid-root MuiGrid-direction-xs-row MuiGrid-grid-xs-12 MuiGrid-grid-md-2 flex flex-col gap-3.5 css-ld30a7']/div[@class='device-grid p-2.5 bg-white']/div[@class='MuiBox-root css-o54tox']/div[2]/div[1]/div[1]/div[1]/div[1]/button[1]/div[1]");
private By ClickAddPowerCabinet =By.xpath("(//button[normalize-space()='Add'])[1]");
private By ClickDeviceModelInAddPowerCabinet =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[1]");
private By SelectDeviceModelInAddPowerCabinet =By.xpath("(//li[@role='option'])[1]");
private By EnterNameOfAddPowerCabinet =By.xpath("(//input[@id='«r37»'])[1]");
private By EnterIDOfAddPowerCabinet =By.xpath("(//input[@id='«r38»'])[1]");
private By ClickStatusOfAddPowerCabinet =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[5]");
private By SelectStatusOfAddPowerCabinet=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickSubmitAddPowerCabinet =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickEditPowerCabinet =By.xpath("(//button[@aria-label='expand row'])[1]");
private By ClickSearchInPowerCabinet =By.xpath("(//input[@placeholder='Name'])[1]");
private By EnterDeviceInSearchPowerCabinet =By.xpath("//input[@placeholder='Name']");
//Delete Device In PowerCabinet
    private By SelectDeviceForDeletePowerCabinet =By.xpath("//tbody/tr[1]/td[1]/span[1]");
    private By ClickDeleteInPowerCabinet =By.xpath("(//button[normalize-space()='Delete'])[1]");
    private By ClickSubmitDeletePowerCabinet =By.xpath("(//button[normalize-space()='Submit'])[1]");
    //PowerCabineet FILTER
    private By ClickStatusOfPowerCabinet =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
    private By SelectStatusOfPowerCabinet=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
    private By ClickSelectDeviceModelOfPowerCabinet=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[3]");
    private By SSelectDeviceModelInPowerCabinet=By.xpath("(//li[@role='option'])[1]");
    private By ClickRegionInPowerCabinet=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
    private By SelectRegionInPowerCabinet=By.xpath("(//li[@role='option'])[1]");
    private By ClickSideInPowerCabinet=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[5]");
    private By SelectSideInPowerCabinet=By.xpath("(//li[normalize-space()='East'])[1]");
    private By ClickResetInPowerCabinet =By.xpath("(//button[normalize-space()='Reset'])[1]");
//Switch and Detection
    private By ClickSwitchandDetection =By.xpath("//div[contains(text(),'Switch & Detection')]");
    private By ClickAddSwitchandDetetction =By.xpath("(//button[normalize-space()='Add'])[1]");
    private By EnterNameOfAddSwitchandDetection =By.xpath("//input[@name='deviceName']");
    private By EnterIDOfAddSwitchDetection =By.xpath("//input[@name='deviceCode']");
private By EnterLocationOfAddSwitchandDetection =By.xpath("//input[@name='kadd']");
private By ClickStatusOfAddSwitchandDetection=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[2]");
private By SelectStatusAddSwitchandDetection =By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickSubmitInAddSwitchandDetection =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickEditSwitchandDetection =By.xpath("(//button[@aria-label='expand row'])[1]");
private By ClearTheIDInSwitchandDetection =By.xpath("//input[@id='«r34»']");
private By AgainEnterIDSwitchandDetection =By.xpath("(//input[@id='«r34»'])[1]");






    // Constructor to initialize driver
    public device1(WebDriver driver) {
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
    public void clickOnTheGateway() {
        WebElement CLICKGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGateway));
        CLICKGATEWAY.click();
    }
    public void clickOnTheAddGateway() {
        WebElement CLICKADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddGateway));
        CLICKADDGATEWAY.click();
    }
    public void ClickOnTheDeviceModelInAddGateway() {
        WebElement CLICKDEVICEMODELINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeviceModelInAddGateway));
        CLICKDEVICEMODELINADDGATEWAY.click();
    }
    public void SelectTheDeviceModelInAddGateway() {
        WebElement SELECTDEVICEMODELINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInAddGateway));
        SELECTDEVICEMODELINADDGATEWAY.click();
    }
    public void EnterTheNameOnTheInAddGateway(String ENameGatway) {
        WebElement ENTERNAMEINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTheNameInAddGateway));
        ENTERNAMEINADDGATEWAY.sendKeys(ENameGatway);
    }
    public void ClearEnterTheNameOnTheInAddGateway() {
        WebElement ENTERNAMEINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTheNameInAddGateway));
        ENTERNAMEINADDGATEWAY.clear();
    }
    public void EnterTheUIDOnTheInAddGateway(String EUIDGatway) {
        WebElement ENTERUIDINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTheUIDInAddGateway));
        ENTERUIDINADDGATEWAY.sendKeys(EUIDGatway);
    }
    public void ClickSubmitOnTheInAddGateway() {
        WebElement CLICKSUBMITINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSubmitInAddGateway));
        CLICKSUBMITINADDGATEWAY.click();
    }
    public void ClickOnTheStatusInAddGateway() {
        WebElement CLICKSTATUSINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusInAddGateway));
        CLICKSTATUSINADDGATEWAY.click();
    }
    public void SelectTheStatusInAddGateway() {
        WebElement SELECTSTATUSINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusInAddGateway));
        SELECTSTATUSINADDGATEWAY.click();
    }
    public void ClickEditTheInAddGateway() {
        WebElement EDITINADDGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTheGateway));
        EDITINADDGATEWAY.click();
    }
    public void ClickOnTheSearchDeviceTheGatewayInDevice() {
        WebElement CLICKONSEARCHCGATEWAYINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchTheDeviceInGateway));
        CLICKONSEARCHCGATEWAYINDEVICE.click();
    }
    public void EnterDeviceNameSearchDeviceTheGatewayInDevice(String EDInSearchGateway) {
        WebElement ENTERDEVICENAMESEARCHGATEWAYINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDeviceNameInSearchGateway));
        ENTERDEVICENAMESEARCHGATEWAYINDEVICE.sendKeys(EDInSearchGateway);
    }
    public void ClickOnTheStatusOfTheGateway() {
        WebElement CLICKONSTATUSOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfGateway));
        CLICKONSTATUSOFGATEWAY.click();
    }
    public void SelectOnTheStatusOfTheGateway() {
        WebElement SELECTONSTATUSOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfGateway));
        SELECTONSTATUSOFGATEWAY.click();
    }
    public void ClickOnTheDeviceModelOfTheGateway() {
        WebElement CLICKONSDEVICEMODELOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectDeviceModelOfGateway));
        CLICKONSDEVICEMODELOFGATEWAY.click();
    }
    public void SelectOnTheDeviceModelOfTheGateway() {
        WebElement SELECTONDEVICEMODELOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInGateway));
        SELECTONDEVICEMODELOFGATEWAY.click();
    }
    public void ClickOnTheSideOfTheGateway() {
        WebElement CLICKONSIDEOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSideInGateway));
        CLICKONSIDEOFGATEWAY.click();
    }
    public void SelectOnTheSideOfTheGateway() {
        WebElement SELECTONSIDEOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSideInGateway));
        SELECTONSIDEOFGATEWAY.click();
    }
    public void ClickOnTheResetOfTheGateway() {
        WebElement CLICKONRESETOFGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetInGateway));
        CLICKONRESETOFGATEWAY.click();
    }
    public void SelectTheDeviceForDeleteInGateway() {
        WebElement SELECTDEVICEDELETEINGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceForDeleteGateway));
        SELECTDEVICEDELETEINGATEWAY.click();
    }
    public void ClickOnTheDeleteInGateway() {
        WebElement CLICKONDELETEINGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnDeleteGateway));
        CLICKONDELETEINGATEWAY.click();
    }
    public void ClickOnTheSubmitDeleteTheGateway() {
        WebElement CLICKSUBMITDELETETHEGATEWAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDeleteTheGateway));
        CLICKSUBMITDELETETHEGATEWAY.click();
    }
    public void ClickOnTheWhetherStationInDevice() {
        WebElement CLICKWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickWhetherStation));
        CLICKWHETHERSTATION.click();
    }
    public void ClickOnTheAddWhetherStationInDevice() {
        WebElement CLICKADDWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddWhetherStation));
        CLICKADDWHETHERSTATION.click();
    }
    public void ClickOnTheAddDeviceModelInWhetherStationInDevice() {
        WebElement CLICKADDDEVICEMODELINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddDeviceModelInWhetherStation));
        CLICKADDDEVICEMODELINWHETHERSTATION.click();
    }
    public void SelectTheAddDeviceModelInWhetherStationInDevice() {
        WebElement SELECTADDDEVICEMODELINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInWhetherStation));
        SELECTADDDEVICEMODELINWHETHERSTATION.click();
    }
    public void EnterTheNameInWhetherStation(String ENameWhSta) {
        WebElement ENTERNAMEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameInWhetherStation));
        ENTERNAMEINWHETHERSTATION.sendKeys(ENameWhSta);
    }
    public void ClearEnterTheNameInWhetherStation() {
        WebElement ENTERNAMEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameInWhetherStation));
        ENTERNAMEINWHETHERSTATION.clear();
    }
    public void EnterTheUIDInWhetherStation(String EUIDWhSta) {
        WebElement ENTERUIDINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUIDInWhetherStation));
        ENTERUIDINWHETHERSTATION.sendKeys(EUIDWhSta);
    }
    public void EnterTheSensorAddressInWhetherStation(String ESeAddWhSta) {
        WebElement ENTERSENSORADDRESSINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterSensorAddressInWhetherStaion));
        ENTERSENSORADDRESSINWHETHERSTATION.sendKeys(ESeAddWhSta);
    }
    public void ClickOnTypeInWhetherStation() {
        WebElement CLICKONTYPEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTypeInWhetherStation));
        CLICKONTYPEINWHETHERSTATION.click();
    }
    public void SelectOnTypeInWhetherStation() {
        WebElement SELECTONTYPEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTypeInWhetherStation));
        SELECTONTYPEINWHETHERSTATION.click();
    }
    public void ClickOnStatusInWhetherStation() {
        WebElement CLICKONSTATUSINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusInWhetherStation));
        CLICKONSTATUSINWHETHERSTATION.click();
    }
    public void SelectOnStatusInWhetherStation() {
        WebElement SELECTSTATUSINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusInWhetherStation));
        SELECTSTATUSINWHETHERSTATION.click();
    }
    public void ClickSubmitInWhetherStation() {
        WebElement CLICKSUBMITINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInAddWhetherStation));
        CLICKSUBMITINWHETHERSTATION.click();
    }
    public void ClickEditInWhetherStation() {
        WebElement CLICKEDITINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTheWhetherStation));
        CLICKEDITINWHETHERSTATION.click();
    }
    public void SelectTheDeviceForTheDeleteWhetherStation() {
        WebElement SELECTDEVICEFORDELETEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceForDeleteWhetherStation));
        SELECTDEVICEFORDELETEINWHETHERSTATION.click();
    }
    public void ClickOnTheDeleteWhetherStation() {
        WebElement CLICKONTHEDELETEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInWhetherStation));
        CLICKONTHEDELETEINWHETHERSTATION.click();
    }
    public void ClickOnTheSubmitDeleteWhetherStation() {
        WebElement CLICKONTHESUBMITDELETEINWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDeleteWhetherStation));
        CLICKONTHESUBMITDELETEINWHETHERSTATION.click();
    }
    public void ClickOnTheStatusOfTheWhetherStation() {
        WebElement CLICKONSTATUSOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfWhetherStation));
        CLICKONSTATUSOFWHETHERSTATION.click();
    }
    public void SelectOnTheStatusOfTheWhetherStation() {
        WebElement SELECTONSTATUSOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfWhetherStation));
        SELECTONSTATUSOFWHETHERSTATION.click();
    }
    public void ClickOnTheDeviceModelOfTheWhetherStation() {
        WebElement CLICKONSDEVICEMODELOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectDeviceModelOfWhetherStation));
        CLICKONSDEVICEMODELOFWHETHERSTATION.click();
    }
    public void SelectOnTheDeviceModelOfTheWhetherStation() {
        WebElement SELECTONDEVICEMODELOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInWhetherStation));
        SELECTONDEVICEMODELOFWHETHERSTATION.click();
    }
    public void ClickOnTheRegionOfTheWhetherStation() {
        WebElement CLICKONREGIONOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRegionInWhetherStation));
        CLICKONREGIONOFWHETHERSTATION.click();
    }
    public void SelectOnTheRegionOfTheWhetherStation() {
        WebElement SELECTONREGIONOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRegionInWhetherStation));
        SELECTONREGIONOFWHETHERSTATION.click();
    }
    public void ClickOnTheSideOfTheWhetherStation() {
        WebElement CLICKONSIDEOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSideInWhetherStation));
        CLICKONSIDEOFWHETHERSTATION.click();
    }
    public void SelectOnTheSideOfTheWhetherStation() {
        WebElement SELECTONSIDEOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSideInWhetherStation));
        SELECTONSIDEOFWHETHERSTATION.click();
    }
    public void ClickOnTheResetOfTheWhetherStation() {
        WebElement CLICKONRESETOFWHETHERSTATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetInWhetherStation));
        CLICKONRESETOFWHETHERSTATION.click();
    }
    public void ClickOnThepowercabinetInDevice() {
        WebElement CLICKONPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPowerCabinet));
        CLICKONPOWERCABINET.click();
    }
    public void ClickOnTheAddpowercabinetInDevice() {
        WebElement CLICKONADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddPowerCabinet));
        CLICKONADDPOWERCABINET.click();
    }
    public void ClickOnTheDeviceModelInAddpowercabinet() {
        WebElement CLICKONDEVICEMODELADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeviceModelInAddPowerCabinet));
        CLICKONDEVICEMODELADDPOWERCABINET.click();
    }
    public void SelectTheDeviceModelInAddpowercabinet() {
        WebElement SELECTDEVICEMODELADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInAddPowerCabinet));
        SELECTDEVICEMODELADDPOWERCABINET.click();
    }
    public void EnterTheNameInAddpowercabinet(String ENPowerCabinet) {
        WebElement ENTERNAMEADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfAddPowerCabinet));
        ENTERNAMEADDPOWERCABINET.sendKeys(ENPowerCabinet);
    }
    public void ClearEnterTheNameInAddpowercabinet() {
        WebElement ENTERNAMEADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfAddPowerCabinet));
        ENTERNAMEADDPOWERCABINET.clear();
    }

    public void EnterTheIDInAddpowercabinet(String EIDPowerCabinet) {
        WebElement ENTERIDADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterIDOfAddPowerCabinet));
        ENTERIDADDPOWERCABINET.sendKeys(EIDPowerCabinet);
    }
    public void ClickOnTheStatusInAddpowercabinet() {
        WebElement CLICKONSTATUSADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfAddPowerCabinet));
        CLICKONSTATUSADDPOWERCABINET.click();
    }
    public void SelectTheStatusInAddpowercabinet() {
        WebElement SELECTSTATUSADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfAddPowerCabinet));
        SELECTSTATUSADDPOWERCABINET.click();
    }
    public void ClickOnSubmitInAddpowercabinet() {
        WebElement CLICKONSUBMITADDPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitAddPowerCabinet));
        CLICKONSUBMITADDPOWERCABINET.click();
    }
    public void ClickOnEditInpowercabinet() {
        WebElement CLICKEDITPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditPowerCabinet));
CLICKEDITPOWERCABINET.click();
    }
    public void ClickOnSearchInpowercabinet() {
        WebElement CLICKSEARCHPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchInPowerCabinet));
        CLICKSEARCHPOWERCABINET.click();
    }
    public void EnterDeviceNameSearchInpowercabinet(String ENSearch) {
        WebElement ENTERNAMESEARCHPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDeviceInSearchPowerCabinet));
        ENTERNAMESEARCHPOWERCABINET.sendKeys(ENSearch);
    }
public void SelectDeviceInDeletepowercabinet() {
    WebElement SELECTDEVICEDELETEPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceForDeletePowerCabinet));
    SELECTDEVICEDELETEPOWERCABINET.click();
}
    public void ClickOnInDeletepowercabinet() {
        WebElement CLICKDELETEPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInPowerCabinet));
        CLICKDELETEPOWERCABINET.click();
    }
    public void ClickOnSubmitInDeletepowercabinet() {
        WebElement CLICKSUBMITDELETEPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDeletePowerCabinet));
        CLICKSUBMITDELETEPOWERCABINET.click();
    }
    public void ClickOnTheStatusOfThePowerCabinet() {
        WebElement CLICKONSTATUSOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfPowerCabinet));
        CLICKONSTATUSOFPOWERCABINET.click();
    }
    public void SelectOnTheStatusOfThePowerCabinet() {
        WebElement SELECTONSTATUSOFWHETHEPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfPowerCabinet));
        SELECTONSTATUSOFWHETHEPOWERCABINET.click();
    }
    public void ClickOnTheDeviceModelOfThePowerCabinet() {
        WebElement CLICKONSDEVICEMODELOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectDeviceModelOfPowerCabinet));
        CLICKONSDEVICEMODELOFPOWERCABINET.click();
    }
    public void SelectOnTheDeviceModelOfThePowerCabinet() {
        WebElement SELECTONDEVICEMODELOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SSelectDeviceModelInPowerCabinet));
        SELECTONDEVICEMODELOFPOWERCABINET.click();
    }
    public void ClickOnTheRegionOfThePowerCabinet() {
        WebElement CLICKONREGIONOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRegionInPowerCabinet));
        CLICKONREGIONOFPOWERCABINET.click();
    }
    public void SelectOnTheRegionOfThePowerCabinet() {
        WebElement SELECTONREGIONOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRegionInPowerCabinet));
        SELECTONREGIONOFPOWERCABINET.click();
    }
    public void ClickOnTheSideOfThePowerCabinet() {
        WebElement CLICKONSIDEOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSideInPowerCabinet));
        CLICKONSIDEOFPOWERCABINET.click();
    }
    public void SelectOnTheSideOfThePowerCabinet() {
        WebElement SELECTONSIDEOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSideInPowerCabinet));
        SELECTONSIDEOFPOWERCABINET.click();
    }
    public void ClickOnTheResetOfThePowerCabinet() {
        WebElement CLICKONRESETOFPOWERCABINET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetInPowerCabinet));
        CLICKONRESETOFPOWERCABINET.click();
    }
    public void ClickOnTheSwitchandDetection() {
        WebElement CLICKSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSwitchandDetection));
        CLICKSWITCHANDDETECTION.click();
    }
    public void ClickOnTheAddSwitchandDetection() {
        WebElement CLICKADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSwitchandDetetction));
        CLICKADDSWITCHANDDETECTION.click();
    }
    public void EnterTheNameOfAddSwitchandDetection(String ENSwitchD) {
        WebElement ENTERNAMEADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfAddSwitchandDetection));
        ENTERNAMEADDSWITCHANDDETECTION.sendKeys(ENSwitchD);
    }

    public void EnterTheIDOfAddSwitchandDetection(String EIDSwitchD) {
        WebElement ENTERIDADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterIDOfAddSwitchDetection));
        ENTERIDADDSWITCHANDDETECTION.sendKeys(EIDSwitchD);
    }
    public void ClearEnterTheIDOfAddSwitchandDetection() {
        WebElement ENTERIDADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClearTheIDInSwitchandDetection));
        ENTERIDADDSWITCHANDDETECTION.clear();
    }

    public void AgainEnterTheIDOfAddSwitchandDetection(String AEIDSwitchD) {
        WebElement AGAINENTERIDADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainEnterIDSwitchandDetection));
        AGAINENTERIDADDSWITCHANDDETECTION.sendKeys(AEIDSwitchD);
    }
    public void EnterTheLocationOfAddSwitchandDetection(String ELOSwitchD) {
        WebElement ENTERLOCATIONADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLocationOfAddSwitchandDetection));
        ENTERLOCATIONADDSWITCHANDDETECTION.sendKeys(ELOSwitchD);
    }
    public void ClickOnTheStatusAddSwitchandDetection() {
        WebElement CLICKSTATUSADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfAddSwitchandDetection));
        CLICKSTATUSADDSWITCHANDDETECTION.click();
    }
    public void SelectTheStatusAddSwitchandDetection() {
        WebElement SELECTSTATUSADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusAddSwitchandDetection));
        SELECTSTATUSADDSWITCHANDDETECTION.click();
    }
    public void ClickOnTheSubmitAddSwitchandDetection() {
        WebElement CLICKSUBMITADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInAddSwitchandDetection));
        CLICKSUBMITADDSWITCHANDDETECTION.click();
    }
    public void ClickOnTheEditAddSwitchandDetection() {
        WebElement CLICKEDITADDSWITCHANDDETECTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditSwitchandDetection));
        CLICKEDITADDSWITCHANDDETECTION.click();
    }



















}
