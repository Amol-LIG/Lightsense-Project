package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class devicetest1 {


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
    public void ClickOnTheAddTheGatewayTest() throws IOException, InterruptedException {
        device1 device1=new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();;
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
        device1.clickOnTheAddGateway();
        Thread.sleep(2000);
        device1.ClickOnTheDeviceModelInAddGateway();
        Thread.sleep(2000);
        device1.SelectTheDeviceModelInAddGateway();
        Thread.sleep(2000);
        device1.EnterTheNameOnTheInAddGateway("Test1");
        Thread.sleep(2000);
        device1.EnterTheUIDOnTheInAddGateway("00000043554");
        Thread.sleep(2000);
        device1.ClickOnTheStatusInAddGateway();
        Thread.sleep(2000);
        device1.SelectTheStatusInAddGateway();
        Thread.sleep(2000);
        device1.ClickSubmitOnTheInAddGateway();
    }
    @Test
    public void EditTheAddTheGatewayTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
device1.ClickEditTheInAddGateway();
        Thread.sleep(2000);
        device1.ClearEnterTheNameOnTheInAddGateway();
        Thread.sleep(2000);
        device1.EnterTheNameOnTheInAddGateway("Test1");
        Thread.sleep(2000);
        device1.ClickSubmitOnTheInAddGateway();
    }
    @Test
    public void SearchTheDeviceTheAddTheGatewayTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
        device1.ClickOnTheSearchDeviceTheGatewayInDevice();
        Thread.sleep(3000);
        device1.EnterDeviceNameSearchDeviceTheGatewayInDevice("Test1");
    }
    @Test
    public void SelectStatusOfTheTheGatewayTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
        device1.ClickOnTheStatusOfTheGateway();
        Thread.sleep(2000);
        device1.SelectTheStatusInAddGateway();
    }
    @Test
    public void SelectDeviceModelOfTheTheGatewayTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
        device1.ClickOnTheDeviceModelOfTheGateway();
        Thread.sleep(2000);
        device1.SelectTheDeviceModelInAddGateway();
    }
    @Test
    public void SelectTheSideOfTheTheGatewayTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
        device1.ClickOnTheSideOfTheGateway();
        Thread.sleep(2000);
        device1.SelectOnTheSideOfTheGateway();
    }
    @Test
    public void ResetTheGatewayFilterTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(2000);
        device1.ClickOnTheStatusOfTheGateway();
        Thread.sleep(2000);
        device1.SelectTheStatusInAddGateway();
        Thread.sleep(3000);
        device1.ClickOnTheResetOfTheGateway();
    }
    @Test
    public void DeleteTheGatewayTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.clickOnTheGateway();
        Thread.sleep(3000);
        device1.SelectTheDeviceForDeleteInGateway();
        Thread.sleep(2000);
        device1.ClickOnTheDeleteInGateway();
        Thread.sleep(3000);
       // device1.ClickOnTheSubmitDeleteTheGateway();
    }
    @Test
    public void AddTheWhetherStationTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheAddWhetherStationInDevice();
        Thread.sleep(2000);
        device1.ClickOnTheAddDeviceModelInWhetherStationInDevice();
        Thread.sleep(2000);
        device1.SelectTheAddDeviceModelInWhetherStationInDevice();
        Thread.sleep(2000);
        device1.EnterTheNameInWhetherStation("Test11");
        Thread.sleep(2000);
        device1.EnterTheUIDInWhetherStation("00000034434355");
        Thread.sleep(2000);
        device1.EnterTheSensorAddressInWhetherStation("3");
        Thread.sleep(2000);
        device1.ClickOnTypeInWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnTypeInWhetherStation();
        Thread.sleep(2000);
        device1.ClickOnStatusInWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnStatusInWhetherStation();
        Thread.sleep(2000);
        device1.ClickSubmitInWhetherStation();
    }
    @Test
    public void EditTheWhetherStationTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickEditInWhetherStation();
        Thread.sleep(2000);
device1.ClearEnterTheNameInWhetherStation();
        Thread.sleep(2000);
        device1.EnterTheNameInWhetherStation("Test11");
        Thread.sleep(2000);
        device1.ClickSubmitInWhetherStation();
    }
    @Test
    public void SearchTheDeviceInWhetherStationTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSearchDeviceTheGatewayInDevice();
        Thread.sleep(3000);
        device1.EnterDeviceNameSearchDeviceTheGatewayInDevice("Test1");
    }
    @Test
    public void DeleteTheInWhetherStationTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.SelectTheDeviceForTheDeleteWhetherStation();
        Thread.sleep(2000);
        device1.ClickOnTheDeleteWhetherStation();
        Thread.sleep(2000);
       // device1.ClickOnTheSubmitDeleteWhetherStation();
    }
    @Test
    public void SelectStatusOfTheWhetherStationInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheStatusOfTheWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnTheStatusOfTheWhetherStation();
    }
    @Test
    public void SelectDeviceModelOfTheWhetherStationInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheDeviceModelOfTheWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnTheDeviceModelOfTheWhetherStation();
    }
    @Test
    public void SelectRegionOfTheWhetherStationInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheRegionOfTheWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnTheRegionOfTheWhetherStation();
    }
    @Test
    public void SelectSideOfTheWhetherStationInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSideOfTheWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnTheSideOfTheWhetherStation();
    }
    @Test
    public void ResetTheFilterSOfTheWhetherStationInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheWhetherStationInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSideOfTheWhetherStation();
        Thread.sleep(2000);
        device1.SelectOnTheSideOfTheWhetherStation();
        Thread.sleep(2000);
        device1.ClickOnTheResetOfTheWhetherStation();
    }
    @Test
    public void AddThePowerCabinetInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(2000);
        device1.ClickOnTheAddpowercabinetInDevice();
        Thread.sleep(2000);
