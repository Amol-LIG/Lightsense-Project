package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class task {

    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@id='«r1»'])[1]");
    private By passwordField = By.xpath("(//input[@id='«r2»'])[1]");
    private By Login = By.xpath("(//button[normalize-space()='LOGIN'])[1]");
    private By ForgotPassword =By.xpath("//a[text()='Forgot Password']");
    private By ClickTask =By.xpath("(//a[@aria-label='Tasks'])[1]");
    private By ClickOnTaskTemplateInTask =By.xpath("(//a[normalize-space()='Task Template'])[1]");
//Add TaskTemplate
    private By  ClickAddTaskTemplate =By.xpath("(//button[normalize-space()='Add'])[1]");
private By EnterTaskNameInTaskTemplate  =By.xpath("(//input[@id='«r29»'])[1]");
private By ClickModeInTaskTemplate =By.xpath("//body/div[@role='presentation']/div[@role='presentation']/div[@role='dialog']/div[@class='MuiDialogContent-root MuiDialogContent-dividers add-task-dialog css-1pgzovc']/form[@id='addTaskForm']/div[@class='MuiGrid-root MuiGrid-container MuiGrid-direction-xs-row MuiGrid-spacing-xs-2 css-1klpoq2']/div[4]/div[1]/div[1]");
private By SelectModeInTaskTemplate=By.xpath("(//li[@role='option'])[1]");
private By ClickMethodInTaskTemplate=By.xpath("//body/div[@role='presentation']/div[@role='presentation']/div[@role='dialog']/div[@class='MuiDialogContent-root MuiDialogContent-dividers add-task-dialog css-1pgzovc']/form[@id='addTaskForm']/div[@class='MuiGrid-root MuiGrid-container MuiGrid-direction-xs-row MuiGrid-spacing-xs-2 css-1klpoq2']/div[5]/div[1]/div[1]");
private By SelectMethodInTaskTemplate=By.xpath("(//li[normalize-space()='Execute by Sunrise And Sunset'])[1]");
private By ClickOperationInTaskTemplate=By.xpath("");
private By SelectOperationInTaskTemplate=By.xpath("");
private By ClickSubmitTaskTemplate=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickSearchTheTaskTemplate=By.xpath("(//input[@placeholder='Name'])[1]");
private By EnterSearchTaskTemplate=By.xpath("//input[@placeholder='Name']");
private By ClickEditTaskTemplate=By.xpath("(//button[@aria-label='Edit'])[1]");
private By AgainClickModeInTaskTemplate =By.xpath("//*[@id=\"addTaskForm\"]/div/div[4]/div/div");
private By ClickDeleteTaskTemplate=By.xpath("(//button[@aria-label='Delete'])[1]");
private By ClickDeleteSubmitTaskTemplate=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By SelectTaskTemplate=By.xpath("//tbody/tr[1]/td[1]/span[1]");
//Search TaskTemplate
    private By ClickTypeInSearchTemplate =By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[2]");
    private By SelectTypeInSearchTemplate=By.xpath("(//li[normalize-space()='Circuit Switch Task'])[1]");
