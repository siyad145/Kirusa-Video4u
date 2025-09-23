package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.Video4uBaseClass;
import page.Video4uPageClass;

public class Video4UTestclass extends Video4uBaseClass{
	

  Video4uPageClass ob;
  
  @BeforeTest
  public void Verifsetup()
  {
	  setup();
      ob = new Video4uPageClass(page); 
  }
  
  @Test(priority=0)
 public void VerifyLoginwithPh()
 {
	 ob.LoginWithPh();
	 
 }
  
  @Test(priority=1)
  public void VerifySearchcountryLogin() throws Exception
  {
	  ob.searchCountryLogin();
  }

  @Test(priority=2)
  public void VerifyInvalidEmail() throws Exception
  {
	  ob.InvalidEmail();
  }
  @Test(priority=3)
  public void verifLessPh()
  {
	  ob.lessPhoneNo();
  }
  @Test(priority=4)
  public void verifOTPsentMssg()
  {
	  ob.OTPsentMessage();
  }
  @Test(priority=5)
  public void VerifInvalidOTP()
  {
	  ob.invalidOTP();
  }
  @Test(priority=6)
  public void VerifcheckResendOTP() throws Exception
  {
	  ob.checkResendOTp();
  }
  @Test(priority=7)
  public void verifCheckOTPExpired() throws Exception
  {
	  ob.checkOTPExpired();
  }  
  @Test(priority=8)
  public void JoinAsTalent() throws Exception
  {
	  ob.JoinAsTalent();
  }
  @Test(priority=9)
  public void verifyBookWithotlogin()
  {
	  ob.bookwithoutLogin();
  }
  @Test(priority=10)
  public void VerifyFollow() throws Exception
  {
	  ob.follow();
  }
  @Test(priority=11)
  public void verifEditProfile() throws Exception
  {
	  ob.EditProfile();
  }  
  @Test(priority=12)
  public void verifBookingWithLogin() throws Exception
  {
	  ob.BookingWithlogin();
  } 
  @AfterTest
  public void teardown()
  {
	 page.close();
	 browser.close();
	 playwright.close();
  }
  
}

