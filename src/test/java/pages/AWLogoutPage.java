package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWLogoutPage {
    public AWLogoutPage() {
        PageFactory.initElements(Driver.getDriver(), this);

    }
    @FindBy(xpath = "//*[@id='content']/h1")
    WebElement assertLogOut;

    public AWLogoutPage assertLogOutPage(){
        assert assertLogOut.isDisplayed();
      return new AWLogoutPage();

    }
}
