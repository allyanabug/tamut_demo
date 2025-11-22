package devops_lab.tamut_demo;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestAlumniNav {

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
	public void testAlumniToWomenPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		mainPage.clickAlumniFriends();
		AlumniPage alumniPage = new AlumniPage(driver);

		wait.until(ExpectedConditions.visibilityOf(alumniPage.getOrderBrickLink()));

		assertTrue(alumniPage.getOrderBrickLink().isDisplayed(), "Order Alumni Brick link missing");
		assertTrue(alumniPage.getJoinAssocLink().isDisplayed(), "Join Alumni Association link missing");
		assertTrue(alumniPage.getUpdateInfoLink().isDisplayed(), "Update Alumni Info link missing");
		assertTrue(alumniPage.getWomenLink().isDisplayed(), "Women for A&M-Texarkana link missing on Alumni page");

		alumniPage.clickWomenLink();

		WomenPage womenPage = new WomenPage(driver);

		wait.until(ExpectedConditions.visibilityOf(womenPage.getDonationLink()));

		assertTrue(womenPage.getDonationLink().isDisplayed(), "Donation link missing");
		assertTrue(womenPage.getJoinLink().isDisplayed(), "Join link missing");
		assertTrue(womenPage.getPageTitle().contains("Women for A&M-Texarkana"), "Page title incorrect");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("Test Case 5 Completed.");
	}
}
