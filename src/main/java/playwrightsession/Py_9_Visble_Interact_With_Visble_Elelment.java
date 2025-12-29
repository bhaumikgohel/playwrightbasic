package playwrightsession;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_9_Visble_Interact_With_Visble_Elelment {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		
		page.navigate("https://www.zepto.com/");
		
		List<String> text = page.locator("a:visible").allInnerTexts();
		
		for(int i=0; i<=text.size(); i++) {
			System.out.println(text.get(i));
		}
		
		int imagecount = page.locator("xpath=//img >> visible=true").count();
		System.out.println(imagecount);

	}

}
