package DataDrivenTest;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

public class ReadingExcel {
    WebDriver driver;

    @BeforeMethod
    public void openPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void readExcelFile() throws IOException {
        FileInputStream file = new FileInputStream("C:\\Users\\Acer\\IdeaProjects\\DataDrivenFramework1\\testData\\Book3.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet =workbook.getSheet("Sheet1");
        int totalrows = sheet.getLastRowNum();
        int total_coloums =sheet.getRow(0).getLastCellNum();
        System.out.println("total raw count"+ totalrows);
        System.out.println("total coloumn count"+ total_coloums);


        for (int r=0;r <= totalrows;r=r+1) {
            XSSFRow curunt= sheet.getRow(r);

            for (int c = 0; c < total_coloums; c = c + 1) {
                XSSFCell CURUNTCELL =curunt.getCell(c);
                String cellvalue = CURUNTCELL.toString();
                System.out.print(cellvalue+ "   ");
            }
            System.out.println();
        }
    }
    @DataProvider(name= "Logindata")
    public Object[][] get_excel_data() throws IOException {
            FileInputStream file = new FileInputStream("C:\\Users\\Acer\\IdeaProjects\\DataDrivenFramework1\\testData\\Book3.xlsx");
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet sheet =workbook.getSheet("Sheet1");
            int totalrows = sheet.getLastRowNum();
            int total_coloums =sheet.getRow(0).getLastCellNum();
            System.out.println("total raw count"+ totalrows);
            System.out.println("total coloumn count"+ total_coloums);


            String[][] teatData = new String[totalrows][total_coloums];

            for (int r=1 ;r <= totalrows;r=r+1) {
            for (int c = 0; c < total_coloums; c = c + 1) {
                teatData[r-1][c] =sheet.getRow(r).getCell(c).toString();
            }
        }
        return teatData;


    }
    @Test(dataProvider ="Logindata")
    public void LoginWithBothCorrect(String Uname ,String pass,String vali) {

       WebElement username = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
       username.sendKeys(Uname);
       WebElement password = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
       password.sendKeys(pass);
       WebElement clickbutton = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
        clickbutton.click();

       boolean url =driver.getCurrentUrl().contains("dashboard");

        if (vali.equals("valid")) {
            Assert.assertTrue(url, "sucsses");
        }
        else{
           Assert.assertFalse(url, "fail");
        }


   }


}
