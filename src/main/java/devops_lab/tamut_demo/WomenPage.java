package devops_lab.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomenPage {

	WebDriver driver;

	@FindBy(partialLinkText = "Make a Scholarship Donation")
	private WebElement donationLink;

	@FindBy(partialLinkText = "Join Women for A&M-Texarkana")
	private WebElement joinLink;

	public WomenPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getDonationLink() {
		return donationLink;
	}

	public WebElement getJoinLink() {
		return joinLink;
	}

	public String getPageTitle() {
		return driver.getTitle();
	}
}
