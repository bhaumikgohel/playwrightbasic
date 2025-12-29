package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_7_Locators {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		
		LaunchOptions lp = new LaunchOptions();
		lp.setChannel("chrome");
		lp.setHeadless(false);
		
		Browser browser = playwright.chromium().launch(lp);
		
		com.microsoft.playwright.BrowserContext browsercontext = browser.newContext();
		Page page1 = browsercontext.newPage();
		page1.navigate("https://alpha.app.waas.sdsaz.us/");
		String title = page1.title();

		page1.fill("#txt_username", "admin@waas.com");
		page1.fill("#txt_password", "login12*");

		// this is for single elements
		Locator loginbtn = page1.locator("text = Login");
		loginbtn.click();
		
		
		
	}

}
