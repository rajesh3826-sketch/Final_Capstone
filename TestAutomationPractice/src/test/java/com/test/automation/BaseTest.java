package com.test.automation;
import java.time.Duration;

import org.testng.annotations.Test;
import POM.POM_Implementation;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.AfterMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    POM_Implementation p;

    @DataProvider(name="formData")
    public Object[][] formData() throws IOException {

        FileInputStream fis = new FileInputStream(
        		"C:\\Users\\rajesh\\Downloads\\TestData.xlsx");

        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheetAt(0);

        int rows = sheet.getLastRowNum();

        Object[][] data = new Object[rows][4];

        for(int i=1;i<=rows;i++) {
            data[i-1][0] = sheet.getRow(i).getCell(0).toString();
            data[i-1][1] = sheet.getRow(i).getCell(1).toString();
            data[i-1][2] = sheet.getRow(i).getCell(2).toString();
            data[i-1][3] = sheet.getRow(i).getCell(3).toString();
        }

        wb.close();
        fis.close();

        return data;
    }

    @DataProvider(name = "searchdata")
    public Object[][] data() {
        return new Object[][] {
                { "Books" }
        };
    }

    @DataProvider(name = "paragraph")
    public Object[][] paragraphbox() {
        return new Object[][] {
                {
                        "My name is Rajesh",
                        "I am from Guntur,Andhra Pradesh",
                        "I completed my Graduation in CSE"
                        
                }
        };
    }

    @BeforeMethod
    public void beforeMethod() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
       
        p = new POM_Implementation(driver);
    }
    
    @Test(dataProvider = "formData", priority = 1)
    public void GUI_ELEMENTS(String name,
                             String email,
                             String phone,
                             String address)
            throws InterruptedException {

        p.fillForm(name, email, phone, address);
    }

    @Test(priority = 2)
    public void Radio_and_CheckButtons() throws InterruptedException {
        p.radio_checkbox();
    }

    @Test(priority = 3)
    public void uploadfiles() throws InterruptedException {
        p.upload();
    }

    @Test(priority = 4)
    public void Pagination_Table() throws InterruptedException {
        p.page_table();
    }

    @Test(dataProvider = "paragraph", priority = 5)
    public void Forms(String firstparagraph,
                      String secondparagraph,
                      String thirdparagraph)
            throws InterruptedException {

        p.forms(firstparagraph, secondparagraph, thirdparagraph);
    }

    @Test(dataProvider = "searchdata", priority = 6)
    public void Search(String searchitem) throws InterruptedException {
        p.search(searchitem);
    }

    @Test(priority = 7)
    public void Dynamicbutton() throws InterruptedException {
        p.dynamicbtn();
    }

    @Test(priority = 8)
    public void AlertsandPopups() throws InterruptedException {
        p.alertaccept();
    }

    @Test(priority = 9)
    public void window_Handling() throws InterruptedException {
        p.newtab();
    }

    @Test(priority = 10)
    public void multiple_windowHandling() throws InterruptedException {
        p.multiplewindow();
    }

    @Test(priority = 11)
    public void Mouse_Hover() throws InterruptedException {
        p.movetoelement();
    }

    @Test(priority = 12)
    public void DoubleClick() throws InterruptedException {
        p.doubleclick();
    }

    @Test(priority = 13)
    public void DragandDrop() throws InterruptedException {
        p.draganddrop();
    }

    @Test(priority = 14)
    public void Slider() throws InterruptedException {
        p.slider();
    }

    @Test(priority = 15)
    public void Scrolling_Dropdown() throws InterruptedException {
        p.scrolling_dropdown();
    }

    @Test(priority = 16)
    public void LaptopLinks() throws InterruptedException {
        p.links();
    }

    @Test(priority = 17)
    public void Broken_Links() throws Exception {
        p.broken_links();
    }

    @AfterMethod
    public void afterMethod() {

        if (driver != null) {
            driver.quit();
        }
    }
}