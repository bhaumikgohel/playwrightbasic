package playwrightsession;

import java.nio.file.Paths;
import java.util.concurrent.TimeoutException;

import javax.naming.TimeLimitExceededException;

import org.apache.commons.lang3.RandomStringUtils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.Tracing.StartOptions;
import com.microsoft.playwright.options.AriaRole;

public class CreateContract {
	
	static String VIN = "4T1FA38P89U3712";
	static String qa = "https://qa.app.waas.sdsaz.us/";
	static String alpha = "https://alpha.app.waas.sdsaz.us";
	static com.microsoft.playwright.BrowserContext context;
	static String Contractnumber;
	
	public static void main(String[] args) throws InterruptedException, TimeoutException, TimeLimitExceededException {
		
		Create_Contract();
	
	}
	
	public static void Create_Contract() throws InterruptedException {
		try (Playwright playwright = Playwright.create()) {
			
			LaunchOptions lp = new LaunchOptions();
			lp.setChannel("chrome");
			lp.setHeadless(false);
			
		// Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			
			Browser browser = playwright.chromium().launch(lp);
		      
			context = browser.newContext();
		      
		      context.tracing().start(new StartOptions()
		    		  .setScreenshots(true)
		    		  .setSnapshots(true));
		      
		      Page page = context.newPage();
		      page.navigate(alpha);
		      page.setDefaultTimeout(60000);
//		      page.pause();
		      page.locator("#txt_username").click();
		      page.locator("#txt_username").fill("admin@waas.com");
		      page.locator("#txt_password").click();
		      page.locator("#txt_password").fill("login12*");
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		      
		      Thread.sleep(5000);
		      
		      page.navigate(alpha + "/orders/list");
		      Thread.sleep(10000);
		      page.locator("#btn_add_entity").click();
		      page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Search Dealer")).click();
		      page.getByRole(AriaRole.SEARCHBOX).fill("sds");
		      page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("DL000000007 - SDS Dealer")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter VIN Number")).click();
		      
		      String VINLAST = RandomStringUtils.randomNumeric(2);	
		      
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter VIN Number"))
		      
		      .fill(VIN + VINLAST);
		      
		      
		      page.locator("#div_empty_vin_space").click();
		      
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Sale Odometer")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Sale Odometer")).fill("1,0000");
		      page.locator("#txtCurrency").click();
		      
		      
//		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("$")).click();
//		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("$")).fill("1111.00");
		      
		      page.locator("#txtCurrency").type("1111");
		      page.locator("#div_empty_vin_space").click();
		      Thread.sleep(5000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
//		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Select Lender")).click();
//		      page.getByText("LN10000005").click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click(); 
		      
		      
		      //page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Super Cool (SDS - SDSPT)")).click();
		      page.locator("(//div[@data-p-highlight='false'])[1]").click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      page.locator("#txt_first_name").click();
		      page.locator("#txt_first_name").fill("Auto");
		      page.locator("#txt_last_name").click();
		      page.locator("#txt_last_name").fill("One");
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter a location")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter a location")).fill("123");
		      page.getByText("William StreetNew York, NY, USA").click();
		      
		      Thread.sleep(3000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      Thread.sleep(3000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create Contract")).click(new Locator.ClickOptions().setTimeout(10000));
		      page.locator("//button[text()='Close']").click();


		      
//------------------------------------------------------------------------------------------------------------------------
		      
		      //page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("SDSSPT2512371290")).click();
		      Contractnumber = page.locator("//td[@id='contract_number_0']").textContent();
		     
		      page.navigate("https://alpha.app.waas.sdsaz.us/registers/process-register");
		      page.locator("//input[@id='txt_payer']").click();
		      page.getByRole(AriaRole.TEXTBOX).click();	
		      page.getByRole(AriaRole.TEXTBOX).fill("sds");
		      page.keyboard().press("Enter");
		      page.getByText("DL000000007").click();
		      
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).fill(Contractnumber);
		      
		      page.locator("#chkAssignEntity").first().check();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Pay")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Pay All")).click();
		      page.getByText("Register saved successfully.").click();
		      
		      page.navigate("https://alpha.app.waas.sdsaz.us/registers/list");
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Payer")).click();
		      page.getByRole(AriaRole.TEXTBOX).click();
		      page.getByRole(AriaRole.TEXTBOX).fill("sds");
		      page.keyboard().press("Enter");
		      page.getByText("DL000000007").click();
		      
		      page.locator("(//a[@class='float-left me-2 btn-link'])[1]").click();
		      page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Transactions")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add Transaction")).click();
		      page.locator("(//input[@id=\"txtCurrency\"])[1]").type("2000");
		      page.locator("(//input[@placeholder=\"MM/DD/YYYY\"])[1]").click();
		      page.getByText("22", new Page.GetByTextOptions().setExact(true)).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed")).click();
		      page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Contracts")).click();
		      
		      page.locator("//td//span//a[@class=\"float-left me-2 btn-link\"]").click();
		      
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Action").setExact(true)).click();
		      page.locator("//div//a[@id=\"action_AddOrderCancellationQuote\"]").click();
		      
		      page.locator("//div[@data-p-disabled=\"false\"]").click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Current Odometer Reading")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Current Odometer Reading")).type("1,0000");
		      page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Select Cancellation Reason")).click();
		      page.getByRole(AriaRole.SEARCHBOX).click();
		      page.getByRole(AriaRole.SEARCHBOX).type("cust");
		      page.locator("div").filter(new Locator.FilterOptions().setHasText("Customer Request")).nth(3).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      
		      page.locator("//button[text()='Download ']").click();
		      
		      String Net_Customer_Refund = page.locator("//tr[9]//td[2]//h6[@class=\"my-0 fw-semibold\"]").textContent();
		      
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      Thread.sleep(2000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      Thread.sleep(2000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      Thread.sleep(2000);
		      page.locator("#form_group_customer_signature canvas").click(new Locator.ClickOptions()
		        .setPosition(225, 130));
		      page.locator("#form_group_customer_signature canvas").click(new Locator.ClickOptions()
		        .setPosition(283, 89));
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm")).click();
		      Thread.sleep(2000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm")).click();
		      
		      page.locator("#form_group_dealer_signature canvas").click(new Locator.ClickOptions()
		        .setPosition(216, 85));
		      Thread.sleep(2000);
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm")).click();
		      
		      //page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Following are the newly")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
		    /*  page.locator("section").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^12\\/28\\/202511:57 pm$"))).click();
		      page.locator("section").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^12\\/28\\/202511:57 pm$"))).click();
		      page.locator("#btn_close_quickView").dblclick();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("")).click();
		      page.getByText("Display as").click();
		      page.locator("#cardSections_28 #listKanban").click();
		      page.locator("#cardSections_28 #listKanban").click();
		      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^SDSSPT25123712904T1FA38P89U371290 SDS Dealer 12\\/28\\/202511:57 pm$"))).first().click();
		      page.locator("#cardSections_28 #listKanban").click();
		      page.locator("#cardSections_28 #listKanban").click();
		      page.locator("#cardSections_28 #listKanban").click();
		      */
		      
		      context.tracing().stop(new Tracing.StopOptions()
		    		  .setPath(Paths.get("trace.zip")));

			}
				catch(TimeoutError e) {
					e.printStackTrace();
					
					 context.tracing().stop(new Tracing.StopOptions()
				    		  .setPath(Paths.get("trace.zip")));
				}
	}
	
}