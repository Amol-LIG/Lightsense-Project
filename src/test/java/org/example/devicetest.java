package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class devicetest {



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
        device device=new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        // extent.flush();
    }
    @Test
    public void ClickOnTheDeviceTest() throws IOException, InterruptedException {
        device device=new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
      device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        // extent.flush();
    }
    @Test
    public void ClickOnTheAddTheLCUTest() throws IOException, InterruptedException {
        device device=new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.clickOnTheAddLCU();
        Thread.sleep(2000);
        device.clickOnTheAddModelInAddLCU();
        Thread.sleep(2000);
        device.clickOnTheSelectModelInAddLCU();
        Thread.sleep(2000);
        device.EnterTheLCUNameInAddLCU("Testing");
        Thread.sleep(2000);
        device.EnterUIDInAddLCU("00000043455454");
        Thread.sleep(2000);
        device.ClickStatusInAddLCU();
        Thread.sleep(2000);
        device.SelectTheStatusInAddLCU();
        Thread.sleep(2000);
        device.EnterTheRemarkInAddLCU("Testing Purpose");
        Thread.sleep(2000);
        device.ClickOnSubmitInAddLCU();

        // extent.flush();
    }
    @Test
    public void ClickOnTheEditTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
device.ClickOnTheEditLCU();
        Thread.sleep(2000);
device.ClearEnterTheLCUNameInAddLCU();
        Thread.sleep(2000);
        device.EnterTheLCUNameInAddLCU("Testing1");
        Thread.sleep(2000);
        device.ClickOnSubmitInAddLCU();
    }
    @Test
    public void ClickOnTheTurnOffTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.ClickTurnOffLCUInAddLCU();
        Thread.sleep(2000);
        device.ClickTunrnOnThePower1InLCU();
        Thread.sleep(2000);
        device.ClickTunrnOnThePower2InLCU();
          }
    @Test
    public void ClickOnTheDeleteTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
device.ClickOnTheSelectLCUForDelete();
        Thread.sleep(2000);
        device.ClickOnTheDeleteLCU();
        Thread.sleep(1000);
      //  device.ClickOnTheDeleteSubmitLCU();
    }
    @Test
    public void SelectTheStatusOfTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
device.ClickOnTheSelectStatusOfLCU();
        Thread.sleep(2000);
        device.SelectTheStatusOfLCU();
    }
    @Test
    public void SelectTheDeviceModelOfTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSelectDeviceModelOfLCU();
        Thread.sleep(2000);
        device.SelectTheDeviceModelOfLCU();
    }
    @Test
    public void SelectTheRegionOfTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSelectRegionOfLCU();
        Thread.sleep(2000);
        device.SelectTheRegionOfLCU();
    }
    @Test
    public void SelectTheRegistartionStatusOfTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSelectRegistrationStatusOfLCU();
        Thread.sleep(2000);
        device.SelectTheRegistrationStatusOfLCU();
    }
    @Test
    public void SelectTheSideOfTheLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSelectSideOfLCU();
        Thread.sleep(2000);
        device.SelectTheSideOfLCU();
    }
    @Test
    public void ResetTheLCUFilterTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSelectSideOfLCU();
        Thread.sleep(2000);
        device.SelectTheSideOfLCU();
        Thread.sleep(2000);
        device.ClickOnTheResetTheLCUFilter();
    }
    @Test
    public void FilterTheTableOfLCUTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheFilterTheLCUFilter();
        Thread.sleep(2000);
        device.ClickOnTheUnselectStatusColumnINLCUFilter();
        Thread.sleep(2000);
        device.AgainClickOnTheDeviceForColumnINLCUFilter();
    }
    @Test
    public void AddDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
        device.ClickOnTheAddDeviceModel();
        Thread.sleep(2000);
        device.ClickOnTheTypeOfDeviceModel();
        Thread.sleep(2000);
        device.SelectTheTypeOfDeviceModel();
        Thread.sleep(3000);
        device.CClickOnTheProtocolOfDeviceModel();
        Thread.sleep(2000);
        device.SSelectTheProtocolOfDeviceModel();
        Thread.sleep(2000);
        device.EEnterTheDeviceNameInAddDeviceModel("Test11");
        Thread.sleep(2000);
        device.CClickOnTheConcentratorTypeOfAddDeviceModel();
        Thread.sleep(2000);
        device.SSelectTheConcentratorOfAddDeviceModel();
        Thread.sleep(2000);
        device.CClickOnTheSubmitOfAddDeviceModel();

    }
    @Test
    public void EditTheAddDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
      device.CClickOnTheEditDeviceModel();
        Thread.sleep(3000);
        device.AgainClickOntheConcentratorAddDeviceModel();
        Thread.sleep(2000);
        device.AgainSelecttheConcentratorAddDeviceModel();
        Thread.sleep(2000);
        device.CClickOnTheSubmitOfAddDeviceModel();
    }
    @Test
    public void SelectTheProjectInDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
