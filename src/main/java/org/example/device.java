package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class device {



    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@id='«r1»'])[1]");
    private By passwordField = By.xpath("(//input[@id='«r2»'])[1]");
    private By Login = By.xpath("(//button[normalize-space()='LOGIN'])[1]");
    private By ForgotPassword =By.xpath("//a[text()='Forgot Password']");
private By ClickDevice =By.xpath("(//a[@aria-label='Devices'])[1]");
private By ClickOnDeviceInDevice =By.xpath("(//a[contains(text(),'Devices')])[1]");
//LCU
private By AddLCU =By.xpath("(//button[normalize-space()='Add'])[1]");
private By ClickAddModelInAddLCU =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[1]");
private By SelectModelInAddLCU =By.xpath("(//li[normalize-space()='cbnjs'])[1]");
private By EnterLCUName =By.xpath("//input[@name='deviceName']");
private By EnterUIDInAddLCU =By.xpath("//input[@name='uid']");
private By ClickOnStatusInAddLCU =By.xpath("(//div[@id='mui-component-select-deviceStatus'])[1]");
private By SelectStatusInAddLCU =By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By EnterRemarkInAddLCU =By.xpath("//textarea[@name='remark']");
private By SubmitInAddLCU =By.xpath("(//button[normalize-space()='Submit'])[1]\n");
private By ClickEditLCU =By.xpath("(//button[@aria-label='Edit'])[1]");
private By ClickTurnOffLCU =By.xpath("(//button[@aria-label='Turn Off'])[1]");
private By ClickOnPower1=By.xpath("(//img[@alt='Power'])[2]");
private By ClickOnPower2 =By.xpath("(//button[@class='MuiButtonBase-root MuiButton-root MuiButton-text MuiButton-textPrimary MuiButton-sizeMedium MuiButton-textSizeMedium MuiButton-colorPrimary MuiButton-root MuiButton-text MuiButton-textPrimary MuiButton-sizeMedium MuiButton-textSizeMedium MuiButton-colorPrimary css-yyhcma'])[1]");
private By ClickSelectLCUForDelete=By.xpath("(//span[@class='MuiButtonBase-root MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium PrivateSwitchBase-root MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium css-d771x4'])[2]");
private By ClickDeleteTheLCU=By.xpath("(//button[normalize-space()='Delete'])[1]");
private By ClickSubmitDeleteLCU =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickOnSelectStatusOfLCU =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
private By SelectStatusOfLCU =By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickOnSelectDeviceModelOfLCU =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[3]");
private By SelectDeviceModelOfLCU =By.xpath("(//li[normalize-space()='cbnjs'])[1]");
private By ClickOnSelectRegionOfLCU =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
private By SelectRegionOfLCU =By.xpath("(//li[@role='option'])[1]");
private By ClickOnSelectRegistrationStatusofLCU =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[5]");
private By SelectRegistrationStatusOfLCU =By.xpath("(//li[normalize-space()='registered'])[1]");
private By ClickOnSelectSideOfLCU =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[6]");
private By SelectSideOfLCU =By.xpath("(//li[normalize-space()='East'])[1]");
private By ResetTheLCUFilter =By.xpath("(//button[normalize-space()='Reset'])[1]");
private By ClickFilterofLCUColumn =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-myw333'])[1]");
private By UnselectStatusColumnINLCUFilter =By.xpath("(//span[@class='MuiButtonBase-root MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium PrivateSwitchBase-root MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium Mui-checked MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium css-d771x4'])[3]");
private By AgainClickOnDeviceForFilterColumn =By.xpath("(//div[@class='MuiBackdrop-root MuiBackdrop-invisible MuiModal-backdrop css-1lbe2ow'])[1]");
//Device Model
private By ClickDeviceModel =By.xpath("(//button[normalize-space()='Device Model'])[1]");
private By ClickAddDeviceModel =By.xpath("(//button[@type='button'][normalize-space()='Add'])[2]");
private By ClickOnTypeOfDeviceModel =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-fullWidth MuiInputBase-formControl MuiSelect-root css-1aknhtt'])[1]");
private By SelectTypeOfDeviceModel =By.xpath("(//li[normalize-space()='Concentrator'])[1]");
private By ClickProtocolForTheAddDeviceModel=By.xpath("//body/div[@role='presentation']/div[@role='presentation']/div[@role='dialog']/div[@class='MuiDialogContent-root MuiDialogContent-dividers add-model css-1pgzovc']/form[@id='device-model-form']/div[3]/div[1]");
private By SelectProtocolForTheAddDeviceModel =By.xpath("(//li[normalize-space()='RTU/FEMS'])[1]");
private By EnterDeviceModelForAddDeviceModel =By.xpath("//input[@name='deviceModelName']");
private By ClickConcentratorForAddDeviceModel =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-fullWidth MuiInputBase-formControl MuiSelect-root css-1aknhtt'])[3]");
private By SelectConcentratorForAddDeviceModel =By.xpath("(//li[normalize-space()='RTU 700'])[1]");
private By ClickSubmitForAddDeviceModel =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickEditTheDeviceModel =By.xpath("(//button[@aria-label='Edit User'])[1]");
private By AgainClickConcentratorAddDeviceModel=By.xpath("//*[@id=\"device-model-form\"]/div[5]/div");
private By AgainSelectTheConcentratorAddDeviceModel =By.xpath("//li[@role=\"option\"][1]");
private By ClickOnProjectInDeviceModel=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[7]");
private By SelectProjectInDeviceModel=By.xpath("(//li[@role='option'])[1]");
private By ClickOnDeviceTypeOfDeviceModel =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[8]");
private By SelectDeviceTypeOfDeviceModel =By.xpath("(//li[normalize-space()='LCU'])[1]");
private By ClickOnProtocolInDeviceModel =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[9]");
private By SelectProtocolInDeviceModel =By.xpath("(//li[normalize-space()='DTU/SDMP'])[1]");
private By ClickResetTheFilterOfDeviceModel =By.xpath("(//button[@type='button'][normalize-space()='Reset'])[2]");
private By ClickSearchInDeviceModel =By.xpath("(//input[@placeholder='Device Model'])[1]");
private By EnterTheNameOfDeviceModelForTheSearch=By.xpath("(//input[@placeholder='Device Model'])[1]");
private By SelectDeviceForDeleteDeviceModel =By.xpath("(//span)[59]");
private By ClickOnDeleteDeviceModel =By.xpath("(//button[@type='button'][normalize-space()='Delete'])[2]");
private By ClickSubmitDeleteTheDeviceModel =By.xpath("(//button[normalize-space()='Submit'])[1]");
//Concentrator
    private By SelectConcetratorInDevice=By.xpath("//div[@class='MuiBox-root css-o54tox']//div[1]//div[1]//div[1]//div[1]//div[1]//button[2]");
    private By AddConcentrator =By.xpath("(//button[normalize-space()='Add'])[1]");
