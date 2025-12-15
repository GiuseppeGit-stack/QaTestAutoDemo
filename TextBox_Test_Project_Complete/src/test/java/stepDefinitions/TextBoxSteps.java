package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.TextBoxPage;

import java.time.Duration;

import static org.junit.Assert.*;

public class TextBoxSteps {
    TextBoxPage textBoxPage;

    @Given("I navigate to {string} from Home")
    public void navigate_from_home(String section) {
        WebDriver driver = BaseClass.driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://demoqa.com/");

        // Rimuove banner pubblicitario
        try {
            js.executeScript("document.getElementById('fixedban')?.remove();");
        } catch (Exception e) {
            System.out.println("Banner già rimosso o non presente.");
        }

        // Clicca su "Elements" card
        WebElement elementsCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5[text()='Elements']/ancestor::div[@class='card mt-4 top-card']")



        ));
        js.executeScript("arguments[0].scrollIntoView(true);", elementsCard);
        js.executeScript("arguments[0].click();", elementsCard);

        // Aspetta che l’URL contenga “/elements”
        wait.until(ExpectedConditions.urlContains("/elements"));

        // Clicca sul menu "Text Box"
        WebElement sectionItem = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='" + section + "']")));
        js.executeScript("arguments[0].scrollIntoView(true);", sectionItem);
        js.executeScript("arguments[0].click();", sectionItem);

        // Ora puoi inizializzare la pagina
        textBoxPage = new TextBoxPage(driver);
    }

    @When("I enter Full Name {string}, Email {string}, Address {string}")
    public void enter_data(String name, String email, String address) {
        textBoxPage.setFullName(name);
        textBoxPage.setEmail(email);
        textBoxPage.setCurrentAddress(address);
        textBoxPage.submit();
    }

    @Then("I should see the name and email in the output")
    public void verify_output() {
        assertTrue(textBoxPage.getOutputName().contains("Mario Rossi"));
        assertTrue(textBoxPage.getOutputEmail().contains("mario@example.com"));
    }
}
