package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_8_ShadowDom {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		BrowserContext brc = browser.newContext();
		
		Page page = brc.newPage();
		
		page.navigate("https://books-pwakit.appspot.com/");
		
		//Page --> DOM --> Shadow DOM --> Element 
		page.locator("book-app[apptitle='BOOKS'] #input").fill("This is new Books");
		String text = page.locator("book-app[apptitle='BOOKS'] .books-desc").textContent();
		System.out.println(text);
		
		//Page --> DOM --> iframe --> Shadow DOM --> Element
		
	}

}
