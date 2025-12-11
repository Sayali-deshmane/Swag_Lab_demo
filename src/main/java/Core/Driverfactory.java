package Core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class Driverfactory {
    public static WebDriver driver;
    public static void initializebrowser(String browsername)
    {
        if(browsername.equalsIgnoreCase("chrome"))
        {
            driver =new ChromeDriver();
        }
        else if (browsername.equalsIgnoreCase("edge"))
        {
            driver=new EdgeDriver();
        }
        else if (browsername.equalsIgnoreCase("firefox"))
        {
            driver=new FirefoxDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
}
