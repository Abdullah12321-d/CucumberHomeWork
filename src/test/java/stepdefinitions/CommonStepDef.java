package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.AWAccountPage;
import pages.AWHomePage;
import pages.AWLoginPage;
import utilites.ConfigReader;
import utilites.Driver;

import java.time.Duration;

public class CommonStepDef {





    @Then("close browser")
    public void close_browser() {
        Driver.closeDriver();
    }


    @Given("user Navigate to awesomeqa web and login with same account")
    public void userNavigateToAwesomeqaWebAndLoginWithSameAccount() throws InterruptedException {
        AWHomePage AWHomePage = new AWHomePage();
        AWLoginPage AWLoginPage = new AWLoginPage();

        Driver.getDriver().get(ConfigReader.getProperty("aw_url"));
        AWHomePage.myAccount();
        AWHomePage.loginClick();


        Thread.sleep(4000);




        try {
            WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(5));

            AWLoginPage.enterLogEamil(ConfigReader.getProperty("aw_email"));
            AWLoginPage.enterLogPassword(ConfigReader.getProperty("aw_Password"));
            AWLoginPage.clickLogin();

            if (waitForError(wait, AWLoginPage)) {

                AWLoginPage.emailAddress.clear();
                AWLoginPage.password.clear();
                AWLoginPage.enterLogEamil(ConfigReader.getProperty("aw_upemail"));
                AWLoginPage.enterLogPassword(ConfigReader.getProperty("aw_Password"));
                AWLoginPage.clickLogin();

                if (waitForError(wait, AWLoginPage)) {

                    AWLoginPage.emailAddress.clear();
                    AWLoginPage.password.clear();
                    AWLoginPage.enterLogEamil(ConfigReader.getProperty("aw_upemail"));
                    AWLoginPage.enterLogPassword(ConfigReader.getProperty("aw_upPassword"));
                    AWLoginPage.clickLogin();
                }
                    if (waitForError(wait, AWLoginPage)){
                        AWLoginPage.emailAddress.clear();
                        AWLoginPage.password.clear();
                        AWLoginPage.enterLogEamil(ConfigReader.getProperty("aw_email"));
                        AWLoginPage.enterLogPassword(ConfigReader.getProperty("aw_upPassword"));
                        AWLoginPage.clickLogin();

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


    }




    private boolean waitForError(WebDriverWait wait, AWLoginPage AWLoginPage) {
        try {
            wait.until(ExpectedConditions.visibilityOf(AWLoginPage.loginError));
            String msg = AWLoginPage.loginError.getText().toLowerCase();
            return msg.contains("email")|| msg.contains("e-mail") ||msg.contains("invalid");
        } catch (Exception e) {

            return false;
        }

        }


    @Then("the user see the My Account header")
    public void theUserSeeTheMyAccountHeader() {
        AWAccountPage AWAccountPage = new AWAccountPage();
        AWAccountPage.assertMyAccount();

    }


    @Given("user visits {string}")
    public void userVisits(String url) {
        Driver.getDriver().get(url);
    }


    @Given("user viset https:\\/\\/claruswaysda.github.io\\/signIn.html")
    public void user_viset_https_claruswaysda_github_io_sign_in_html() {
      Driver.getDriver().get("https://claruswaysda.github.io/signIn.html");
    }
}
