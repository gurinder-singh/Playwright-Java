package Basic_tutorials;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Second_tutorial {

	
	public static void main(String[] args) {
		
		
	Playwright playwright=	Playwright.create();
	
	LaunchOptions lp=new LaunchOptions();
	lp.setChannel("chrome");
	lp.setHeadless(false);
	
	
	
	// This will launch the chromium  browser
	Browser browser = playwright.chromium().launch(lp);
	BrowserContext context =browser.newContext();
	Page page =context.newPage();
	page.navigate("https://www.myntra.com/");
	System.out.println("Page Title is :  "+page.title());
	page.locator("'Beauty'").first().click();	
	//This is to close the current opened Browser
	playwright.close();
	
}
}