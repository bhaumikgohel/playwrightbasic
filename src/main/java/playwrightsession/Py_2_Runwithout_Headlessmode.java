package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_2_Runwithout_Headlessmode {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		
		Browser browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		Page page = browser.newPage();
		
		page.navigate("https://america.com/");
		
		String tilte = page.title();
		
		System.out.println("Page Title is "+  tilte);
		
		browser.close();
		playwright.close();
		
	}

}
