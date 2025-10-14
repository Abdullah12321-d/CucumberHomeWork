package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AWAccountPage;
import pages.AWLogoutPage;

public class LogOutStepDef {

    @When("the user log out from the web")
    public void the_user_log_out_from_the_web() throws InterruptedException {
        AWAccountPage AWAccountPage = new AWAccountPage();
        AWAccountPage.logOutClick();
    }

    @Then("the user see the  Account Log out massge")
    public void the_user_see_the_account_log_out_massge() {
        AWLogoutPage AWLogoutPage = new AWLogoutPage();
        AWLogoutPage.assertLogOutPage();

    }

}
