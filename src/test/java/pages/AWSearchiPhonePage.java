package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWSearchiPhonePage {
    public AWSearchiPhonePage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }


    @FindBy(xpath = "//img[@title='iPhone']")
    private WebElement assertItem;
    public AWSearchiPhonePage assertIphone(){

        Assert.assertTrue(assertItem.isDisplayed());
        return this;
    }
}
