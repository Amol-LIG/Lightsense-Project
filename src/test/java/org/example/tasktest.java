package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class tasktest {



//
//   WebDriver driver = new ChromeDriver();
//
    ////   public  WebDriver driver ;
    ////   public WebDriverWait wait;
//   // ExtentReports extent;
//  // ExtentTest test;
//

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://smartlight.discretal.com");
    }

//    void launchBrowser() {
//        WebDriverManager.chromedriver().setup();
//
////
////       System.out.println("Chrome binary: " + System.getProperty("webdriver.chrome.driver"));
////
////
////        // Set Chrome options for headless mode
////        ChromeOptions options = new ChromeOptions();
////       options.addArguments("--headless");
////       options.addArguments("--disable-gpu"); // Disable GPU hardware acceleration
////        options.addArguments("--disable-dev-shm-usage"); // Overcome limited resource problems
////        options.addArguments("--no-sandbox"); // Bypass OS security model
////
////
////
////        // Initialize driver with Chrome options
////        driver = new ChromeDriver(options);
////
//
//
//        driver.manage().window().maximize();
//        driver.get("https://leader-fms.discretal.com/login/");
//
//
//    }
//
//
//    @BeforeMethod
//    public void setup() {
    ////
    ////        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
    ////        extent = new ExtentReports();
    ////        extent.attachReporter(sparkReporter);
    ////
    ////        test = extent.createTest("LoginTest", "Verifying login functionality");
//        launchBrowser();
//    }


    @Test
    public void ClickOnTheTaskTemplateInTaskTest() throws IOException, InterruptedException {
         task task=new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(1000);
        task.clickOnTheTaskTemplateInTask();
    }

    @Test
    public void AddTheTaskTemplateInTaskTest() throws IOException, InterruptedException {
        task task=new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(1000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(1000);
        task.clickOnTheAddTaskTemplateInTask();
        Thread.sleep(1000);
task.EnterTheTaskNameInTaskTemplate("Test11");
        Thread.sleep(1000);
        task.ClickOnTheTaskModeInemplateInTask();
        Thread.sleep(1000);
        task.SelectTheTaskModeInemplateInTask();
        Thread.sleep(1000);
        task.ClickOnTheTaskMethodInemplateInTask();
        Thread.sleep(1000);
        task.SelectTheTaskMethodInemplateInTask();
        Thread.sleep(1000);
        task.clickOnTheSubmitTemplateInTask();
    }

    @Test
    public void SearchTheTaskTemplateInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(1000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(1000);
        task.ClickSearchTheTaskTemplateInTask();
        Thread.sleep(2000);
task.EnterSearchTheTaskTemplateInTask("TEST11");
    }
    @Test
    public void EditTheTaskTemplateInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(1000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(1000);
        task.ClickEditTheTaskTemplateInTask();
        Thread.sleep(2000);
        task.AgainClickOnTheTaskModeInemplateInTask();
        Thread.sleep(1000);
        task.SelectTheTaskModeInemplateInTask();
        Thread.sleep(2000);
        task.clickOnTheSubmitTemplateInTask();
    }
    @Test
    public void DeleteTheTaskTemplateInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(1000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(1000);
        task.ClickDeleteTheInTemplateInTask();
        Thread.sleep(2000);
       // task.ClickSubmitDeleteTheInTemplateInTask();

    }
    @Test
    public void SelectTheTaskTemplateInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(1000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(1000);
        task.SelectTaskTheInTemplateInTask();
        Thread.sleep(2000);
        // task.ClickSubmitDeleteTheInTemplateInTask();
    }
    @Test
    public void SearchTheTaskTemplateByTypeTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(2000);
        task.ClickTypeTheInSearchTemplateInTask();
        Thread.sleep(2000);
        task.SelectTypeInSearchTheInTemplateInTask();
    }
    @Test
    public void SearchTheTaskTemplateByModeTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(2000);
        task.ClickModeTheInSearchTemplateInTask();
        Thread.sleep(2000);
        task.SelectModeInSearchTheInTemplateInTask();
    }
    @Test
    public void SearchTheTaskTemplateByOperationTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(2000);
        task.ClickOperationTheInSearchTemplateInTask();
        Thread.sleep(2000);
        task.SelectOperationInSearchTheInTemplateInTask();
    }
    @Test
    public void ResetTheTaskTemplateByOperationTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.clickOnTheTaskTemplateInTask();
        Thread.sleep(2000);
        task.ClickOperationTheInSearchTemplateInTask();
        Thread.sleep(2000);
        task.SelectOperationInSearchTheInTemplateInTask();
        Thread.sleep(2000);
        task.ClickResetTheInSearchTemplateInTask();
    }
    @Test
    public void ClickOnTheTaskConfigurationTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
            }
    @Test
    public void AddTheGroupInTaskConfigurationTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.ClickOnTheAddGroupInTaskConfiguration();
        Thread.sleep(3000);
        task.EEnterTheGroupNameInAddGroupInTaskConfiguration("Test00");
        Thread.sleep(2000);
        task.ClickOnTheTaskLoopInAddGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.SelectClickOnTheTaskLoopInAddGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.ClickOnTheLCUTypeInAddGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.SelectClickOnTheLCUTypeInAddGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.ClickSubmitInAddGroupInTaskConfiguration();

    }

    @Test
    public void SearchTheTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
