package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilites.Driver;

public class AWPasswordPage {
    public AWPasswordPage(){
        PageFactory.initElements(Driver.getDriver(), this);

    }
    @FindBy(tagName = "h1")
    private WebElement headr1;
     @FindBy(id = "input-password")
    private WebElement password;
     @FindBy(id = "input-confirm")
    private WebElement confirm;
     @FindBy(xpath = "//input[@value='Continue']")
    private WebElement continueBtn;


     public AWPasswordPage assertPassWordPage(){
         Assert.assertEquals("Change Password",headr1.getText());
         return this;
     }

public AWPasswordPage changPassword(String password){
        this.password.sendKeys(password);
         return this;
     }

public AWPasswordPage confirmPassword(String confirm){
        this.confirm.sendKeys(confirm);
         return this;
     }

public AWSuccessPage continueButton(){
        this.continueBtn.click();
         return new AWSuccessPage();
     }






}
