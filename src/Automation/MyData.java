package Automation;

import java.util.Random;

public class MyData {

	Random rand = new Random();

	String[] FirstNames = { "Shatha", "Zainab", "Ayham", "Abdulrahman", "Ammar", "Sana", "Khaled" };
	String[] LastNames = { "Mohammed", "Mahmoud", "Ali", "Omar", "Anas", "Rami" };

	int randimNumberForTheEmail = rand.nextInt(19845);

	String Domain = "@gmail.com";

	int randomFirstNamesIndex = rand.nextInt(FirstNames.length);
	int randomLastNamesIndex = rand.nextInt(LastNames.length);

	String TheFirstName = FirstNames[randomFirstNamesIndex];
	String TheLastName = LastNames[randomLastNamesIndex];
	String TheEmail = TheFirstName + TheLastName + randimNumberForTheEmail + Domain;
	String TheTelephone = "962781234567";
	String TheFaxNumber = "123456789";
	String TheAddress1 = "Amman- Jordan";

	int TheSelectStateIndex = rand.nextInt(1, 10);

	String ThePostalCode = "19880";

	String TheLogInName = TheFirstName + TheLastName + randimNumberForTheEmail;
	String ThePassword = "P@ssw0rd"; // Password Complex = "P@ssw0rd" OR "P@$$w0rd"

	String ExpectedTextForTheSignUp = "YOUR ACCOUNT HAS BEEN CREATED!";
	
	String ExpectedTextForTheLogout = "ACCOUNT LOGOUT";
	
	String TheLogoutMessage ="You have been logged off your account. It is now safe to leave the computer.";
	
	String welcomemessage = "Welcome back "+TheFirstName;
}
