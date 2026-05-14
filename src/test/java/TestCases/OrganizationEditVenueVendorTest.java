package TestCases;

import org.testng.annotations.Test;
import pageObjects.OrganizationEditVenueVendor;

public class OrganizationEditVenueVendorTest extends BaseTest {
    @Test(priority = 5, dependsOnMethods = "TestCases.LoginTest.testLogin")
    public void testOrgedit() throws InterruptedException {
        organizationEditVenuePage = new OrganizationEditVenueVendor();
        organizationEditVenuePage.accountorg();
        organizationEditVenuePage.setHamburg();
    }
}
