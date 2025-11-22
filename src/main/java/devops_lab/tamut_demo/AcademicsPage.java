package devops_lab.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AcademicsPage {

	WebDriver driver;

	@FindBy(linkText = "Undergraduate Programs")
	private WebElement undergradLink;

	@FindBy(linkText = "Graduate Programs")
	private WebElement graduateLink;

	@FindBy(linkText = "Doctorate Program")
	private WebElement doctorateLink;

	@FindBy(linkText = "Online Programs")
	private WebElement onlineLink;

	@FindBy(xpath = "//*[contains(text(),'Computer Science')]/following::a[contains(text(),'Learn More')][1]")
	private WebElement compSciLearnMoreLink;

	public AcademicsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getUndergradLink() {
		return undergradLink;
	}

	public WebElement getGraduateLink() {
		return graduateLink;
	}

	public WebElement getDoctorateLink() {
		return doctorateLink;
	}

	public WebElement getOnlineLink() {
		return onlineLink;
	}

	public WebElement getCompSciLearnMoreLink() {
		return compSciLearnMoreLink;
	}

	public void clickCompSciLearnMore() {
		compSciLearnMoreLink.click();
	}
}
