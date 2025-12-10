package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class logintest {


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
    public void LoginTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");

        loginpage.clickLogin();
        // extent.flush();
    }
    @Test
    public void ForGotThePasswordTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
       Thread.sleep(2000);
       loginpage.clickOnForgotPassword();
        Thread.sleep(2000);
        loginpage.EnterTheEmailForForgotPassword("XYZ@gmail.com");
        Thread.sleep(2000);
      //  loginpage.ClickOnSubmitForForgotPassword();
        // extent.flush();
    }
    @Test
    public void ChangeTheLanguageTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        Thread.sleep(1000);
       loginpage.ClickOnTheLanguage();
        Thread.sleep(1000);
          loginpage.SelectTheLanguage();
        //  loginpage.ClickOnSubmitForForgotPassword();
        // extent.flush();
    }

    @Test
    public void SeeTheNotificationsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
loginpage.ClickOnTheSelectProject();
        Thread.sleep(1000);
        loginpage.SelectTheProject();
        // extent.flush();
    }

    @Test
    public void LogoutTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
         loginpage.ClickOnTheProfile();
        Thread.sleep(1000);
        loginpage.ClickOnTheLogout();
        // extent.flush();
    }
    @Test
    public void ViewTheSummeryAnaylsisTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
       loginpage.ClickOnTheViewSummeryDetails();
        // extent.flush();
    }
    @Test
    public void ViewTheConcentratorDetailsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
        loginpage.ClickOnTheViewSummeryDetails();
        Thread.sleep(1000);
      loginpage.ClickOnTheViewConcentratorDetails();
        // extent.flush();
    }
    @Test
    public void ViewTheLCUDetailsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
        loginpage.ClickOnTheViewSummeryDetails();
        Thread.sleep(1000);
        loginpage.ClickOnTheViewLCUDetails();
        // extent.flush();
    }
    @Test
    public void ViewTheGatewayDetailsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
        loginpage.ClickOnTheViewSummeryDetails();
        Thread.sleep(1000);
        loginpage.ClickOnTheViewGatewayDetails();
        // extent.flush();
    }
    @Test
    public void ViewTheCelluarLCUDetailsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
loginpage.ClickOnTheCellularLCUDetails();
        // extent.flush();
    }
    @Test
    public void ViewTheRTUDetailsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
        loginpage.ClickOnTheRTUDetails();
        // extent.flush();
    }
    @Test
    public void ViewClickTheGatewayDetailTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("Chelsea");
        loginpage.enterPassword("DNHc4&982!cjhDB");
        loginpage.clickLogin();
        Thread.sleep(4000);
        loginpage.CClickOnTheGatewayDetails();
        // extent.flush();
    }




    @AfterMethod
    public void teardown() {
        driver.quit();
    }






























}
