package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_3_LaunchSpecificBrowser {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		
		LaunchOptions lp = new LaunchOptions();
		lp.setChannel("chrome");
		lp.setHeadless(false);
		
		Browser browser = playwright.chromium().launch(lp);
		//pass the lp ref in launch
		//Now it will run the chrome browser
		//Can be "msedge", "chrome-beta", "msedge-beta", "msedge-dev",etc
		
		
		Page page = browser.newPage();
		page.navigate("https://www.google.com");
		String tilte = page.title();
		System.out.println("Title is "+ tilte);
		
		String url = page.url();
		System.out.println("Url is "+ url);
		
		browser.close();
		playwright.close();
		
	}

}
