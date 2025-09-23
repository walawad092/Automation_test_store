package Automation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Duration;
import java.util.List;
import java.util.Random;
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

	@BeforeTest
	public void MySetup() throws SQLException {

		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels", "root", "root");

		driver.get(MyWebSite);

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

	}

	@Test(priority = 1)
	public void AddNewRecord() throws SQLException {

		String query = "INSERT INTO customers (customerNumber,customerName,contactLastName,contactFirstName,phone,addressLine1,city,postalCode,country,salesRepEmployeeNumber,creditLimit) VALUES (999,'Abc Company','ali','ahmad','962797700235','123 Main St','Los Angeles',69541,'Spain', 1370, 50000.00)";

		stmt = con.createStatement();

		int rowInserted = stmt.executeUpdate(query);

	}

	@Test(priority = 3)
	public void ReadData() throws SQLException {

		String query = "select * from customers where customerNumber = 999";

		stmt = con.createStatement();

		rs = stmt.executeQuery(query);

		System.out.println(rs);

		while (rs.next()) {

			int customerNumberInDataBase = rs.getInt("customerNumber");

			CustomerFirstNameInDataBase = rs.getString("contactFirstName").toString().trim();
//			trim(); delete the blank at the end .

			CustomerLastNameInDataBase = rs.getString("contactLastName").toString().trim();

			email = CustomerFirstNameInDataBase + CustomerLastNameInDataBase + randomNumberForTheEmail + "@gmail.com";

			address = rs.getString("addressLine1").toString().trim();

			CustomerCountryInDataBase = rs.getString("country").toString().trim();

			ThePostalcode = rs.getString("postalCode").toString().trim();

			loginName = CustomerFirstNameInDataBase + CustomerLastNameInDataBase;

		}

	}

	@Test(priority = 2)
	public void UpdateData() throws SQLException {

		String query = "UPDATE customers SET contactLastName = 'assad' WHERE customerNumber = 999";

		stmt = con.createStatement();

		int rowInserted = stmt.executeUpdate(query);

	}

	@Test(priority = 4)
	public void DeleteData() throws SQLException {

		String query = "delete from customers where customerNumber =999";

		stmt = con.createStatement();

		int rowInserted = stmt.executeUpdate(query);

	}

	@Test(priority = 5, enabled = true)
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
		String TheCity = AllTheStates.get(1).getText();

		WebElement City = driver.findElement(By.id("AccountFrm_city"));
		MySelectElementForState.selectByIndex(1);
		City.sendKeys(TheCity);

		WebElement PostalCodeInput = driver.findElement(By.id("AccountFrm_postcode"));
		WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement Password = driver.findElement(By.id("AccountFrm_password"));
		WebElement ConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));
		WebElement AgreeCheckBox = driver.findElement(By.id("AccountFrm_agree"));
		WebElement ContinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));

		// Actions
		FirstName.sendKeys(CustomerFirstNameInDataBase);
		LastName.sendKeys(CustomerLastNameInDataBase);
		Email.sendKeys(email);
		Telephone.sendKeys(TheTelephone);
		Fax.sendKeys(TheFaxNumber);
		Address1.sendKeys(address);
		PostalCodeInput.sendKeys(ThePostalcode);
		LoginName.sendKeys(loginName + randomNumberForTheEmail);
		Password.sendKeys(password);
		ConfirmPassword.sendKeys(password);
		AgreeCheckBox.click();
		ContinueButton.click();
		Thread.sleep(5000);

		String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);
		// test case IFتقارن القيمة الحقيقية بالمتوقعة وبتشتغل زي ال

	}

	@Test(priority = 6, enabled = false)
	public void Logout() throws InterruptedException {

		Thread.sleep(2000);

		// 1 driver.findElement(By.partialLinkText("Logo")).click();

		// 2
		String LogoutURl = "https://automationteststore.com/index.php?rt=account/logout";
		driver.get(LogoutURl);

		boolean ActualValueForLogout = driver.getPageSource().contains(ExpectedTextForTheLogout);
		Assert.assertEquals(ActualValueForLogout, true);

	}

	@Test(priority = 7, enabled = false)
	public void Login() {

//		 1 driver.findElement(By.linkText("Login or register")).click();
//		 2
//		 driver.findElement(By.xpath("//a[@href='https://automationteststore.com/index.php?rt=account/login']")).click();
//		 3
		driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a")).click();

		WebElement LoginInput = driver.findElement(By.id("loginFrm_loginname"));
		LoginInput.sendKeys(loginName);

		WebElement PasswordInput = driver.findElement(By.id("loginFrm_password"));
		PasswordInput.sendKeys(password);

		WebElement LoginButton = driver.findElement(By.cssSelector("button[title='Login']"));
		LoginButton.click();

		boolean ActualVlaue = driver.getPageSource().contains(welcomemessage);
		boolean Expectedvalue = true;

		Assert.assertEquals(ActualVlaue, Expectedvalue);
	}

	@Test(priority = 4, enabled = false)
	public void AddItemToTheCart() {

		driver.navigate().to(MyWebSite);

		Random rand = new Random();

//		max 10 attemps here we can increase momkin 16
		for (int i = 0; i < 10; i++) {

//			pick a random item and open it
			List<WebElement> Items = driver.findElements(By.className("prdocutname"));

			int randomItem = rand.nextInt(Items.size());

			Items.get(randomItem).click();

//			Check Availability
			boolean OutOfStock = driver.getPageSource().contains("Out of Stock");
			boolean BlockedProduct = driver.getCurrentUrl().contains("product_id=116");

			if (!OutOfStock && !BlockedProduct) {

				driver.findElement(By.cssSelector(".cart")).click();
				System.out.println("Added to cart : " + driver.getCurrentUrl());
				return; // success
			}

//			try again
			driver.navigate().back();
		}

		throw new RuntimeException("No in-stock item found after 10 attemps ");

	}

	@Test(priority = 8, enabled = false)
	public void CheckoutButton() {

		WebElement CheckoutButton = driver.findElement(By.id("cart_checkout1"));
		CheckoutButton.click();

		WebElement ConfirmOrderButton = driver.findElement(By.id("checkout_btn"));
		ConfirmOrderButton.click();

		boolean ActualValue = driver.getPageSource().contains(ExpectedTextForCheckout);
		boolean Expectedvalue = true;

		Assert.assertEquals(ActualValue, Expectedvalue);

	}

	@AfterTest
	public void AfterMyTest() {

//		driver.close();

//		driver.quit();

	}

}