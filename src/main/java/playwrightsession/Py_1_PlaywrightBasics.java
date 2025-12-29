package playwrightsession;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Py_1_PlaywrightBasics {

	public static void main(String[] args) {
		
		//By Default it will run in headless mode
		
		Playwright playwright = Playwright.create();
		// Playwright is interface and create will return playwright so store into playwright interface refernce veriable
		// Create method start the server
		
		Browser browser = playwright.chromium().launch();
		// it will work headless mode
		
		//launch the chromium browser using launch method
		//store in browser interface reference variable
		
		Page page = browser.newPage();
		//create new page
		//newPage() return the Page Interface so store in page reference
		
		page.navigate("https://www.google.com");
		//open the specific url
		
		String title = page.title();
		//get page title and store in string ref. veriable
		
		System.out.println("Page title is + " + title);
		//Print the title in console
		
		String url = page.url();
		System.out.println("Url is " + url);
		//Get the url
		//Store in URL string variable
		
		browser.close();
		//Close the browser
		
		playwright.close();
		//Close the Server
	}

}
