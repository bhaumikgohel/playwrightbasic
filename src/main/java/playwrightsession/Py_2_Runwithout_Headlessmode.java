package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Runwithout_Headlessmode {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://www.google.com");
		String title = page.title();
		System.out.println("Title is "+ title);
		String url = page.url();
		System.out.println("URL is "+ url);
		
		browser.close();
		playwright.close();
	}

}
