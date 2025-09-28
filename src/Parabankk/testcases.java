package Parabankk;

import java.io.ObjectInputStream.GetField;
import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testcases extends data{
	
	
	EdgeDriver driver = new EdgeDriver ();
	
	
	@BeforeTest
	
	public void geturl () {
		
		driver.get("https://parabank.parasoft.com/parabank/findtrans.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	
	
	
	@Test(priority = 1,enabled = false)
	
	public void Register () throws InterruptedException {
		
		
		//open page Register
		
		driver.navigate().to("https://parabank.parasoft.com/parabank/register.htm");
		
		//Thread.sleep(3000);
		//data elemants 
		
		WebElement Firstname = driver.findElement(By.id("customer.firstName"));
		WebElement Lastname = driver.findElement(By.id("customer.lastName"));
		WebElement Address = driver.findElement(By.id("customer.address.street"));
		WebElement City = driver.findElement(By.id("customer.address.city"));
		WebElement State = driver.findElement(By.id("customer.address.state"));
		WebElement ZipCode = driver.findElement(By.id("customer.address.zipCode"));
		WebElement Phone = driver.findElement(By.id("customer.phoneNumber"));
		WebElement SSN = driver.findElement(By.id("customer.ssn"));
		WebElement loginname = driver.findElement(By.id("customer.username"));
		WebElement Password = driver.findElement(By.id("customer.password"));
		WebElement Confirm = driver.findElement(By.id("repeatedPassword"));
		
		//data action (fill the data)
	
		Firstname.sendKeys(thefirstname);
		Lastname.sendKeys(thelastname);
		Address.sendKeys(theaddress);
		City.sendKeys(theaddress);
		State.sendKeys(theaddress);
		ZipCode.sendKeys(zip);
		Phone.sendKeys(tel);
		SSN.sendKeys(theaddress);
		loginname.sendKeys(Loginname);
		Password.sendKeys(pass);
		Confirm.sendKeys(pass);
		
		//Thread.sleep(5000);
		
		//click the Register botton 
		WebElement Registerbotton  = driver.findElement(By.cssSelector("input[value='Register']"));
		Registerbotton.click();
		
		// Assert of Register
		
	    boolean actulRegister =driver.getPageSource().contains(TheexpactedRegister);
	    boolean TheexpactedRegister = true ;
	    
	   Assert.assertEquals(actulRegister, TheexpactedRegister) ;
	   System.out.println("Register sucessfully");
	}
	
	
	@Test (priority = 2,enabled = false)
	
	public void logout () {
		
		//press on the logoutbotton
		WebElement logoutbotton  = driver.findElement(By.linkText("Log Out"));
		logoutbotton.click();
		
		// Assert of logout 
		
		boolean actullogout = driver.getPageSource().contains(Theexpactedlogout);
		boolean Theexpactedlogout = true ;
		
		Assert.assertEquals(actullogout, Theexpactedlogout);
		System.out.println("Logout sucessfully");
	}
	
	@Test (priority = 3,enabled = true)
	
	public void login () {
		
		//fill the username and oassword
		
		
		WebElement username = driver.findElement(By.cssSelector("input[name='username']"));
		WebElement passlogin = driver.findElement(By.cssSelector("input[name='password']"));
		
		username.sendKeys(Loginname);
		passlogin.sendKeys(pass);
		
		
		//press on the login botton 
		
		WebElement loginbottom = driver.findElement(By.cssSelector("input[value='Log In']"));
		loginbottom.click();
	
	    //Assert of login 
		
		boolean actullogin = driver.getPageSource().contains(Theexpactedlogin);
	    boolean Theexpactedlogin = true ;
	    
	    Assert.assertEquals(actullogin, Theexpactedlogin);
	
	    System.out.println("Login sucessfully");
	
	   
	    
	}
	
	
	@Test(priority = 4,enabled = true)
	
	public void opennewaccount () {
		
         // press on the  Open New Account botton
	    
	    driver.navigate().to("https://parabank.parasoft.com/parabank/openaccount.htm");
	    
	    
	    //type of Account
	    WebElement typeofAccount = driver.findElement(By.cssSelector("#type"));
	    
	    Select mytypeofAccount = new Select(typeofAccount);
	    mytypeofAccount.selectByIndex(1);
	    
	    //existing account
	    WebElement existingaccount = driver.findElement(By.cssSelector("#fromAccountId"));
	    
	    Select myexistingaccount = new Select(existingaccount);
	    myexistingaccount.selectByIndex(0);
	    
	    
	    //press on the open new account botton
	    WebElement opennewaccountbotton = driver.findElement(By.cssSelector("input[value='Open New Account']"));
	    opennewaccountbotton.click();
	    
	    //Assert of open new account
	    
	    boolean actulopennewaccuont = driver.getPageSource().contains(Theexpactednewaccount);
	    boolean Theexpactednewaccount = true ;
	    
	    Assert.assertEquals(actulopennewaccuont,Theexpactednewaccount);
	    
	    System.out.println("A new account has been opend");
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
