package page;import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class Video4uPageClass {
    public Page page;
    
    public Video4uPageClass(Page page) {
        this.page = page;
    }
 
    public void LoginWithPh() {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Log in")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number")).fill("9778350198");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("OTP")).fill("1234");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify OTP")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("OTP")).fill("123456");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify OTP")).click();
	    assertThat(page.getByRole(AriaRole.BANNER)).containsText("siyad");
	    }
      
	
	 public void searchCountryLogin() throws Exception
	 {
		 page.locator("//*[@id=\"root\"]/div/header/div[1]/div[3]/div/div").click();
		  Thread.sleep(2000);
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Logout")).click();
	      page.getByRole(AriaRole.COMBOBOX).click();
	      page.locator("div").filter(new Locator.FilterOptions().setHasText("LoginPhone NumberIN (91)")).nth(2).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search countries...")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search countries...")).fill("paki");
	      page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Pakistan (92)")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number")).fill("9886756453");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("OTP")).fill("123456");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify OTP")).click();
	      assertThat(page.getByRole(AriaRole.BANNER)).containsText("9886756453");
	 }
	
    public void InvalidEmail() throws Exception
    {
        page.locator("//*[@id=\"root\"]/div/header/div[1]/div[3]/div/div").click();
		Thread.sleep(2000);
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Logout")).click();
        page.locator("//*[@id=\"login-email\"]").click();
        page.locator("//*[@id=\"login-email\"]").fill("98765456789765");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
        assertThat(page.locator("form")).containsText("Invalid email address");
      }
    public void lessPhoneNo()
    {
    	page.reload();
    	page.waitForLoadState();
        page.locator("#phone-input").click();
        page.locator("#phone-input").fill("98765788");
        assertThat(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP"))).isVisible();
    }
    public void OTPsentMessage()
    {
    	page.reload();
    	page.waitForLoadState();
        page.locator("#phone-input").click();
        page.locator("#phone-input").fill("9765443378");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
        assertThat(page.getByRole(AriaRole.MAIN)).containsText("OTP sent.");
    }
    public void invalidOTP()
    {
    	page.reload();
    	page.waitForLoadState();
    	 page.locator("#phone-input").click();
    	 page.locator("#phone-input").fill("9887685746");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
        page.getByPlaceholder("Enter OTP").fill("878958");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify OTP")).click();
        assertThat(page.getByRole(AriaRole.MAIN)).containsText("Invalid OTP");
      }
    public void checkResendOTp() throws Exception
    {
    	page.reload();
    	page.waitForLoadState();
    	page.locator("#phone-input").click();
    	page.locator("#phone-input").fill("9886765585");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
        Thread.sleep(30000);
        assertThat(page.locator("form")).containsText("Resend OTP");
    }
    public void checkOTPExpired() throws Exception
    {
    	page.reload();
    	page.waitForLoadState();
    	page.locator("#phone-input").click();
    	page.locator("#phone-input").fill("9885646564");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
        Thread.sleep(30000);
        assertThat(page.locator("form")).containsText("OTP expired");
    }
  }

