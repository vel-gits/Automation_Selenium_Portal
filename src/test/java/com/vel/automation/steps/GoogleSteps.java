package com.vel.automation.steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class GoogleSteps {

    WebDriver driver;
    WebDriverWait wait;

    @Given("I open Google")
    public void openGoogle() {

        ChromeOptions options = new ChromeOptions();
  
        
        options.addArguments("--start-maximized");
        options.addArguments("--disable-backgrounding-occluded-windows");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://www.google.com");
        demoPause(2); // 👀 let audience see Google page
    }

    @When("I search for {string}")
    public void searchFor(String text) {

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q"))
        );

        searchBox.sendKeys(text);
        searchBox.submit();
        demoPause(2); // 👀 let audience see Google page
        
        driver.quit();
    }

    @When("I click the first search result")
    public void clickFirstResult() {

        WebElement firstResult = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("h3")
                )
        );

        firstResult.click();
    }

    @Then("I should navigate to the result page")
    public void verifyNavigation() {

        wait.until(driver -> !driver.getTitle().isEmpty());

        String title = driver.getTitle();
        System.out.println("Navigated page title: " + title);

        assertTrue(title.length() > 0);

        driver.quit();
    }
    
    private void demoPause(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    
}
