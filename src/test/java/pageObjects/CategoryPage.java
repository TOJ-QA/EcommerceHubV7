package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage extends BasePage {

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    public void clickLaptopsAndNotebooks() throws InterruptedException {
        safeClick(By.xpath("//a[normalize-space()='Laptops & Notebooks']"));
    }

    public void clickShowAll() {
        safeClick(By.xpath("//a[normalize-space()='Show All Laptops & Notebooks']"));
    }

    public void selectHPProduct() throws InterruptedException {
        safeClick(By.xpath("//a[normalize-space()='HP LP3065']"));
    }

    // Waits up to 10 seconds for a visible link, then clicks it
    private void safeClick(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .ignoring(StaleElementReferenceException.class)
            .ignoring(ElementNotInteractableException.class)
            .ignoring(ElementClickInterceptedException.class)
            .until(d -> {
                for (WebElement element : d.findElements(locator)) {
                    if (element.isDisplayed()) {
                        ((JavascriptExecutor) d).executeScript(
                            "arguments[0].scrollIntoView({block:'center'});", element);
                        element.click();
                        return true;
                    }
                }
                return false;
            });
    }
}