package devops_lab.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.JavascriptExecutor; // Import this
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestVisitUsPage {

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
	public void testVisitUs() throws InterruptedException {

		mainPage.hoverOverAbout();
		mainPage.clickVisitUs();

		VisitUsPage visitUsPage = new VisitUsPage(driver);

		assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed(), "Upcoming Events missing");
		assertTrue(visitUsPage.getScheduleTourLink().isDisplayed(), "Schedule Tour missing");
		assertTrue(visitUsPage.getVirtualTourLink().isDisplayed(), "Virtual Tour missing");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				visitUsPage.getUpcomingEventsLink());
		Thread.sleep(1500);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				visitUsPage.getScheduleTourLink());
		Thread.sleep(1500);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				visitUsPage.getVirtualTourLink());
		Thread.sleep(1500);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Visit Us tests completed.");
	}

}