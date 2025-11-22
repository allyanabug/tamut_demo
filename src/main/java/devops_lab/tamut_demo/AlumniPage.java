package devops_lab.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlumniPage {

	WebDriver driver;

	@FindBy(partialLinkText = "Order Alumni Brick")
	private WebElement orderBrickLink;

	@FindBy(partialLinkText = "Join the Alumni Association")
	private WebElement joinAssocLink;

	@FindBy(partialLinkText = "Update Alumni Information")
	private WebElement updateInfoLink;

	@FindBy(partialLinkText = "Women for A&M-Texarkana")
	private WebElement womenLink;

	public AlumniPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrderBrickLink() {
		return orderBrickLink;
	}

	public WebElement getJoinAssocLink() {
		return joinAssocLink;
	}

	public WebElement getUpdateInfoLink() {
		return updateInfoLink;
	}

	public WebElement getWomenLink() {
		return womenLink;
	}

	public void clickWomenLink() {
		womenLink.click();
	}
}