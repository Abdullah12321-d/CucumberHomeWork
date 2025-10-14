package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AWAccountPage;
import pages.AWHomePage;
import pages.AWPasswordPage;
import pages.AWSuccessPage;
import utilites.ConfigReader;

public class UpdatePasswordStepDef {

    @Given("the user is Navigating to password page")
    public void the_user_is_navigating_to_password_page() throws InterruptedException {
        AWPasswordPage AWPasswordPage = new AWPasswordPage();
        AWAccountPage AWAccountPage = new AWAccountPage();
        AWHomePage AWHomePage = new AWHomePage();

//        homePage.accountPageNav();
        AWAccountPage.navPassword();
        AWPasswordPage.assertPassWordPage();
    }

    @When("the user Update the password")
    public void the_user_update_the_password() {
        AWPasswordPage AWPasswordPage = new AWPasswordPage();
        AWPasswordPage.changPassword(ConfigReader.getProperty("aw_upPassword"));
        AWPasswordPage.confirmPassword(ConfigReader.getProperty("aw_upPassword"));
        AWPasswordPage.continueButton();

    }
    @Then("the user see the password has been successfully updated massage")
    public void the_user_see_the_password_has_been_successfully_updated_massage() throws InterruptedException {
        AWSuccessPage AWSuccessPage = new AWSuccessPage();
        AWSuccessPage.assrtUpdatedPassword();
        AWSuccessPage.navHomePage();
    }



}
