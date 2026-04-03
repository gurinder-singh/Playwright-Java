package Tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class LocatorsDemo extends BaseTest{
	
	
	@Test
	
	public void testallLocators() {
		page.navigate("https://trytestingthis.netlify.app/");
		// Locator by Id is displyed with a # Symbol 
		page.locator("#fname").fill("Tom");
		// Locators with last name attribute
		page.locator("input[name='lname']").fill("Smith");
		//This open the Playwrigh inspector there you have an option for play ,recording 
		//page.pause();
		// This is to select radio button male
		page.locator("input[value='male']").check();
		// This is to select Female
		page.locator("input[type='radio']").nth(1).check();
		// This is to scroll down the page 
			page.mouse().up();
			page.mouse().wheel(0, 400);
		//page.mouse.wheel(0, 10);
		//Inorder to select option 3
		page.locator("select#option").selectOption("option 3");
		page.locator("#option").selectOption("option 2");
		//This open the Playwrigh inspector there you have an option for play ,recording 
		// To select checkboxes
//		page.locator("input[type='checkbox'][value='option 3']").check();
//		page.getByLabel("Option 1").check();
	page.locator("input[name=\"option2\"]").check();
		//page.pause();
		//Xpath (avoid if possible,but sometimes needed )
		page.locator("//input[@type='date']").fill("2026-12-25");
		
		//use visible text ofbutton orlinks
		page.getByText("Click Me").click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit"));
				page.pause();
	}
	

}
