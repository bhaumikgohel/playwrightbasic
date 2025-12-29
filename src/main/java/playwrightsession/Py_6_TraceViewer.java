package playwrightsession;
import java.nio.file.Paths;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;


public class Py_6_TraceViewer {
  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
        .setHeadless(false));
      com.microsoft.playwright.BrowserContext context = browser.newContext();
      
      context.tracing().start(new Tracing.StartOptions()
    		  .setScreenshots(true)
    		  .setSnapshots(true)
    		  );
      
      Page page = context.newPage();
      page.navigate("https://qa.app.waas.sdsaz.us/auth/login?returnUrl=%2Fdashboard");
      page.locator("#txt_username").click();
      page.locator("#txt_username").fill("admin@waas.com");
      page.locator("#txt_password").click();
      page.locator("#txt_password").fill("login12*");
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
      
      context.tracing().stop(new Tracing.StopOptions()
    		  .setPath(Paths.get("trace.zip")));

    }
  }
}