private By EnterDeviceNameInAddConcentrator=By.xpath("//input[@name=\"deviceName\"]");
private By EnterUIDInAddConcentrator =By.xpath("//input[@name=\"uid\"]");
private By ClickAddDeviceModelInAddConcentrator=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-1semyou'])[1]");
private By SelectDeviceModelInAddConcentrator =By.xpath("(//li[normalize-space()='RTU 4512'])[1]");
private By ClickOnSubmitInAddConcentrator=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickEditTheConcentrator=By.xpath("(//button[@aria-label='expand row'])[1]");
private By ClickSearchTheDeviceInConcentrator=By.xpath("(//input[@placeholder='Device UID/Name'])[1]");
private By EnterDeviceNameInSearchConcentrator =By.xpath("//input[@placeholder='Device UID/Name']");
//CONCENTRATOR FILter
private By ClickStatusOfConcentrator =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
private By SelectStatusOfConcentrator=By.xpath("(//li[normalize-space()='Tear Down'])[1]");
private By ClickSelectDeviceModelOfConcentrator=By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/div[2]/div[2]/div[1]/div[1]/div[2]/div");
private By SelectDeviceModelInConcentrator=By.xpath("(//li[normalize-space()='RTU 4512'])[1]");
private By ClickRegionInConcentrator=By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/div[2]/div[2]/div[1]/div[1]/div[3]/div");
private By SelectRegionInConcentrator=By.xpath("(//li[@role='option'])[1]");
private By ClickSideInConcentrator=By.xpath("//*[@id=\"root\"]/div/div[3]/main/div/div/div[2]/div[2]/div[1]/div[1]/div[4]/div");
private By SelectSideInConcentrator=By.xpath("(//li[normalize-space()='East'])[1]");
private By ClickResetInConcentrator =By.xpath("(//button[normalize-space()='Reset'])[1]");
private By SelectConcentratorForDeleteConcentrator=By.xpath("//tbody/tr[1]/td[1]/span[1]");
private By ClickDeleteConcentrator =By.xpath("(//button[normalize-space()='Delete'])[1]");



    // Constructor to initialize driver
    public device(WebDriver driver) {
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
    public void clickOnTheAddLCU() {
        WebElement CLICKADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(AddLCU));
        CLICKADDLCU.click();
    }
    public void clickOnTheAddModelInAddLCU() {
        WebElement CLICKADDMODELINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddModelInAddLCU));
        CLICKADDMODELINADDLCU.click();
    }
    public void clickOnTheSelectModelInAddLCU() {
        WebElement CLICKSELECTMODELINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectModelInAddLCU));
        CLICKSELECTMODELINADDLCU.click();
    }
    public void EnterTheLCUNameInAddLCU(String EEnterLCUName) {
        WebElement ENTERLCUNAMEINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLCUName));
        ENTERLCUNAMEINADDLCU.sendKeys(EEnterLCUName);
    }
    public void EnterUIDInAddLCU(String EnterUID) {
        WebElement ENTERUIDINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUIDInAddLCU));
        ENTERUIDINADDLCU.sendKeys(EnterUID);
    }
    public void ClickStatusInAddLCU() {
        WebElement CLICKSTATUSINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatusInAddLCU));
        CLICKSTATUSINADDLCU.click();
    }
    public void SelectTheStatusInAddLCU() {
        WebElement SELECTSTATUSINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusInAddLCU));
        SELECTSTATUSINADDLCU.click();
    }
    public void EnterTheRemarkInAddLCU(String EnterRemark) {
        WebElement ENTERREMARKINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterRemarkInAddLCU));
        ENTERREMARKINADDLCU.sendKeys(EnterRemark);
    }
    public void ClickOnSubmitInAddLCU() {
        WebElement SUBMITINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitInAddLCU));
        SUBMITINADDLCU.click();
    }
    public void ClickOnTheEditLCU() {
        WebElement EDITLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditLCU));
        EDITLCU.click();
    }
    public void ClearEnterTheLCUNameInAddLCU() {
        WebElement ENTERLCUNAMEINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLCUName));
        ENTERLCUNAMEINADDLCU.clear();
    }
    public void ClickTurnOffLCUInAddLCU() {
        WebElement TURNOFFINADDLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTurnOffLCU));
        TURNOFFINADDLCU.click();
    }
    public void ClickTunrnOnThePower1InLCU() {
        WebElement TURNOFFPOWER1LCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnPower1));
        TURNOFFPOWER1LCU.click();
    }
    public void ClickTunrnOnThePower2InLCU() {
        WebElement TURNOFFPOWER2LCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnPower2));
        TURNOFFPOWER2LCU.click();
    }
    public void ClickOnTheSelectLCUForDelete() {
        WebElement SELECTLCUFORDELETE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectLCUForDelete));
        SELECTLCUFORDELETE.click();
    }
    public void ClickOnTheDeleteLCU() {
        WebElement DELETELCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteTheLCU));
        DELETELCU.click();
    }
    public void ClickOnTheDeleteSubmitLCU() {
        WebElement DELETESUBMITLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDeleteLCU));
        DELETESUBMITLCU.click();
    }
    public void ClickOnTheSelectStatusOfLCU() {
        WebElement CLICKSELECTSTATUSOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSelectStatusOfLCU));
        CLICKSELECTSTATUSOFLCU.click();
    }
    public void SelectTheStatusOfLCU() {
        WebElement SELECTTHESTATUSOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfLCU));
        SELECTTHESTATUSOFLCU.click();
    }
    public void ClickOnTheSelectDeviceModelOfLCU() {
        WebElement CLICKSELECTDEVICEMODELOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSelectDeviceModelOfLCU));
        CLICKSELECTDEVICEMODELOFLCU.click();
    }
    public void SelectTheDeviceModelOfLCU() {
        WebElement SELECTTHEDEVICEMODELOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelOfLCU));
        SELECTTHEDEVICEMODELOFLCU.click();
    }
    public void ClickOnTheSelectRegionOfLCU() {
        WebElement CLICKSELECTREGIONOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSelectRegionOfLCU));
        CLICKSELECTREGIONOFLCU.click();
    }
    public void SelectTheRegionOfLCU() {
        WebElement SELECTTHEREGIONOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRegionOfLCU));
        SELECTTHEREGIONOFLCU.click();
    }
    public void ClickOnTheSelectRegistrationStatusOfLCU() {
        WebElement CLICKSELECTREGISTARTIONSTATUSOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSelectRegistrationStatusofLCU));
        CLICKSELECTREGISTARTIONSTATUSOFLCU.click();
    }
    public void SelectTheRegistrationStatusOfLCU() {
        WebElement SELECTTHEREGISTRATIONSTATUSOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRegistrationStatusOfLCU));
        SELECTTHEREGISTRATIONSTATUSOFLCU.click();
    }
    public void ClickOnTheSelectSideOfLCU() {
        WebElement CLICKSELECTSIDEOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSelectSideOfLCU));
        CLICKSELECTSIDEOFLCU.click();
    }
    public void SelectTheSideOfLCU() {
        WebElement SELECTSIDEOFLCU= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSideOfLCU));
        SELECTSIDEOFLCU.click();
    }
    public void ClickOnTheResetTheLCUFilter() {
        WebElement RESETLCUFILTER= wait.until(ExpectedConditions.visibilityOfElementLocated(ResetTheLCUFilter));
        RESETLCUFILTER.click();
    }
    public void ClickOnTheFilterTheLCUFilter() {
        WebElement CLICKCOLUMNLCUFILTER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickFilterofLCUColumn));
        CLICKCOLUMNLCUFILTER.click();
    }
    public void ClickOnTheUnselectStatusColumnINLCUFilter() {
        WebElement UNSELECTSTATUSCOLUMNINLCUFILTER= wait.until(ExpectedConditions.visibilityOfElementLocated(UnselectStatusColumnINLCUFilter));
        UNSELECTSTATUSCOLUMNINLCUFILTER.click();
    }
    public void AgainClickOnTheDeviceForColumnINLCUFilter() {
        WebElement AGAINCLICKDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickOnDeviceForFilterColumn));
        AGAINCLICKDEVICE.click();
    }
    public void ClickOnTheDeviceModel() {
        WebElement DEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeviceModel));
        DEVICEMODEL.click();
    }
    public void ClickOnTheAddDeviceModel() {
        WebElement ADDDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddDeviceModel));
        ADDDEVICEMODEL.click();
    }
    public void ClickOnTheTypeOfDeviceModel() {
        WebElement TYPEOFDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTypeOfDeviceModel));
        TYPEOFDEVICEMODEL.click();
    }
    public void SelectTheTypeOfDeviceModel() {
        WebElement SELECTTYPEOFDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTypeOfDeviceModel));
        SELECTTYPEOFDEVICEMODEL.click();
    }
    public void CClickOnTheProtocolOfDeviceModel() {
        WebElement PROTOCOLOFDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickProtocolForTheAddDeviceModel));
        PROTOCOLOFDEVICEMODEL.click();
    }
    public void SSelectTheProtocolOfDeviceModel() {
        WebElement SELECTPROTOCOLOFDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectProtocolForTheAddDeviceModel));
        SELECTPROTOCOLOFDEVICEMODEL.click();
    }
    public void EEnterTheDeviceNameInAddDeviceModel(String EDeviceNameAddDModel) {
        WebElement ENTERDEVICENAMEINADDDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDeviceModelForAddDeviceModel));
        ENTERDEVICENAMEINADDDEVICEMODEL.sendKeys(EDeviceNameAddDModel);
    }


    public void CClickOnTheConcentratorTypeOfAddDeviceModel() {
        WebElement CONCENTRATORTYPEOFADDDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickConcentratorForAddDeviceModel));
        CONCENTRATORTYPEOFADDDEVICEMODEL.click();
    }
    public void SSelectTheConcentratorOfAddDeviceModel() {
        WebElement SELECTCONCENTRATOROFADDDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectConcentratorForAddDeviceModel));
        SELECTCONCENTRATOROFADDDEVICEMODEL.click();
    }
    public void CClickOnTheSubmitOfAddDeviceModel() {
        WebElement CLICKSUBMITOFADDDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitForAddDeviceModel));
        CLICKSUBMITOFADDDEVICEMODEL.click();
    }
    public void CClickOnTheEditDeviceModel() {
        WebElement EDITDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTheDeviceModel));
        EDITDEVICEMODEL.click();
    }
    public void AgainClickOntheConcentratorAddDeviceModel() {
        WebElement AGAINCLICKCONCENTRATORDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickConcentratorAddDeviceModel));
        AGAINCLICKCONCENTRATORDEVICEMODEL.click();
    }
    public void AgainSelecttheConcentratorAddDeviceModel() {
        WebElement AGAINSELECTCONCENTRATORDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSelectTheConcentratorAddDeviceModel));
        AGAINSELECTCONCENTRATORDEVICEMODEL.click();
    }
    public void ClickOnProjectInDeviceModel() {
        WebElement CLICKONPROJECTInDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnProjectInDeviceModel));
        CLICKONPROJECTInDEVICEMODEL.click();
    }
    public void SelectOnProjectInDeviceModel() {
        WebElement SELECTPROJECTInDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectProjectInDeviceModel));
        SELECTPROJECTInDEVICEMODEL.click();
    }
    public void ClickOnDeviceTypeInDeviceModel() {
        WebElement CLICKONDEVICEINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnDeviceTypeOfDeviceModel));
        CLICKONDEVICEINDEVICEMODEL.click();
    }
    public void SelectOnDeviceTypeInDeviceModel() {
        WebElement SELECTDEVICETYPEINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceTypeOfDeviceModel));
        SELECTDEVICETYPEINDEVICEMODEL.click();
    }
    public void ClickOnProtocolInDeviceModel() {
        WebElement CLICKONPROTOCOLINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnProtocolInDeviceModel));
        CLICKONPROTOCOLINDEVICEMODEL.click();
    }
    public void SelectOnProtocolInDeviceModel() {
        WebElement SELECTPROTOCOLINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectProtocolInDeviceModel));
        SELECTPROTOCOLINDEVICEMODEL.click();
    }
    public void ClickOnResetFilterInDeviceModel() {
        WebElement CLICKONRESETFILTERINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetTheFilterOfDeviceModel));
        CLICKONRESETFILTERINDEVICEMODEL.click();
    }
    public void ClickOnTheSearchInDeviceModel() {
        WebElement CLICKSEARCHINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchInDeviceModel));
        CLICKSEARCHINDEVICEMODEL.click();
    }
    public void EnterTheNameOnTheSearchInDeviceModel(String EnSearchDveiceModel) {
        WebElement ENTERNAMEDEVICESEARCHINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTheNameOfDeviceModelForTheSearch));
        ENTERNAMEDEVICESEARCHINDEVICEMODEL.sendKeys(EnSearchDveiceModel);
    }
    public void SelectTheDeviceForDeleteInDeviceModel() {
        WebElement SELECTDEVICEDELETEINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceForDeleteDeviceModel));
        SELECTDEVICEDELETEINDEVICEMODEL.click();
    }
    public void ClickOnTheDeleteInDeviceModel() {
        WebElement CLICKONDELETEINDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnDeleteDeviceModel));
        CLICKONDELETEINDEVICEMODEL.click();
    }
    public void ClickOnTheSubmitDeleteTheDeviceModel() {
        WebElement CLICKSUBMITDELETETHEDEVICEMODEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDeleteTheDeviceModel));
        CLICKSUBMITDELETETHEDEVICEMODEL.click();
    }
    public void SelectTheConcentratorInDevice() {
        WebElement SELECTCONCENTRATORINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectConcetratorInDevice));
        SELECTCONCENTRATORINDEVICE.click();
    }
    public void ClickOnTheAddTheConcentratorInDevice() {
        WebElement CLICKADDCONCENTRATORINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(AddConcentrator));
        CLICKADDCONCENTRATORINDEVICE.click();
    }
    public void EnterTheDeviceNameInAddConcentrator(String EDeviceAddC) {
        WebElement ENTERDEVICENAMEADDCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDeviceNameInAddConcentrator));
        ENTERDEVICENAMEADDCONCENTRATOR.sendKeys(EDeviceAddC);
    }
    public void EnterTheUIDInAddConcentrator(String EUID) {
        WebElement ENTERUIDADDCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUIDInAddConcentrator));
        ENTERUIDADDCONCENTRATOR.sendKeys(EUID);
    }
    public void ClearTheEnterTheUIDInAddConcentrator() {
        WebElement ENTERUIDADDCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUIDInAddConcentrator));
        ENTERUIDADDCONCENTRATOR.clear();
    }

    public void ClickOnTheAddDeviceModelInConcentrator() {
        WebElement CLICKADDDEVICEMODELCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddDeviceModelInAddConcentrator));
        CLICKADDDEVICEMODELCONCENTRATOR.click();
    }
    public void SelectTheAddDeviceModelInConcentrator() {
        WebElement SELECTADDDEVICEMODELCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInAddConcentrator));
        SELECTADDDEVICEMODELCONCENTRATOR.click();
    }
    public void ClickOnSubmitInAddConcentrator() {
        WebElement CLICKONSUBMITADDCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSubmitInAddConcentrator));
        CLICKONSUBMITADDCONCENTRATOR.click();
    }
    public void ClickOnTheEditTheConcentratorInDevice() {
        WebElement CLICKONEDITCONCENTRATORINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTheConcentrator));
        CLICKONEDITCONCENTRATORINDEVICE.click();
    }
    public void ClickOnTheSearchDeviceTheConcentratorInDevice() {
        WebElement CLICKONSEARCHCONCENTRATORINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchTheDeviceInConcentrator));
        CLICKONSEARCHCONCENTRATORINDEVICE.click();
    }
    public void EnterDeviceNameSearchDeviceTheConcentratorInDevice(String EDInSearchConcentrator) {
        WebElement ENTERDEVICENAMESEARCHCONCENTRATORINDEVICE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDeviceNameInSearchConcentrator));
        ENTERDEVICENAMESEARCHCONCENTRATORINDEVICE.sendKeys(EDInSearchConcentrator);
    }
    public void ClickOnTheStatusOfTheConcentrator() {
        WebElement CLICKONSTATUSOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatusOfConcentrator));
        CLICKONSTATUSOFCONCENTRATOR.click();
    }
    public void SelectOnTheStatusOfTheConcentrator() {
        WebElement SELECTONSTATUSOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectStatusOfConcentrator));
        SELECTONSTATUSOFCONCENTRATOR.click();
    }
    public void ClickOnTheDeviceModelOfTheConcentrator() {
        WebElement CLICKONSDEVICEMODELOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectDeviceModelOfConcentrator));
        CLICKONSDEVICEMODELOFCONCENTRATOR.click();
    }
    public void SelectOnTheDeviceModelOfTheConcentrator() {
        WebElement SELECTONDEVICEMODELOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceModelInConcentrator));
        SELECTONDEVICEMODELOFCONCENTRATOR.click();
    }
    public void ClickOnTheRegionOfTheConcentrator() {
        WebElement CLICKONREGIONOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRegionInConcentrator));
        CLICKONREGIONOFCONCENTRATOR.click();
    }
    public void SelectOnTheRegionOfTheConcentrator() {
        WebElement SELECTONREGIONOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRegionInConcentrator));
        SELECTONREGIONOFCONCENTRATOR.click();
    }
    public void ClickOnTheSideOfTheConcentrator() {
        WebElement CLICKONSIDEOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSideInConcentrator));
        CLICKONSIDEOFCONCENTRATOR.click();
    }
    public void SelectOnTheSideOfTheConcentrator() {
        WebElement SELECTONSIDEOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSideInConcentrator));
        SELECTONSIDEOFCONCENTRATOR.click();
    }
    public void ClickOnTheResetOfTheConcentrator() {
        WebElement CLICKONRESETOFCONCENTRATOR= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetInConcentrator));
CLICKONRESETOFCONCENTRATOR.click();
    }
    public void SelectTheConcentratorForTheDeleteConcentrator() {
        WebElement SELECTCONCENTRATORFORDELETE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectConcentratorForDeleteConcentrator));
        SELECTCONCENTRATORFORDELETE.click();
    }
    public void ClickOnTheDeleteConcentrator() {
        WebElement CONCENTRATORFORDELETE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteConcentrator));
        CONCENTRATORFORDELETE.click();
    }






































}