//        task.ClickSearchOnInTaskConfiguration();
//        Thread.sleep(2000);
        task.EnterNameClickSearchOnInTaskConfiguration("Test00");
    }
    @Test
    public void SelectGroupInTheTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.SelectTheGroupInTaskConfiguration();
        Thread.sleep(2000);
    }
    @Test
    public void DeleteGroupInTheTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.SelectTheGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.ClickOnTheDeleteGroupInTaskConfiguration();
        Thread.sleep(2000);
       // task.ClickOnTheOkDeleteGroupInTaskConfiguration();

    }
    @Test
    public void EditTheGroupInTheTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.ClickOnTheEditGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.ClearEEnterTheGroupNameInAddGroupInTaskConfiguration();
        Thread.sleep(2000);
        task.EEnterTheGroupNameInAddGroupInTaskConfiguration("Test00");
        Thread.sleep(2000);
        task.ClickSubmitInAddGroupInTaskConfiguration();

    }
    @Test
    public void DistrubuteTheTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(3000);
        task.SelectTheGroupInTaskConfiguration();
        Thread.sleep(3000);
        task.ClickOnTheDistributeTaskInTaskConfiguration();
        Thread.sleep(3000);
        task.ClickOkOnTheDistributeTaskInTaskConfiguration();
    }
    @Test
    public void SelectTaskInTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.ClickOnTheSelectTaskInTaskConfiguration();
        Thread.sleep(3000);
        task.SelectTaskInTaskConfiguration();
        Thread.sleep(2000);
        task.ClickOnOKTheSelectTaskInTaskConfiguration();
    }
    @Test
    public void DeleteTaskInTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.SelectForDeleteTaskInTaskConfiguration();
        Thread.sleep(2000);
task.ClickOnTheDeleteTaskInTaskConfiguration();
        Thread.sleep(2000);
       // task.ClickOnTheSubmitDeleteTaskInTaskConfiguration();
    }
    @Test
    public void SelectDeviceInTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.ClickOnTheSelectDeviceTaskInTaskConfiguration();
        Thread.sleep(2000);
        task.SelectDeviceTaskInTaskConfiguration();
        Thread.sleep(2000);
       // task.ClickOKOnTheSelectDeviceTaskInTaskConfiguration();

    }
    @Test
    public void DeleteDeviceInTaskConfigurationInTaskTest() throws IOException, InterruptedException {
        task task = new task(driver);
        task.enterUsername("Chelsea");
        task.enterPassword("DNHc4&982!cjhDB");
        task.clickLogin();
        Thread.sleep(4000);
        task.clickOnTheTask();
        Thread.sleep(2000);
        task.ClickOnTheTaskConfigurationInTask();
        Thread.sleep(2000);
        task.SelectDeviceForDeleteDeviceInTaskConfiguration();
        Thread.sleep(2000);
        task.ClickOnTheDeleteDeviceInTaskConfiguration();
        Thread.sleep(2000);
        // task.ClickOnTheSubmitDeleteTaskInTaskConfiguration();
    }


    @AfterMethod
    public void teardown() {
        driver.quit();
    }















}
