package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_4_BrowserContext {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		
		//Define the LaunchOptions 
		LaunchOptions lp = new LaunchOptions();

		//set the channel name to browser name
		lp.setChannel("chrome");
		
		//set the headless
		lp.setHeadless(false);
		
		//pass the launchoption ref veriable to the launch method
		Browser browser = playwright.chromium().launch(lp);

		//set the browsercontent for new context window open
		com.microsoft.playwright.BrowserContext brt1 = browser.newContext();
		
		//Open new page using page interface
		Page p1 = brt1.newPage();

		//navigate to specific website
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
