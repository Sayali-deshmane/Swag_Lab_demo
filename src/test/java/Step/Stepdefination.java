package Step;

import Core.Driverfactory;
import Core.UtilityClass;
import Pages.Homepage;
import Pages.Loginpage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;


public class Stepdefination {
    Loginpage login=new Loginpage(Driverfactory.driver);
    Homepage home=new Homepage(Driverfactory.driver);
    @Given("user is on login page")
    public void user_is_on_login_page() throws IOException {
        String urlvalue= UtilityClass.getPFData("URL");
        Driverfactory.driver.get(urlvalue);

    }
    @When("user enter username {string}")
    public void user_enter_username(String uskey) throws IOException {
        String unvalue = UtilityClass.getPFData(uskey);
        login.enter_username(unvalue);
    }
    @When("user enter password {string}")
    public void user_enter_password(String passkey) throws IOException {
        String passvalue = UtilityClass.getPFData(passkey);
        login.enter_password(passvalue);
    }


    @When("user click on login button")
    public void user_click_on_login_button()
    {
        login.clicklogin();
    }
    @Then("swag page should be visible with logo text {string}")
    public void swag_page_should_be_visible_with_logo_text(String logotext) {
        String logtext = home.checklogo();
        Assert.assertEquals(logtext, logotext, "logo is wrong");

    }
    @When("wait for {int} second")
    public void wait_for_second(Integer timeInSec) throws InterruptedException
    {
        Thread.sleep(timeInSec*1000);
    }
    @And("User enter wrong password {string}")
    public void userEnterWrongPassword(String inpassword) throws IOException {
        String invalid=UtilityClass.getPFData(inpassword);
        login.enter_password(invalid);
    }

    @When("user click on login button application")
    public void user_click_on_login_button_swag()
    {
        login.clicklogin();
    }

    @Then("application throw error message")
    public void application_throw_error_message() {
     boolean res=login.islogin();
     Assert.assertTrue(res,"Failed- login or password is wrong");
    }



}