private By ClickModeInSearchTemplate=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[3]");
private By SelectModeInSearchTemplate=By.xpath("(//li[normalize-space()='Holidays only'])[1]");
private By ClickOperationInSearchTemplate=By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiSelect-root css-arrtw4'])[4]");
private By SelectOperationInSearchTemplate=By.xpath("(//li[normalize-space()='Turn on'])[1]");
private By ClickResetSearchTemplate =By.xpath("(//button[normalize-space()='Reset'])[1]");
//Search Task Configuration
private By ClickTaskConfiguration =By.xpath("(//a[normalize-space()='Task Configuration'])[1]");
private By ClickAddGroupInTaskConfiguration=By.xpath("(//button[normalize-space()='Add Group'])[1]");
private By EnterGroupNameInAddGroupTaskConfiguration=By.xpath("/html/body/div[2]/div[3]/div/div[1]/form/div/div[3]/div/div/input");
private By ClickTaskLoopTypeInAddGroupInTaskConfiguration=By.xpath("//*[@id=\"groupForm\"]/div/div[4]/div");
private By SelectTaskLoopTypeInAddGroupInTaskConfiguration=By.xpath("(//li[normalize-space()='Daily Loop Task'])[1]");
private By ClickLCUTypeInAddGroupInTaskConfiguration=By.xpath("//*[@id=\"groupForm\"]/div/div[5]/div/div");
private By SelectLCUTypeInAddGroupInTaskConfiguration=By.xpath("(//li[normalize-space()='Double Arm No.1 Lamp'])[1]");
private By ClickSubmitADDgroupInTaskConfiguration=  By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickSearchTaskCinfiguration=By.xpath("(//input[@placeholder='Device UID/Name'])[1]");
private By EnterNameInSearchTaskConfiguration=By.xpath("(//input[@id='«r12»'])[1]");
private By SelectGroupInTaskConfiguration=By.xpath("//div[@class='MuiBox-root css-18m2d96']//span[@class='MuiButtonBase-root MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium PrivateSwitchBase-root MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium MuiCheckbox-root MuiCheckbox-colorPrimary MuiCheckbox-sizeMedium css-d771x4']");
private By ClickDeleteGroupInTaskConfiguration=By.xpath("(//button[normalize-space()='Delete'])[1]");
private By ClickOKDeleteGroupInTaskConfiguration=By.xpath("(//button[normalize-space()='OK'])[1]");
private By ClickEditGroupInTaskConfiguration=By.xpath("(//button[@aria-label='Edit'])[1]");
private By ClickDistributeTaskInTaskConfiguration=By.xpath("(//button[normalize-space()='Distribute Task'])[1]");
private By ClickOkDistributeTaskInTaskConfiguration=By.xpath("(//button[normalize-space()='OK'])[1]");
//Select Task and Device
    private By ClickSelectTaskInTaskCinfiguration=By.xpath("(//button[normalize-space()='Select Task'])[1]");
    private By SelectTaskInTaskConfiguration=By.xpath("//tbody/tr[3]/td[1]/span[1]");
    private By ClickOkInSelectTaskConfiguration=By.xpath("(//button[normalize-space()='OK'])[1]");
    private By SelectForDeleteTaskConfiguration=By.xpath("//body[1]/div[1]/div[1]/div[3]/main[1]/div[1]/div[2]/div[4]/div[1]/table[1]/tbody[1]/tr[1]/td[1]/span[1]");
