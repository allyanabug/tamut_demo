package devops_lab.tamut_demo;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestWomenSearch {

	private WebDriver driver;
	private MainPage mainPage;

	@BeforeClass
	public void setupClass() {
		System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
	}

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		mainPage = new MainPage(driver);
		mainPage.open();
	}

	@Test
	public void testWomenPageSearch() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		mainPage.sendKeys2SearchBox("Women");

		Thread.sleep(2000);

		WebElement firstResult = driver.findElement(By.partialLinkText("Women"));
		assertTrue(firstResult.isDisplayed(), "Search result containing 'Women' not found");

		firstResult.click();

		WomenPage womenPage = new WomenPage(driver);

		wait.until(ExpectedConditions.visibilityOf(womenPage.getDonationLink()));

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				womenPage.getDonationLink());
		assertTrue(womenPage.getDonationLink().isDisplayed(), "Donation link is missing");
		Thread.sleep(1500);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				womenPage.getJoinLink());
		assertTrue(womenPage.getJoinLink().isDisplayed(), "Join link is missing");
		Thread.sleep(1500);

		String actualTitle = womenPage.getPageTitle();
		assertTrue(actualTitle.contains("Women for A&M-Texarkana"), "Title incorrect. Actual title: " + actualTitle);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("Test Case 4 Completed.");
	}
}