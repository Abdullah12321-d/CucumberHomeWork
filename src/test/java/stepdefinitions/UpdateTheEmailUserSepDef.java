package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AWAccountPage;
import pages.AWEditAccountPage;
import pages.AWPasswordPage;
import pages.AWSuccessPage;


public class UpdateTheEmailUserSepDef {

    AWPasswordPage AWPasswordPage;
    AWSuccessPage AWSuccessPage;
    @Given("the user is Navigating to Edit Information page")
    public void the_user_is_navigating_to_edit_information_page() throws InterruptedException {
        AWEditAccountPage AWEditAccountPage = new AWEditAccountPage();
        AWAccountPage AWAccountPage = new AWAccountPage();
        AWAccountPage.editaccont();
        AWEditAccountPage.assrtEditPage();
    }
    @When("the user Update the email")
    public void the_user_update_the_email() throws InterruptedException {
        AWEditAccountPage AWEditAccountPage = new AWEditAccountPage();
        AWEditAccountPage.editEmail("tramp@hotmail.com");
        AWEditAccountPage.continuebuttten();

    }
    @Then("the user see the  Success massge")
    public void the_user_see_the_success_massge() throws InterruptedException {
        AWSuccessPage AWSuccessPage = new AWSuccessPage();
        AWSuccessPage.assrtUpdated();


    }




}