device.ClickOnProjectInDeviceModel();
        Thread.sleep(2000);
        device.SelectOnProjectInDeviceModel();

     }
    @Test
    public void SelectTheDeviceTypeInDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
        device.ClickOnDeviceTypeInDeviceModel();
        Thread.sleep(2000);
        device.SelectOnDeviceTypeInDeviceModel();
    }
    @Test
    public void SelectTheProtocolInDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
        device.ClickOnProtocolInDeviceModel();
        Thread.sleep(2000);
        device.SelectOnProtocolInDeviceModel();

    }
    @Test
    public void ResetTheFilterInDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
        device.ClickOnDeviceTypeInDeviceModel();
        Thread.sleep(2000);
        device.SelectOnDeviceTypeInDeviceModel();
        Thread.sleep(2000);
        device.ClickOnResetFilterInDeviceModel();
    }
    @Test
    public void SearchTheDeviceInDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
        device.ClickOnTheSearchInDeviceModel();
        Thread.sleep(2000);
        device.EnterTheNameOnTheSearchInDeviceModel("LCU");
    }
    @Test
    public void DeleteTheDeviceInDeviceModelTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModel();
        Thread.sleep(2000);
        device.SelectTheDeviceForDeleteInDeviceModel();
        Thread.sleep(2000);
        device.ClickOnTheDeleteInDeviceModel();
        Thread.sleep(2000);
       // device.ClickOnTheSubmitDeleteTheDeviceModel();
    }
    @Test
    public void SelectTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(2000);
        device.SelectTheConcentratorInDevice();
    }
    @Test
    public void ClickOnTheAddTheConcentratorTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheAddTheConcentratorInDevice();
        Thread.sleep(2000);
        device.EnterTheDeviceNameInAddConcentrator("Test1");
        Thread.sleep(2000);
device.EnterTheUIDInAddConcentrator("00000045453623526");
        Thread.sleep(2000);
        device.ClickOnTheAddDeviceModelInConcentrator();
        Thread.sleep(2000);
        device.SelectTheAddDeviceModelInConcentrator();
        Thread.sleep(2000);
        device.ClickOnSubmitInAddConcentrator();
    }
    @Test
    public void EditTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheEditTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClearTheEnterTheUIDInAddConcentrator();
        Thread.sleep(2000);
        device.EnterTheUIDInAddConcentrator("00000045453623555");
        Thread.sleep(2000);
        device.ClickOnSubmitInAddConcentrator();
    }
    @Test
    public void SearchTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSearchDeviceTheConcentratorInDevice();
        Thread.sleep(3000);
        device.EnterDeviceNameSearchDeviceTheConcentratorInDevice("Test1");
       }
    @Test
    public void SelectStatusOfTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheStatusOfTheConcentrator();
        Thread.sleep(2000);
        device.SelectOnTheStatusOfTheConcentrator();
    }
    @Test
    public void SelectDeviceModelOfTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheDeviceModelOfTheConcentrator();
        Thread.sleep(2000);
        device.SelectOnTheDeviceModelOfTheConcentrator();
    }
    @Test
    public void SelectRegionOfTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheRegionOfTheConcentrator();
        Thread.sleep(2000);
        device.SelectOnTheRegionOfTheConcentrator();
    }
    @Test
    public void SelectSideOfTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSideOfTheConcentrator();
        Thread.sleep(2000);
        device.SelectOnTheSideOfTheConcentrator();
    }
    @Test
    public void ResetTheFilterSOfTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.ClickOnTheSideOfTheConcentrator();
        Thread.sleep(2000);
        device.SelectOnTheSideOfTheConcentrator();
        Thread.sleep(2000);
        device.ClickOnTheResetOfTheConcentrator();
    }
    @Test
    public void DeleteTheConcentratorInDeviceTest() throws IOException, InterruptedException {
        device device = new device(driver);
        device.enterUsername("Chelsea");
        device.enterPassword("DNHc4&982!cjhDB");
        device.clickLogin();
        Thread.sleep(4000);
        device.clickOnTheDevice();
        Thread.sleep(1000);
        device.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device.SelectTheConcentratorInDevice();
        Thread.sleep(2000);
        device.SelectTheConcentratorForTheDeleteConcentrator();
        Thread.sleep(2000);
        device.ClickOnTheDeleteConcentrator();
        Thread.sleep(2000);
        // device.ClickOnTheSubmitDeleteTheDeviceModel();
    }


//
//    @AfterMethod
//    public void teardown() {
//        driver.quit();
//    }











}
