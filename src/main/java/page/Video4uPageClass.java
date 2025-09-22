package page;import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;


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
	    assertThat(page.getByRole(AriaRole.BANNER)).containsText("V4UCategoriessiyad TEST");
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
    public void JoinAsTalent() throws Exception
    {
    	page.reload();
    	page.waitForLoadState();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Join as talent")).click();
        page.getByPlaceholder("Legal Name").click();
        page.getByPlaceholder("Legal Name").fill("Hrithik");
        page.getByPlaceholder("Display Name").click();
        page.getByPlaceholder("Display Name").fill("HRK");
        page.getByPlaceholder("Email").click();
        page.getByPlaceholder("Email").fill("hrithhiikk@gmail.com");
        page.locator("#country_id").click();
        page.getByPlaceholder("Search countries...").fill("ind");
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("India (91)")).click();
        page.getByPlaceholder("Phone Number").click();
        page.getByPlaceholder("Phone Number").fill("9080706053");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
        page.getByPlaceholder("Enter Email OTP").click();
        page.getByPlaceholder("Enter Email OTP").fill("123456");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify")).first().click();
        page.getByPlaceholder("Enter Phone OTP").click();
        page.getByPlaceholder("Enter Phone OTP").fill("123456");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify")).last().click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
        page.locator("label").filter(new Locator.FilterOptions().setHasText("Upload Photo")).getByRole(AriaRole.IMG).click();
        Thread.sleep(2000);
        Robot robot = new Robot();
        robot.delay(1000);
        String filePath = "C:\\Users\\Haippyfit\\Downloads\\Video4uJoinAsTalentCalogeryIssue";
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        robot.delay(1000);

        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        page.waitForTimeout(5000);

        page.getByPlaceholder("Lead Time (1-6 days)").click();
        page.getByPlaceholder("Lead Time (1-6 days)").fill("4");
        page.locator("#category_id").click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Actor")).click();
        page.getByPlaceholder("Price").click();
        page.getByPlaceholder("Price").fill("644");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Complete Profile")).click();
        assertThat(page.locator("#root")).containsText("Thank you for joining as Talent! Your profile is submitted and awaiting approval.Go to Login");
    }
    public void bookwithoutLogin()
    {
    	      page.waitForLoadState();
    	      page.navigate("https://video4u.net/login");
    	      page.getByText("How it Works").click();
    	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Celebrities")).first().click();
    	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Actor Actor")).click();
    	      page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("sharuk")).click();
    	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Book a personal video $")).click();
    	      assertThat(page.getByRole(AriaRole.HEADING)).containsText("Login");
    }
    public void follow() throws Exception
    {
    	   page.getByPlaceholder("Phone Number").click();
    	      page.getByPlaceholder("Phone Number").fill("9778350198");
    	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
    	      page.getByPlaceholder("Enter OTP").fill("123456");
    	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify OTP")).click();
    	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Actor Actor")).click();
    	      page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("sharuk")).click();
    	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Follow")).click();
    	      Thread.sleep(3000);
    	      assertThat(page.getByRole(AriaRole.MAIN)).containsText("Following");
    }
    public void EditProfile() throws Exception
    {
    	page.reload();
    	page.waitForLoadState();
    	page.locator("//*[@id=\"root\"]/div/header/div[1]/div[3]/div/div").click();
    	Thread.sleep(2000);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Profile")).click();
        page.getByLabel("Edit Profile").click();
        page.locator("//*[@id=\"root\"]/div/main/main/div/div[2]/div/div[2]/button").click();
        assertThat(page.locator("h2")).containsText("siyad TEST");
    }
    public void BookingWithlogin() throws Exception
    {
    	  Thread.sleep(2000);
    	  page.locator("//*[@id=\"root\"]/div/header/div[1]/div[3]/div/div").click();
  		  Thread.sleep(2000);
  		  page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Logout")).click();
      	  page.waitForLoadState();
          page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Log in")).click();
          page.getByPlaceholder("Enter your email").click();
          page.getByPlaceholder("Enter your email").fill("siyadnissar198@gmail.com");
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send OTP")).click();
          page.getByPlaceholder("Enter OTP").fill("123456");
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify OTP")).click();
          page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Singer Singer")).click();
          page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("Minks")).click();
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Book a personal video $")).click();
          page.getByPlaceholder("Recipient's Name").click();
          page.getByPlaceholder("Recipient's Name").fill("SAB");
          page.getByPlaceholder("Greeting message").click();
          page.getByPlaceholder("Greeting message").fill("HBD");
          page.getByPlaceholder("Phone Number").click();
          page.getByPlaceholder("Phone Number").fill("9778350198");
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
          page.locator("input[name=\"booking_date\"]").fill("2025-09-30");
          page.getByRole(AriaRole.COMBOBOX).nth(1).selectOption("11");
          page.getByRole(AriaRole.COMBOBOX).nth(1).selectOption("12");
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
          page.locator("//*[@id=\"root\"]/div/main/div/div[4]/div/div/div/div[4]/div/button").click();
          page.getByPlaceholder("email@example.com").click();
          page.getByPlaceholder("email@example.com").fill("ram@gmail.com");
          page.getByPlaceholder("1234 1234 1234").click();
          page.getByPlaceholder("1234 1234 1234").fill("4242 4242 4242 4242");
          page.getByPlaceholder("MM / YY").click();
          page.getByPlaceholder("MM / YY").fill("12 / 29");
          page.getByPlaceholder("CVC").click();
          page.getByPlaceholder("CVC").fill("8647");
          page.getByPlaceholder("Full name on card").click();
          page.getByPlaceholder("Full name on card").fill("Hari");
          page.getByTestId("hosted-payment-submit-button").click();
          assertThat(page.getByRole(AriaRole.MAIN)).containsText("Thank you for your booking.Reference Code: 3cbe4020-85f0-4818-a2a3-3e42ea17d480\r\n"
          		+ "Received: Payment Successful!Thank you for your booking.Reference Code: 37948e52-60ea-4b39-a7c3-777d724dcd3bGo to Home\r\n"
          		+ "");
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Go to Home")).click();
       
    }
  }

