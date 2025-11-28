package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserContext {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		LaunchOptions lp = new LaunchOptions();
		lp.setChannel("chrome");
		lp.setHeadless(false);
		
		Browser browser = playwright.chromium().launch(lp);
		
		com.microsoft.playwright.BrowserContext brt1 = browser.newContext();
		Page p1 = brt1.newPage();
		p1.navigate("https://www.microsoft.com");
		System.out.println(p1.title());
		System.out.println(p1.url());
		
		//it will open new browser
		com.microsoft.playwright.BrowserContext brt2 = browser.newContext();
		Page p2 = brt2.newPage();
		p2.navigate("https://www.tcs.com");
		System.out.println(p2.url());
		System.out.println(p2.title());
		
	}

}
