package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AWHomePage;
import pages.AWSearchiPhonePage;
import pages.AWSuccessPage;

public class SearchForPhonesStepDef {




    @Given("the user is Navigating to home page")
    public void the_user_is_navigating_to_home_page() throws InterruptedException {
        AWSuccessPage AWSuccessPage = new AWSuccessPage();
        AWSuccessPage.navHomePage();


    }
    @When("Search for a iphone")
    public void search_for_a_iphone() throws InterruptedException {
        AWHomePage AWHomePage = new AWHomePage();
        AWHomePage.searchiPhonePage("iPhone");

    }
    @Then("the user see the imeg of the iphone")
    public void the_user_see_the_imeg_of_the_iphone() {
        AWSearchiPhonePage AWSearchiPhonePage = new AWSearchiPhonePage();
        AWSearchiPhonePage.assertIphone();


    }




}
