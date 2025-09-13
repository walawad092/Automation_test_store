package Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCasses extends MyData {

	WebDriver driver = new EdgeDriver();
	String MyWebSite = "https://automationteststore.com/";

	String SignUpPage = "https://automationteststore.com/index.php?rt=account/create";

	@BeforeTest
	public void MySetup() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get(MyWebSite);
		driver.manage().window().maximize();

	}

	@Test(priority = 1)
	public void SignUpTest() throws InterruptedException {

		driver.navigate().to(SignUpPage);
		// WebElements
		WebElement FirstName = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastName = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement Email = driver.findElement(By.id("AccountFrm_email"));
		WebElement Telephone = driver.findElement(By.id("AccountFrm_telephone"));
		WebElement Fax = driver.findElement(By.id("AccountFrm_fax"));
		WebElement Address1 = driver.findElement(By.id("AccountFrm_address_1"));

		WebElement Country = driver.findElement(By.id("AccountFrm_country_id"));
		Select MySelectElementForCountry = new Select(Country);
		MySelectElementForCountry.selectByIndex(108);
		Thread.sleep(2000);

		WebElement State = driver.findElement(By.id("AccountFrm_zone_id"));
		Select MySelectElementForState = new Select(State);

		List<WebElement> AllTheStates = State.findElements(By.tagName("option"));
		String TheCity = AllTheStates.get(TheSelectStateIndex).getText();

		WebElement City = driver.findElement(By.id("AccountFrm_city"));
		MySelectElementForState.selectByIndex(TheSelectStateIndex);
		City.sendKeys(TheCity);

		WebElement PostalCodeInput = driver.findElement(By.id("AccountFrm_postcode"));
		WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement Password = driver.findElement(By.id("AccountFrm_password"));
		WebElement ConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));
		WebElement AgreeCheckBox = driver.findElement(By.id("AccountFrm_agree"));
		WebElement ContinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));

		// Actions
		FirstName.sendKeys(TheFirstName);
		LastName.sendKeys(TheLastName);
		Email.sendKeys(TheEmail);
		Telephone.sendKeys(TheTelephone);
		Fax.sendKeys(TheFaxNumber);
		Address1.sendKeys(TheAddress1);
		PostalCodeInput.sendKeys(ThePostalCode);
		LoginName.sendKeys(TheLogInName);
		Password.sendKeys(ThePassword);
		ConfirmPassword.sendKeys(ThePassword);
		AgreeCheckBox.click();
		Thread.sleep(2000);
		ContinueButton.click();
		Thread.sleep(5000);

		String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);
		// test case IFتقارن القيمة الحقيقية بالمتوقعة وبتشتغل زي ال

	}

	@Test(priority = 2, enabled = false)
	public void Logout() throws InterruptedException {

		Thread.sleep(2000);

		String LogoutURl = "https://automationteststore.com/index.php?rt=account/logout";
		driver.get(LogoutURl);

		String ActualLogoutMessage = driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ActualLogoutMessage, ExpectedTextForTheLogout);

	}

	@Test(priority = 3, enabled = false)
	public void Login() {

		driver.findElement(By.linkText("Login or register")).click();

		WebElement LoginInput = driver.findElement(By.id("loginFrm_loginname"));
		LoginInput.sendKeys(TheLogInName);

		WebElement PasswordInput = driver.findElement(By.id("loginFrm_password"));
		PasswordInput.sendKeys(ThePassword);

		WebElement LoginButton = driver.findElement(By.xpath("//button[@title='Login']"));
		LoginButton.click();
	}

	@AfterTest
	public void AfterMyTest() {

		// driver.close();

	}

}
