package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.ConfigReader;
import utilites.Driver;

public class AWEditAccountPage {
    public AWEditAccountPage(){
        PageFactory.initElements(Driver.getDriver(), this);
    }
    @FindBy(xpath = "//input[@type='email']")
    private WebElement emailPlaceHolder;

    @FindBy(tagName = "h1")
    private WebElement assrtMyAccountInformation;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement continueButtten;


    public AWEditAccountPage assrtEditPage() throws InterruptedException {
        Assert.assertEquals(assrtMyAccountInformation.getText(),"My Account Information");
        Thread.sleep(3000);
        return this;
    }


    public AWEditAccountPage editEmail(String emailPlaceHolder) throws InterruptedException {
        this.emailPlaceHolder.clear();
        this.emailPlaceHolder.sendKeys(ConfigReader.getProperty("aw_upemail"));
        Thread.sleep(3000);
        return this;
    }


    public AWSuccessPage continuebuttten(){
        this.continueButtten.click();
        return new AWSuccessPage();


    }

}
