package DataDrivenTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class loginUsingDataProvider {
    WebDriver driver;

    @BeforeMethod
    public void openPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @DataProvider(name = "Logindata")

    public Object[][] loginDataProvider(){
        String[][] Data ={{"Admin","admin123","valid"},{"Admi","admin12","invalid"},{"Admin","admin12","invalid"},{"Admi","admin123","invalid"}};
        return Data;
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
