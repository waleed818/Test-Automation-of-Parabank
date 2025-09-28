package Parabankk;

import java.util.Random;

public class data {

	Random rand = new Random();
	// radom firstnames
	String [] firstnames = {"Waleed","Ali","Omar","Hamad","Samer","Khaled","Abood"};
	int randomfirstnames = rand .nextInt(firstnames.length);
	String thefirstname = firstnames[randomfirstnames];
	
	
    // random last names
    String [] lastnames = {"Waleed","Ali","Omar","Hamad","Samer","Khaled","Abood"};
	int randomlastnames = rand .nextInt(lastnames.length);
	String thelastname = firstnames[randomlastnames];
	
	
	//data
	
	String theaddress = "Amman";
	
	int randomzip = rand.nextInt(34243);
	
	String zip = randomzip+"4";
	String tel = "018349348";
	String Loginname = thefirstname+thelastname;
	String pass = "120807878";
	
	
	String TheexpactedRegister = "Welcome "+thefirstname+thelastname;
	
	String Theexpactedlogout = "Experience the difference";
	
	String Theexpactedlogin = "Accounts Overview";
	
	String Theexpactednewaccount = "Congratulations, your account is now open.";
	
	
	
	
	
	
	
	
	
}
