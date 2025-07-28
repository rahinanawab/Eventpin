package TestCases;

import org.testng.annotations.Test;
import pageObjects.Event;

public class EventTest extends BaseTest {
    @Test(priority = 2, dependsOnMethods = "TestCases.LoginTest.testLogin")
    public void testEvent() throws InterruptedException {
        eventPage = new Event();
        eventPage.navigateToEventPage();
        eventPage.setAddbtn();
        eventPage.setName();
        eventPage.setBannerimage();
        eventPage.setCategories();
        eventPage.setEventlink();
        eventPage.setStartdate();
        eventPage.setStarttime();
        eventPage.setEnddate();
        eventPage.setEndtime();
        eventPage.setVenue();
        eventPage.setVendor();
        eventPage.setLocation();
        eventPage.setAddress1();
        eventPage.setAddress2();
        eventPage.setCity();
        eventPage.setState();
        eventPage.setZipcode();
        eventPage.setCustom_recurrence();
        eventPage.setPincolor();
        eventPage.setPinicon();
        eventPage.setDescription();
        eventPage.setParkinginfo();
        eventPage.setAgeRange(20, -40);
        eventPage.setAddeventBtn();
        eventPage.navigateTodiscoverPage();
    }
}