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

import com.beust.jcommander.internal.Lists;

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

	@Test(priority = 1, enabled = false)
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
		ContinueButton.click();
		Thread.sleep(5000);

		String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);
		// test case IFتقارن القيمة الحقيقية بالمتوقعة وبتشتغل زي ال

	}

	@Test(priority = 2, enabled = false)
	public void Logout() throws InterruptedException {

		Thread.sleep(2000);

		// 1 driver.findElement(By.partialLinkText("Logo")).click();

		// 2
		String LogoutURl = "https://automationteststore.com/index.php?rt=account/logout";
		driver.get(LogoutURl);

		boolean ActualValueForLogout = driver.getPageSource().contains(TheLogoutMessage);
		Assert.assertEquals(ActualValueForLogout, true);

	}

	@Test(priority = 3, enabled = false)
	public void Login() {

		// 1 driver.findElement(By.linkText("Login or register")).click();
		// 2
		// driver.findElement(By.xpath("//a[@href='https://automationteststore.com/index.php?rt=account/login']")).click();
		// 3
		driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a")).click();

		WebElement LoginInput = driver.findElement(By.id("loginFrm_loginname"));
		LoginInput.sendKeys(TheLogInName);

		WebElement PasswordInput = driver.findElement(By.id("loginFrm_password"));
		PasswordInput.sendKeys(ThePassword);

		WebElement LoginButton = driver.findElement(By.cssSelector("button[title='Login']"));
		LoginButton.click();

		boolean ActualVlaue = driver.getPageSource().contains(welcomemessage);
		boolean Expectedvalue = true;

		Assert.assertEquals(ActualVlaue, Expectedvalue);
	}

	@Test(priority = 4)
	public void AddItemToTheCart() {

		driver.navigate().to(MyWebSite);

		List<WebElement> AllItems = driver.findElements(By.className("prdocutname"));

		int RandomIndexForTheItem = rand.nextInt(AllItems.size());

		AllItems.get(9).click();
		
//		Logic One
//		if (driver.getCurrentUrl().contains("product_id=116")) {
//			
//			WebElement AvailbleOption = driver.findElement(By.id("option344747"));
//			AvailbleOption.click();
//			
//		}
		
//		Second Logic
		while (driver.getPageSource().contains("Out of Stock") || driver.getCurrentUrl().contains("product_id=116")) {
			
			driver.navigate().back();
			
			List<WebElement> AlternativeItems = driver.findElements(By.className("prdocutname"));
			
			int AlternativeItem = rand.nextInt(AlternativeItems.size());
			
			if (AlternativeItem == 15) {
				
				AlternativeItem = rand.nextInt(AlternativeItems.size()-1);
				
			}
			
			AlternativeItems.get(AlternativeItem).click();
			
		}

		WebElement AddToCartButton = driver.findElement(By.cssSelector(".cart"));
		AddToCartButton.click();

	}

	@AfterTest
	public void AfterMyTest() {

//		driver.close();
		
//		driver.quit();

	}

}
