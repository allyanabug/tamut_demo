package devops_lab.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VisitUsPage {

	WebDriver driver;

	@FindBy(linkText = "Upcoming Events")
	private WebElement upcomingEventsLink;

	@FindBy(partialLinkText = "Schedule a Campus Tour")
	private WebElement scheduleTourLink;

	@FindBy(linkText = "Virtual Tour")
	private WebElement virtualTourLink;

	public VisitUsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getUpcomingEventsLink() {
		return upcomingEventsLink;
	}

	public WebElement getScheduleTourLink() {
		return scheduleTourLink;
	}

	public WebElement getVirtualTourLink() {
		return virtualTourLink;
	}

	public String getPageTitle() {
		return driver.getTitle();
	}
}