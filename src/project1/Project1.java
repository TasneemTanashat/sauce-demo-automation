package project1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Project1 {

	String MyWebSite = "https://www.saucedemo.com/";
	

	WebDriver driver = new EdgeDriver();
	boolean isCalled = false;

	@BeforeTest
	public void ThisIsMySetup() {

		driver.get(MyWebSite);
		driver.manage().window().maximize();

	}

	@BeforeMethod
	public void myBeforeMethodThisWillBeRunBeforeAnyTest() throws InterruptedException {
		Thread.sleep(3000);

	}

	@Test(priority = 0)
	public void LoginTest() {

		WebElement TheUserNameInput = driver.findElement(By.id("user-name"));
		TheUserNameInput.sendKeys("standard_user");

		WebElement ThePasswordInput = driver.findElement(By.id("password"));
		ThePasswordInput.sendKeys("secret_sauce");

		WebElement TheLoginButton = driver.findElement(By.id("login-button"));
		TheLoginButton.click();

	}

	@Test(priority = 1)
	public void AddToCart_AllItems() {

		List<WebElement> AllAddToCartButtons = driver.findElements(By.className("btn_primary"));

		for (int i = 0; i < AllAddToCartButtons.size(); i++) {

			AllAddToCartButtons.get(i).click();
		}
	}

	@Test(priority = 2)
	public void RemoveFromCart() {


		List<WebElement> AllRemoveFromCartButtons = driver.findElements(By.className("btn_secondary"));

		for (int i = 0; i < AllRemoveFromCartButtons.size(); i++) {

			AllRemoveFromCartButtons.get(i).click();
		}


		if (isCalled) {
			
			AddToCart_AllItems();
			return;
		}

		isCalled = true;
		
		AddToCart_AllItems();

		RemoveFromCart();

		

	}

	@Test(priority = 3)
	public void printTest() {

		List<WebElement> ItemsNames = driver.findElements(By.className("inventory_item_name"));
		List<WebElement> ItemsPrices = driver.findElements(By.className("inventory_item_price"));

		String firstItemName = ItemsNames.get(0).getText();
		String firstItemPrice = ItemsPrices.get(0).getText();

    //	Double.parseDouble(firstPrice)*10 ; 

		System.out.println(firstItemName + "->" + Double.parseDouble(firstItemPrice.replace("$", " ")) + " Dollar");

	}

	@Test(priority = 4)
	public void RemoveOneItem() {

		WebElement TheFirstItem = driver.findElement(By.id("remove-sauce-labs-backpack"));
		TheFirstItem.click();

	}

	@Test(priority = 5)
	public void AddOneItem() {

		WebElement TheFirstItem = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		TheFirstItem.click();

	}

	@Test(priority = 6)
	public void GoToCart() {

		WebElement TheCart = driver.findElement(By.className("shopping_cart_link"));
		TheCart.click();

	}

	@Test(priority = 7)
	public void GoToCheckOut() {

		WebElement CheckoutButton = driver.findElement(By.cssSelector(".btn.btn_action.btn_medium.checkout_button"));
		CheckoutButton.click();

	}

	@Test(priority = 8)
	public void FillTheInformation() {
		
		
		WebElement FirstName = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		WebElement LastName = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		WebElement PostalCode = driver.findElement(By.xpath("//input[@placeholder='Zip/Postal Code']"));

		FirstName.sendKeys("ToTo");
		LastName.sendKeys("toto");
		PostalCode.sendKeys("9isu");

		WebElement CountinueButton = driver.findElement(By.id("continue"));
		CountinueButton.click();

		WebElement FinishButton = driver.findElement(By.id("finish"));
		FinishButton.click();

	}
	@Test(priority = 9)
	public void backToHomepage() throws InterruptedException {
		
		Thread.sleep(1000);
		WebElement BackHomeButton = driver.findElement(By.id("back-to-products"));
		BackHomeButton.click();

		
		
	}

	@AfterTest
	public void postTesting() {
		System.out.println("Done By ToTo");
	}

}
