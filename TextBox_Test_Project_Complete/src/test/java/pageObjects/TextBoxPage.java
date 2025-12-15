package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TextBoxPage {

    private WebDriver driver;

    @FindBy(id = "userName")
    WebElement fullName;

    @FindBy(id = "userEmail")
    WebElement email;

    @FindBy(id = "currentAddress")
    WebElement currentAddress;

    @FindBy(id = "submit")
    WebElement submitBtn;

    @FindBy(id = "name")
    WebElement outputName;

    @FindBy(id = "email")
    WebElement outputEmail;

    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setFullName(String name) {
        fullName.sendKeys(name);
    }

    public void setEmail(String mail) {
        email.sendKeys(mail);
    }

    public void setCurrentAddress(String address) {
        currentAddress.sendKeys(address);
    }

    public void submit() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        js.executeScript("arguments[0].click();", submitBtn);
    }

    public String getOutputName() {
        return outputName.getText();
    }

    public String getOutputEmail() {
        return outputEmail.getText();
    }
}
