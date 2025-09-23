package Automation;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class MyData {

	WebDriver driver = new EdgeDriver();

//	global variables to be used later 
	String MyWebSite = "https://automationteststore.com/";

	String SignUpPage = "https://automationteststore.com/index.php?rt=account/create";

	Connection con;

	Statement stmt;

	ResultSet rs;

	Random rand = new Random();

	String CustomerFirstNameInDataBase;

	String CustomerLastNameInDataBase;

	String email;
	
	String TheTelephone = "0788635844";
	
	String TheFaxNumber = "123456";

	int randomNumberForTheEmail1 = rand.nextInt(54789);

	int randomNumberForTheEmail2 = rand.nextInt(5472);

	int randomNumberForTheEmail3 = rand.nextInt(1600);

	int randomNumberForTheEmail = randomNumberForTheEmail1 * randomNumberForTheEmail2 - randomNumberForTheEmail3;

	String address;

	String ThePostalcode;

	String CustomerCountryInDataBase;

	String loginName;

	String password = "123!@#P@ssw0rd"; // Password Complex = "P@ssw0rd" OR "P@$$w0rd"

	String ExpectedTextForTheSignUp = "YOUR ACCOUNT HAS BEEN CREATED!";
	
	String ExpectedTextForTheLogout = " Account Logout";
	
	String welcomemessage = "Welcome back " + CustomerFirstNameInDataBase;
	
	String ExpectedTextForCheckout = "";

}
