package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class devicetest2 {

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
    public void AddTheLampPostInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
      device2.clickOnTheLampPostInDevice();
        Thread.sleep(2000);
        device2.clickOnTheAddLampPostInDevice();
        Thread.sleep(2000);
        device2.ClickOnTheDeviceModelInAddLampPostInDevice();
        Thread.sleep(2000);
        device2.SelectOnTheDeviceModelInAddLampPostInDevice();
        Thread.sleep(2000);
        device2.EnterTheNameInAddLampPostInDevice("Test55");
        Thread.sleep(2000);
        device2.EnterThePoleNoInAddLampPostInDevice("10");
        Thread.sleep(2000);
        device2.ClickOnTheStatusInAddLampPostInDevice();
        Thread.sleep(2000);
        device2.SelectTheStatusInAddLampPostInDevice();
        Thread.sleep(2000);
        device2.ClickOnTheLampInAddLampPostInDevice();
        Thread.sleep(2000);
        device2.SelectTheLampInAddLampPostInDevice();
        Thread.sleep(3000);
        device2.EnterTheLampPoleNameInAddLampPostInDevice("TT");
        Thread.sleep(3000);
        device2.ClickSubmitInAddLampPostInDevice();
    }
    @Test
    public void EditTheLampPostInDeviceTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(2000);
        device2.ClickOnTheEditLampInAddLampPostInDevice();
        Thread.sleep(2000);
     device2.ClearEnterThePoleNoInAddLampPostInDevice();
        Thread.sleep(2000);
        device2.EnterThePoleNoInAddLampPostInDevice("10");
        Thread.sleep(2000);
        device2.ClickSubmitInAddLampPostInDevice();

    }
    @Test
    public void SearchDeviceTheLampPostTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(2000);
        device2.ClickOnSearchInLampPost();
        Thread.sleep(2000);
        device2.EnterDeviceNameSearchInLampPost("Test55");
    }
    @Test
    public void DeleteTheLampPostTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(2000);
        device2.SelectDeviceInDeleteLampPost();
        Thread.sleep(2000);
        device2.ClickOnInDeleteLampPost();
        Thread.sleep(2000);
        //  device1.ClickOnSubmitInDeletepowercabinet();

    }
    @Test
    public void SelectStatusOfTheLampPostFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheStatusOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheStatusOfTheLampPost();
    }
    @Test
    public void SelectDeviceModelOfTheLampPostFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheDeviceModelOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheDeviceModelOfTheLampPost();
    }
    @Test
    public void SelectRegionOfTheLampPostFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheRegionOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheRegionOfTheLampPost();
    }
    @Test
    public void SelectSideOfTheLampPostFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheSideOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheSideOfTheLampPost();
    }
    @Test
    public void ResetTheFilterSOfTheLampPostFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2 = new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.clickOnTheLampPostInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheSideOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheSideOfTheLampPost();
        Thread.sleep(2000);
        device2.ClickOnTheResetOfTheLampPost();
    }
    @Test
    public void AddTheLampandLaternsInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(2000);
    }
    @Test
    public void SearchDeviceTheLampandLaternsTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(2000);
        device2.ClickOnSearchInLampPost();
        Thread.sleep(2000);
        device2.EnterDeviceNameSearchInLampPost("TT");
    }

    @Test
    public void EditTheLampandLaternsInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(2000);
        device2.ClickOnTheEditLampInAddLampPostInDevice();
        Thread.sleep(3000);
         device2.ClearNameTheLampandLaternsInDevice();
        Thread.sleep(2000);
        device2.EnterNameTheLampandLaternsInDevice("TTTT");
        Thread.sleep(2000);
        device2.ClickOnTheSubmitLampandLaternsInDevice();
    }
    @Test
    public void SelectStatusOfTheLampandLaternsFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheStatusOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheStatusOfTheLampPost();
    }
    @Test
    public void SelectDeviceModelOfTheLampandLaternsFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheDeviceModelOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheDeviceModelOfTheLampPost();
    }
    @Test
    public void ResetTheFilterSOfTheLampandLaternsFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheDeviceModelOfTheLampPost();
        Thread.sleep(2000);
        device2.SelectOnTheDeviceModelOfTheLampPost();
        Thread.sleep(2000);
        device2.ClickOnTheResetOfTheLampPost();
    }
    @Test
    public void SelectTheLCUBondInLampandLaternsFilterInDeviceTest() throws IOException, InterruptedException {
        device2 device2=new device2(driver);
        device2.enterUsername("Chelsea");
        device2.enterPassword("DNHc4&982!cjhDB");
        device2.clickLogin();
        Thread.sleep(4000);
        device2.clickOnTheDevice();
        Thread.sleep(1000);
        device2.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLampandLaternsInDevice();
        Thread.sleep(3000);
        device2.ClickOnTheLCUBondInLampandLaternsInDevice();
        Thread.sleep(2000);
        device2.SelectTheLCUBondInLampandLaternsInDevice();
        Thread.sleep(2000);
    }



    @AfterMethod
    public void teardown() {
        driver.quit();
    }









}
