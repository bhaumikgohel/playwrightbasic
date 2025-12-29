package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class Py_5_RecordScript_Paste {

	public static void main(String[] args) {
		
		    try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		      Page page = context.newPage();
		      page.navigate("https://qa.app.waas.sdsaz.us/auth/login?returnUrl=%2Fdashboard");
		      page.locator("#txt_username").click();
		      page.locator("#txt_username").fill("admin@waas.com");
		      page.locator("#txt_username").press("Tab");
		      page.locator("#txt_password").fill("login12*");
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		      page.pause();
		    }	
	}

}
