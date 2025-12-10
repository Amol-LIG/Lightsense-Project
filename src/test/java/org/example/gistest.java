package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class gistest {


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
    public void ClickOnTheDeviceReviewTest() throws IOException, InterruptedException {
        gis gis=new gis(driver);
        gis.enterUsername("Chelsea");
        gis.enterPassword("DNHc4&982!cjhDB");
        gis.clickLogin();
        Thread.sleep(4000);
        gis.clickOnTheGIS();
        Thread.sleep(1000);
        gis.clickOnTheDeviceReivewInGIS();
        Thread.sleep(3000);
    }

    @Test
    public void ComparetheConcentratorDeviceToConcentratorInDeviceModuleTest() throws IOException, InterruptedException {
        gis gis=new gis(driver);
        gis.enterUsername("Chelsea");
        gis.enterPassword("DNHc4&982!cjhDB");
        gis.clickLogin();
        Thread.sleep(4000);
        gis.clickOnTheGIS();
        Thread.sleep(1000);
        gis.clickOnTheDeviceReivewInGIS();
        Thread.sleep(3000);
        gis.clickOnTheDevice();
        Thread.sleep(2000);
        gis.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        gis.ClickOnTheConcentrator();
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
    @Test
    public void ComparetheLCUDeviceToLCUInDeviceModuleTest() throws IOException, InterruptedException {
        gis gis=new gis(driver);
        gis.enterUsername("Chelsea");
        gis.enterPassword("DNHc4&982!cjhDB");
        gis.clickLogin();
        Thread.sleep(4000);
        gis.clickOnTheGIS();
        Thread.sleep(1000);
        gis.clickOnTheDeviceReivewInGIS();
        Thread.sleep(3000);
        gis.clickOnTheDevice();
        Thread.sleep(2000);
        gis.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
    @Test
    public void ComparetheGatewayeviceToGatewayInDeviceModuleTest() throws IOException, InterruptedException {
        gis gis=new gis(driver);
        gis.enterUsername("Chelsea");
        gis.enterPassword("DNHc4&982!cjhDB");
        gis.clickLogin();
        Thread.sleep(4000);
        gis.clickOnTheGIS();
        Thread.sleep(1000);
        gis.clickOnTheDeviceReivewInGIS();
        Thread.sleep(3000);
        gis.clickOnTheDevice();
        Thread.sleep(2000);
        gis.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        gis.ClickOnTheGateway();
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }





    @AfterMethod
    public void teardown() {
        driver.quit();
    }




















}
