package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CategoryPage;
import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.LoginPage;
import pageObjects.ProductPage;
import testBase.BaseClass;

public class TC04_CompletePurchase extends BaseClass {

    @Test(
        groups = { "sanity", "regression" },
        retryAnalyzer = utilities.RetryAnalyzer.class
    )
    public void testCompletePurchase() {

        log.info("===== TC04_CompletePurchase STARTED =====");

        try {
            // Start logged out, even on a retry
            getDriver().manage().deleteAllCookies();
            getDriver().navigate().refresh();

            // Step 1: Choose a product
            CategoryPage cp = new CategoryPage(getDriver());
            log.info("Opening Laptops & Notebooks");
            cp.clickLaptopsAndNotebooks();
            cp.clickShowAll();
            Thread.sleep(500);
            log.info("Selecting HP product");
            cp.selectHPProduct();

            // Step 2: Add to cart
            ProductPage pp = new ProductPage(getDriver());
            log.info("Adding product to cart");
            pp.setDeliveryDate();
            pp.clickAddToCart();
            log.info("Proceeding to checkout");
            pp.clickCheckout();

            // Step 3: Log in at checkout
            CheckoutPage cop = new CheckoutPage(getDriver());
            log.info("Clicking Login on checkout page");
            cop.clickLogin();

            LoginPage lp = new LoginPage(getDriver());
            lp.setEmail("sid@cloudberry.services");
            lp.setPwd("Test123");
            lp.clickLogin();

            // Step 4: Complete checkout
            log.info("Completing checkout");
            cop.completeCheckout();

            // Step 5: Check the order
            ConfirmationPage confirmationPage = new ConfirmationPage(getDriver());
            boolean orderStatus = confirmationPage.isOrderPlaced();
            log.info("Order placement status: {}", orderStatus);

            try {
                Assert.assertTrue(orderStatus, "Order placement failed!");
                log.info("Assertion PASSED: Order placed successfully");
            } catch (AssertionError ae) {
                log.error("Assertion FAILED: Order was not placed", ae);
                captureScreen("TC04_CompletePurchase");
                throw ae;
            }

        } catch (InterruptedException ie) {
            log.error("Thread interrupted in TC04_CompletePurchase", ie);
            captureScreen("TC04_CompletePurchase_INTERRUPTED");
            Thread.currentThread().interrupt();
            throw new RuntimeException(ie);

        } catch (Exception e) {
            log.error("Unexpected error in TC04_CompletePurchase", e);
            captureScreen("TC04_CompletePurchase_EXCEPTION");
            throw e;

        } finally {
            log.info("===== TC04_CompletePurchase FINISHED =====");
        }
    }
}