package devops_lab.tamut_demo;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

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

public class TestAcademicsNav {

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
	public void testAcademicsToCompSci() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		mainPage.clickAcademics();

		AcademicsPage academicsPage = new AcademicsPage(driver);

		wait.until(ExpectedConditions.visibilityOf(academicsPage.getUndergradLink()));

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				academicsPage.getUndergradLink());
		assertTrue(academicsPage.getUndergradLink().isDisplayed(), "Undergraduate Programs link missing");
		Thread.sleep(500);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				academicsPage.getGraduateLink());
		assertTrue(academicsPage.getGraduateLink().isDisplayed(), "Graduate Programs link missing");
		Thread.sleep(500);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				academicsPage.getDoctorateLink());
		assertTrue(academicsPage.getDoctorateLink().isDisplayed(), "Doctorate Program link missing");
		Thread.sleep(500);

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				academicsPage.getOnlineLink());
		assertTrue(academicsPage.getOnlineLink().isDisplayed(), "Online Programs link missing");
		Thread.sleep(500);

		WebElement learnMoreBtn = academicsPage.getCompSciLearnMoreLink();
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", learnMoreBtn);
		Thread.sleep(1500);

		learnMoreBtn.click();

		CompSciPage compSciPage = new CompSciPage(driver);

		wait.until(ExpectedConditions.visibilityOf(compSciPage.getAccreditationLink()));

		assertTrue(compSciPage.getAccreditationLink().isDisplayed());
		assertTrue(compSciPage.getFacultyLink().isDisplayed());
		assertTrue(compSciPage.getApplyHereLink().isDisplayed());

		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
				compSciPage.getVisitUsLink());
		assertTrue(compSciPage.getVisitUsLink().isDisplayed(), "Visit Us link missing on Comp Sci page");
		Thread.sleep(1000);

		compSciPage.clickVisitUs();

		VisitUsPage visitUsPage = new VisitUsPage(driver);
		wait.until(ExpectedConditions.visibilityOf(visitUsPage.getUpcomingEventsLink()));

		assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed());
		assertTrue(visitUsPage.getScheduleTourLink().isDisplayed());
		assertTrue(visitUsPage.getVirtualTourLink().isDisplayed());
		assertTrue(visitUsPage.getPageTitle().contains("Visit Us"));

		Thread.sleep(2000);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("Test Case 3 Completed.");
	}
}
