package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.NoSuchElementException;

public class Loginpage {
    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement Username;
    @FindBy(xpath = "(//input[contains(@class,'input_error form')])[2]")
    private WebElement password;
    @FindBy(xpath = "//input[@type='submit']")
    private WebElement login;
    @FindBy(xpath="//h3[contains(text(),'Username and password do not match')]")
    private WebElement login_error;
    public Loginpage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void enter_username(String username)
    {
        Username.sendKeys(username);
    }
    public void enter_password(String pass)
    {
        password.sendKeys(pass);
    }
    public void  clicklogin()
    {
        login.click();
    }
    public boolean islogin()
    {
        boolean flag = false;
        try
        {
            flag = login_error.isDisplayed();
        }
        catch(NoSuchElementException e)
            {
                System.out.println("Login Error");
            }
        return flag;
    }
}
//public boolean getSwagLabLoginPageLoginFailedErrorMsgVisible()
//{
//    boolean result=false;
//    try
//    {
//        result=loginFailedErrorMsg.isDisplayed();
//    }
//    catch (org.openqa.selenium.NoSuchElementException e)
//    {
//        System.out.println("Element not found");
//    }
//    return result;
//}
