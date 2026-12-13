package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AffiliatePage extends BasePage {

    public AffiliatePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToAffiliateForm() throws InterruptedException {
        // Wait for login to finish before clicking anything
        getWait().until(ExpectedConditions.titleIs("My Account"));
        safeClick(By.xpath("//a[normalize-space()='Affiliate']"));
    }

    public void fillAffiliateDetails(String company, String website, String tax, String chequeName)
            throws InterruptedException {
        type(By.id("input-company"), company);
        type(By.id("input-website"), website);
        type(By.id("input-tax"), tax);
        type(By.id("input-cheque"), chequeName);
        safeClick(By.xpath("//button[normalize-space()='Continue']"));
    }

    public boolean isAffiliateAdded() {
        try {
            getWait().until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@class='alert alert-success alert-dismissible']")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Waits up to 10 seconds, retrying if the page redraws
    private WebDriverWait getWait() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.ignoring(StaleElementReferenceException.class)
            .ignoring(ElementNotInteractableException.class)
            .ignoring(ElementClickInterceptedException.class);
        return wait;
    }

    private void scrollTo(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element);
    }

    private void safeClick(By locator) {
        getWait().until(d -> {
            WebElement element = d.findElement(locator);
            scrollTo(element);
            element.click();
            return true;
        });
    }

    private void type(By locator, String text) {
        getWait().until(d -> {
            WebElement element = d.findElement(locator);
            scrollTo(element);
            element.clear();
            element.sendKeys(text);
            return true;
        });
    }
}