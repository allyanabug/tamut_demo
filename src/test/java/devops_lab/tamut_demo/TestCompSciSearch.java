package devops_lab.tamut_demo;

import static org.testng.Assert.assertTrue;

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
import java.time.Duration;

public class TestCompSciSearch {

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
	public void testComputerScienceSearch() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		mainPage.sendKeys2SearchBox("Computer Science");

		Thread.sleep(2000);

		WebElement firstResult = driver.findElement(By.partialLinkText("Computer Science"));

		assertTrue(firstResult.isDisplayed(), "Search result for Computer Science not found");

		firstResult.click();

		CompSciPage compSciPage = new CompSciPage(driver);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				compSciPage.getAccreditationLink());
		assertTrue(compSciPage.getAccreditationLink().isDisplayed(), "Accreditation link missing");
		Thread.sleep(1000);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				compSciPage.getFacultyLink());
		assertTrue(compSciPage.getFacultyLink().isDisplayed(), "Faculty link missing");
		Thread.sleep(1000);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				compSciPage.getApplyHereLink());
		assertTrue(compSciPage.getApplyHereLink().isDisplayed(), "Apply Here link missing");
		Thread.sleep(1000);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				compSciPage.getVisitUsLink());
		assertTrue(compSciPage.getVisitUsLink().isDisplayed(), "Visit Us link missing (on Comp Sci page)");
		Thread.sleep(1000);

		compSciPage.clickVisitUs();

		VisitUsPage visitUsPage = new VisitUsPage(driver);

		wait.until(ExpectedConditions.visibilityOf(visitUsPage.getUpcomingEventsLink()));

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				visitUsPage.getUpcomingEventsLink());
		assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed(), "Upcoming Events link missing");
		Thread.sleep(1000);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				visitUsPage.getScheduleTourLink());
		assertTrue(visitUsPage.getScheduleTourLink().isDisplayed(), "Schedule a Campus Tour link missing");
		Thread.sleep(1000);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				visitUsPage.getVirtualTourLink());
		assertTrue(visitUsPage.getVirtualTourLink().isDisplayed(), "Virtual Tour link missing");
		Thread.sleep(1000);

		assertTrue(visitUsPage.getPageTitle().contains("Visit Us"), "Page title incorrect");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("Test Case 2 Completed.");
	}
}
