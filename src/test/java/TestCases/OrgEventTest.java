package TestCases;

import org.testng.annotations.Test;
import pageObjects.OrgEvent;

public class OrgEventTest extends BaseTest{
    @Test(priority = 6, dependsOnMethods = "TestCases.LoginTest.testLogin")
    public void testEvent() throws InterruptedException {
        orgEventPage = new OrgEvent();
        orgEventPage.accountorg();
        orgEventPage.setHamburg();
        orgEventPage.setAddbtn();
        orgEventPage.setName();
        orgEventPage.setBannerimage();
        orgEventPage.setCategories();
        orgEventPage.setEventlink();
        orgEventPage.setStartdate();
        orgEventPage.setStarttime();
        orgEventPage.setEnddate();
        orgEventPage.setEndtime();
        orgEventPage.setVenue();
        orgEventPage.setVendor();
        orgEventPage.setLocation();
        orgEventPage.setAddress1();
        orgEventPage.setAddress2();
        orgEventPage.setCity();
        orgEventPage.setState();
        orgEventPage.setZipcode();
        orgEventPage.setCustom_recurrence();
        orgEventPage.setPincolor();
//        orgEventPage.setPinicon();
        orgEventPage.setDescription();
        orgEventPage.setParkinginfo();
        orgEventPage.setAgeRange(20, -40);
        orgEventPage.setAddeventBtn();
        orgEventPage.navigateTodiscoverPage();
    }
}