device1.ClickOnTheDeviceModelInAddpowercabinet();
        Thread.sleep(2000);
device1.SelectTheDeviceModelInAddpowercabinet();
        Thread.sleep(2000);
device1.EnterTheNameInAddpowercabinet("Test22");
        Thread.sleep(2000);
        device1.EnterTheIDInAddpowercabinet("000004345344");
        Thread.sleep(2000);
        device1.ClickOnTheStatusInAddpowercabinet();
        Thread.sleep(2000);
        device1.SelectTheStatusInAddpowercabinet();
        Thread.sleep(2000);
        device1.ClickOnSubmitInAddpowercabinet();
    }
    @Test
    public void EditThePowerCabinetInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(2000);
device1.ClickOnEditInpowercabinet();
        Thread.sleep(2000);
        device1.ClearEnterTheNameInAddpowercabinet();
        Thread.sleep(2000);
        device1.EnterTheNameInAddpowercabinet("Test22");
        Thread.sleep(2000);
        device1.ClickOnSubmitInAddpowercabinet();
    }
    @Test
    public void SearchDeviceThePowerCabinetTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.ClickOnSearchInpowercabinet();
        Thread.sleep(2000);
        device1.EnterDeviceNameSearchInpowercabinet("Test22");
    }
    @Test
    public void DeleteThePowerCabinetTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.SelectDeviceInDeletepowercabinet();
        Thread.sleep(2000);
        device1.ClickOnInDeletepowercabinet();
        Thread.sleep(2000);
      //  device1.ClickOnSubmitInDeletepowercabinet();

    }
    @Test
    public void SelectStatusOfThePowerCabinetFilterInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheStatusOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheStatusOfThePowerCabinet();
    }
    @Test
    public void SelectDeviceModelOfThePowerCabinetFilterInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheDeviceModelOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheDeviceModelOfThePowerCabinet();
    }
    @Test
    public void SelectRegionOfThePowerCabinetFilterInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheRegionOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheRegionOfThePowerCabinet();
    }
    @Test
    public void SelectSideOfThePowerCabinetFilterInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSideOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheSideOfThePowerCabinet();
    }
    @Test
    public void ResetTheFilterSOfThePowerCabinetFilterInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnThepowercabinetInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSideOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheSideOfThePowerCabinet();
        Thread.sleep(2000);
        device1.ClickOnTheResetOfThePowerCabinet();
    }
    @Test
    public void AddTheSwitchandDetectionInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(2000);
        device1.ClickOnTheAddSwitchandDetection();
        Thread.sleep(2000);
        device1.ClickOnTheDeviceModelInAddpowercabinet();
        Thread.sleep(2000);
        device1.SelectTheDeviceModelInAddpowercabinet();
        Thread.sleep(2000);
        device1.EnterTheNameOfAddSwitchandDetection("Test33");
       Thread.sleep(2000);
        device1.EnterTheIDOfAddSwitchandDetection("00000334865");
        Thread.sleep(2000);
        device1.EnterTheLocationOfAddSwitchandDetection("25");
        Thread.sleep(2000);
        device1.ClickOnTheStatusAddSwitchandDetection();
        Thread.sleep(2000);
        device1.SelectTheStatusAddSwitchandDetection();
        Thread.sleep(2000);
        device1.ClickOnTheSubmitAddSwitchandDetection();
    }
    @Test
    public void EditTheSwitchandDetetctionInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(2000);
        device1.ClickOnTheEditAddSwitchandDetection();
        Thread.sleep(3000);
        device1.ClearEnterTheIDOfAddSwitchandDetection();
        Thread.sleep(2000);
        device1.AgainEnterTheIDOfAddSwitchandDetection("000054635454");
        Thread.sleep(2000);
        device1.ClickOnTheSubmitAddSwitchandDetection();
    }
    @Test
    public void SearchDeviceTheSwitchandDetectionTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(3000);
        device1.ClickOnSearchInpowercabinet();
        Thread.sleep(2000);
        device1.EnterDeviceNameSearchInpowercabinet("Test33");
    }
    @Test
    public void DeleteTheSwitchandDetectionTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(3000);
        device1.SelectDeviceInDeletepowercabinet();
        Thread.sleep(2000);
        device1.ClickOnInDeletepowercabinet();
        Thread.sleep(2000);
        //  device1.ClickOnSubmitInDeletepowercabinet();

    }
    @Test
    public void SelectStatusOfTheSwitchandDetectionInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(3000);
        device1.ClickOnTheStatusOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheStatusOfThePowerCabinet();
    }
    @Test
    public void SelectDeviceModelOfTheSwitchandDetectionInDeviceTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(3000);
        device1.ClickOnTheDeviceModelOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheDeviceModelOfThePowerCabinet();
    }

    @Test
    public void ResetTheFilterSOfTheSwitchandDetectionTest() throws IOException, InterruptedException {
        device1 device1 = new device1(driver);
        device1.enterUsername("Chelsea");
        device1.enterPassword("DNHc4&982!cjhDB");
        device1.clickLogin();
        Thread.sleep(4000);
        device1.clickOnTheDevice();
        Thread.sleep(1000);
        device1.clickOnTheDeviceInDevice();
        Thread.sleep(3000);
        device1.ClickOnTheSwitchandDetection();
        Thread.sleep(3000);
        device1.ClickOnTheDeviceModelOfThePowerCabinet();
        Thread.sleep(2000);
        device1.SelectOnTheDeviceModelOfThePowerCabinet();
        Thread.sleep(2000);
        device1.ClickOnTheResetOfThePowerCabinet();
    }



    @AfterMethod
    public void teardown() {
        driver.quit();
    }










}
