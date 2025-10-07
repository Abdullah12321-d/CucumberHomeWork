package stepdefinitions;

import io.cucumber.java.en.Then;
import utilites.Driver;

public class CommonStepDef {

    @Then("close browser")
    public void close_browser() {
        Driver.closeDriver();
    }

}