private By ClickDeleteTaskInTaskConfiguration=By.xpath("(//button[normalize-space()='Delete Task'])[1]");
private By ClickSubmitInDeleteTaskConfiguration=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickSelectDeviceInTaskConfiguration=By.xpath("(//button[normalize-space()='Select Device'])[1]");
private By SelectDeviceInTaskConfiguration =By.xpath("//body[1]/div[2]/div[3]/div[1]/div[1]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[1]/span[1]");
private By ClickOkSelectDeviceInTaskConfiguration =By.xpath("(//button[normalize-space()='OK'])[1]");
private By SelectDeviceForDeleteDeviceTaskConfiguration=By.xpath("//body[1]/div[1]/div[1]/div[3]/main[1]/div[1]/div[2]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[1]/span[1]");
private By ClickDeleteDeviceInTaskConfiguration=By.xpath("(//button[normalize-space()='Delete Device'])[1]");





    // Constructor to initialize driver
    public task(WebDriver driver) {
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
    public void clickOnTheTask() {
        WebElement CLICKTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTask));
        CLICKTASK.click();
    }
    public void clickOnTheTaskTemplateInTask() {
        WebElement CLICKTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTaskTemplateInTask));
        CLICKTASKTEMPLATEINTASK.click();
    }
    public void clickOnTheAddTaskTemplateInTask() {
        WebElement CLICKADDTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddTaskTemplate));
        CLICKADDTASKTEMPLATEINTASK.click();
    }
    public void clickOnTheSubmitTemplateInTask() {
        WebElement CLICKSUBMITTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitTaskTemplate));
        CLICKSUBMITTEMPLATEINTASK.click();
    }
    public void EnterTheTaskNameInTaskTemplate(String ETasN) {
        WebElement ENTERTASKNAMEINTASKTEMPLATE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTaskNameInTaskTemplate));
        ENTERTASKNAMEINTASKTEMPLATE.sendKeys(ETasN);
    }
    public void ClearEnterTheTaskNameInTaskTemplate() {
        WebElement CLEARENTERTASKNAMEINTASKTEMPLATE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTaskNameInTaskTemplate));
        CLEARENTERTASKNAMEINTASKTEMPLATE.clear();
    }
    public void ClickOnTheTaskModeInemplateInTask() {
        WebElement CLICKTASKMODETEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickModeInTaskTemplate));
        CLICKTASKMODETEMPLATEINTASK.click();
    }
    public void SelectTheTaskModeInemplateInTask() {
        WebElement SELECTTASKMODETEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectModeInTaskTemplate));
        SELECTTASKMODETEMPLATEINTASK.click();
    }
    public void ClickOnTheTaskMethodInemplateInTask() {
        WebElement CLICKTASKMETHODTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMethodInTaskTemplate));
        CLICKTASKMETHODTEMPLATEINTASK.click();
    }
    public void SelectTheTaskMethodInemplateInTask() {
        WebElement SELECTTASKMETHODTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectMethodInTaskTemplate));
        SELECTTASKMETHODTEMPLATEINTASK.click();
    }
    public void ClickSearchTheTaskTemplateInTask() {
        WebElement CLICKSEARCHTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchTheTaskTemplate));
        CLICKSEARCHTASKTEMPLATEINTASK.click();
    }
    public void EnterSearchTheTaskTemplateInTask(String ESTTemp) {
        WebElement ENTERSEARCHTASKTEMPLATE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterSearchTaskTemplate));
        ENTERSEARCHTASKTEMPLATE.sendKeys(ESTTemp);
    }
    public void ClickEditTheTaskTemplateInTask() {
        WebElement CLICKEDITTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTaskTemplate));
        CLICKEDITTASKTEMPLATEINTASK.click();
    }
    public void AgainClickOnTheTaskModeInemplateInTask() {
        WebElement AGAINCLICKTASKMODETEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickModeInTaskTemplate));
        AGAINCLICKTASKMODETEMPLATEINTASK.click();
    }
    public void ClickSubmitDeleteTheInTemplateInTask() {
        WebElement SUBMITCLICKTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteSubmitTaskTemplate));
        SUBMITCLICKTASKTEMPLATEINTASK.click();
    }
    public void ClickDeleteTheInTemplateInTask() {
        WebElement DELETECLICKTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteTaskTemplate));
        DELETECLICKTASKTEMPLATEINTASK.click();
    }
    public void SelectTaskTheInTemplateInTask() {
        WebElement SELECTTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTaskTemplate));
        SELECTTASKTEMPLATEINTASK.click();
    }
    public void ClickTypeTheInSearchTemplateInTask() {
        WebElement CLICKTYPEINSEARCHTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTypeInSearchTemplate));
        CLICKTYPEINSEARCHTASKTEMPLATEINTASK.click();
    }
    public void SelectTypeInSearchTheInTemplateInTask() {
        WebElement SELECTTYPESEARCHTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTypeInSearchTemplate));
        SELECTTYPESEARCHTEMPLATEINTASK.click();
    }
    public void ClickModeTheInSearchTemplateInTask() {
        WebElement CLICKMODEINSEARCHTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickModeInSearchTemplate));
        CLICKMODEINSEARCHTASKTEMPLATEINTASK.click();
    }
    public void SelectModeInSearchTheInTemplateInTask() {
        WebElement SELECTMODESEARCHTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectModeInSearchTemplate));
        SELECTMODESEARCHTEMPLATEINTASK.click();
    }
    public void ClickOperationTheInSearchTemplateInTask() {
        WebElement CLICKOPERATIONINSEARCHTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOperationInSearchTemplate));
        CLICKOPERATIONINSEARCHTASKTEMPLATEINTASK.click();
    }
    public void SelectOperationInSearchTheInTemplateInTask() {
        WebElement SELECTOPERATIONSEARCHTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectOperationInSearchTemplate));
        SELECTOPERATIONSEARCHTEMPLATEINTASK.click();
    }
    public void ClickResetTheInSearchTemplateInTask() {
        WebElement CLICKRESETINSEARCHTASKTEMPLATEINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetSearchTemplate));
        CLICKRESETINSEARCHTASKTEMPLATEINTASK.click();
    }
    public void ClickOnTheTaskConfigurationInTask() {
        WebElement CLICKTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTaskConfiguration));
        CLICKTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheAddGroupInTaskConfiguration() {
        WebElement CLICKADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddGroupInTaskConfiguration));
        CLICKADDGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void EEnterTheGroupNameInAddGroupInTaskConfiguration(String EGN) {
        WebElement ENTERGROUPNAMEADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterGroupNameInAddGroupTaskConfiguration));
        ENTERGROUPNAMEADDGROUPTASKCONFIGURATIONINTASK.sendKeys(EGN);
    }
    public void ClearEEnterTheGroupNameInAddGroupInTaskConfiguration() {
        WebElement ENTERGROUPNAMEADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterGroupNameInAddGroupTaskConfiguration));
        ENTERGROUPNAMEADDGROUPTASKCONFIGURATIONINTASK.clear();
    }
    public void ClickOnTheTaskLoopInAddGroupInTaskConfiguration() {
        WebElement CLICKTASKLOOPINADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTaskLoopTypeInAddGroupInTaskConfiguration));
        CLICKTASKLOOPINADDGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void SelectClickOnTheTaskLoopInAddGroupInTaskConfiguration() {
        WebElement SELECTCLICKTASKLOOPINADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTaskLoopTypeInAddGroupInTaskConfiguration));
        SELECTCLICKTASKLOOPINADDGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheLCUTypeInAddGroupInTaskConfiguration() {
        WebElement CLICKLCUTYPEINADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLCUTypeInAddGroupInTaskConfiguration));
        CLICKLCUTYPEINADDGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void SelectClickOnTheLCUTypeInAddGroupInTaskConfiguration() {
        WebElement SELECTCLICKLCUTYPEINADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLCUTypeInAddGroupInTaskConfiguration));
        SELECTCLICKLCUTYPEINADDGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickSubmitInAddGroupInTaskConfiguration() {
        WebElement CLICKSUBMITINADDGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitADDgroupInTaskConfiguration));
        CLICKSUBMITINADDGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickSearchOnInTaskConfiguration() {
        WebElement CLICKSEARCHTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchTaskCinfiguration));
        CLICKSEARCHTASKCONFIGURATIONINTASK.click();
    }
    public void EnterNameClickSearchOnInTaskConfiguration(String ENaX) {
        WebElement ENTERCLICKSEARCHTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameInSearchTaskConfiguration));
        ENTERCLICKSEARCHTASKCONFIGURATIONINTASK.sendKeys(ENaX);
    }
    public void SelectTheGroupInTaskConfiguration() {
        WebElement SELECTGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInTaskConfiguration));
        SELECTGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheDeleteGroupInTaskConfiguration() {
        WebElement CLICKDELETEGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteGroupInTaskConfiguration));
        CLICKDELETEGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheOkDeleteGroupInTaskConfiguration() {
        WebElement CLICKOKDELETEGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOKDeleteGroupInTaskConfiguration));
        CLICKOKDELETEGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheEditGroupInTaskConfiguration() {
        WebElement CLICKEDITGROUPTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditGroupInTaskConfiguration));
        CLICKEDITGROUPTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheDistributeTaskInTaskConfiguration() {
        WebElement CLICKDISTRIBUTETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDistributeTaskInTaskConfiguration));
        CLICKDISTRIBUTETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOkOnTheDistributeTaskInTaskConfiguration() {
        WebElement CLICKOKDISTRIBUTETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOkDistributeTaskInTaskConfiguration));
        CLICKOKDISTRIBUTETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheSelectTaskInTaskConfiguration() {
        WebElement CLICKSELECTTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTaskInTaskCinfiguration));
        CLICKSELECTTASKCONFIGURATIONINTASK.click();
    }
    public void SelectTaskInTaskConfiguration() {
        WebElement SELECTTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTaskInTaskConfiguration));
        SELECTTASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnOKTheSelectTaskInTaskConfiguration() {
        WebElement CLICKOKSELECTTASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOkInSelectTaskConfiguration));
        CLICKOKSELECTTASKCONFIGURATIONINTASK.click();
    }
    public void SelectForDeleteTaskInTaskConfiguration() {
        WebElement SELECTDELETETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectForDeleteTaskConfiguration));
        SELECTDELETETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheDeleteTaskInTaskConfiguration() {
        WebElement CLICKDELETETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteTaskInTaskConfiguration));
        CLICKDELETETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheSubmitDeleteTaskInTaskConfiguration() {
        WebElement CLICKSUBMITDELETETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInDeleteTaskConfiguration));
        CLICKSUBMITDELETETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheSelectDeviceTaskInTaskConfiguration() {
        WebElement CLICKSELECTDEVICETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectDeviceInTaskConfiguration));
        CLICKSELECTDEVICETASKCONFIGURATIONINTASK.click();
    }
    public void SelectDeviceTaskInTaskConfiguration() {
        WebElement SELECTDEVICETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceInTaskConfiguration));
        SELECTDEVICETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOKOnTheSelectDeviceTaskInTaskConfiguration() {
        WebElement CLICKOKSELECTDEVICETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOkSelectDeviceInTaskConfiguration));
        CLICKOKSELECTDEVICETASKCONFIGURATIONINTASK.click();
    }
    public void SelectDeviceForDeleteDeviceInTaskConfiguration() {
        WebElement SELECTDEVICEDELETETASKCONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDeviceForDeleteDeviceTaskConfiguration));
        SELECTDEVICEDELETETASKCONFIGURATIONINTASK.click();
    }
    public void ClickOnTheDeleteDeviceInTaskConfiguration() {
        WebElement CLICKDELETEDEVICECONFIGURATIONINTASK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteDeviceInTaskConfiguration));
        CLICKDELETEDEVICECONFIGURATIONINTASK.click();
    }













}
