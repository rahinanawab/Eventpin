package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class OrgEvent extends BasePage{
    private final By acco = By.xpath("//div[@class='MuiAvatar-root MuiAvatar-circular MuiAvatar-colorDefault css-t76jb0-MuiAvatar-root']");
    private final By org = By.xpath("(//div[@class='MuiBox-root css-fl4iwt'])[8]");
    private final By hamburg = By.cssSelector(".MuiSvgIcon-root.MuiSvgIcon-fontSizeMedium.css-715at-MuiSvgIcon-root");
    private final By editEvent = By.xpath("//li[2]/parent::ul[@class='MuiList-root MuiList-padding css-h4y409-MuiList-root']//li[3]");
    private final By addbtn = By.xpath("//button[normalize-space()='Add']");
    private final By name = By.xpath("//input[@id='name']");
    private final By bannerimage = By.xpath("//input[@id='bannerImage']");
    private final By categories = By.xpath("//div[@id='mui-component-select-categories']");
    private final By selectCheckbox = By.xpath("//ul//li//span//input[@class='PrivateSwitchBase-input css-1m9pwf3']");
    private final By eventlink = By.xpath("//input[@id='eventLink']");
    private final By startdate = By.xpath("(//button[@aria-label='Choose date'])[1]");
    private final By starttime = By.xpath("(//button[@aria-label='Choose time'])[1]");
    private final By enddate = By.xpath("//label[contains(text(), 'End Date')]/following::button[@aria-label='Choose date'][1]");
    private final By endtime = By.xpath("//label[contains(text(), 'End Time')]/following::button[@aria-label='Choose time'][1]");
    private final By venue = By.xpath("(//input[@role='combobox'])[1]");
    private final By vendor = By.xpath("(//input[@role='combobox'])[2]");
    private final By location = By.xpath("//input[@id='location.name']");
    private final By address1 = By.xpath("//input[@id='location.address.addressLine1']");
    private final By address2 = By.xpath("//input[@id='location.address.addressLine2']");
    private final By city = By.xpath("//input[@id='location.address.city']");
    private final By state = By.xpath("(//input[@role='combobox'])[3]");
    private final By custom_recurrence = By.cssSelector("div[class='MuiGrid-root MuiGrid-item MuiGrid-grid-xs-12 MuiGrid-grid-md-6 MuiGrid-grid-lg-2 css-1j97bjb-MuiGrid-root'] button[type='button']");
    private final By pincolor = By.xpath("//input[@name='pinColor']");
    private final By pinicon = By.xpath("//button[normalize-space()='Select Pin Icon']");
    private final By description = By.xpath("//textarea[@id='description']");
    private final By parkinginfo = By.xpath("//textarea[@id='parkingInfo']");
    private final By ageSliderThumbMin = By.xpath("(//span[@class='MuiSlider-thumb MuiSlider-thumbSizeMedium MuiSlider-thumbColorPrimary MuiSlider-thumb MuiSlider-thumbSizeMedium MuiSlider-thumbColorPrimary css-3pdsbv-MuiSlider-thumb'])[1]");
    private final By ageSliderThumbMax = By.xpath("(//span[@class='MuiSlider-thumb MuiSlider-thumbSizeMedium MuiSlider-thumbColorPrimary MuiSlider-thumb MuiSlider-thumbSizeMedium MuiSlider-thumbColorPrimary css-3pdsbv-MuiSlider-thumb'])[2]");
    private final By addeventBtn = By.xpath("//button[normalize-space()='Add']");

    private final Random random = new Random();

    public void accountorg() throws InterruptedException {
        Thread.sleep(2000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        Thread.sleep(2000);
        WebElement accodropdown = wait.until(ExpectedConditions.presenceOfElementLocated(acco));
        Thread.sleep(1000);
        accodropdown.click();
        Thread.sleep(1000);
        WebElement orgopen = wait.until(ExpectedConditions.presenceOfElementLocated(org));
        Thread.sleep(1000);
        orgopen.click();
        Thread.sleep(1000);
    }

    private String getRandomString(int length) {
        String characters = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            result.append(characters.charAt(random.nextInt(characters.length())));
        }
        return result.toString();
    }
    public void setHamburg() throws InterruptedException {
        Thread.sleep(2000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        Thread.sleep(2000);
        WebElement hamdropdown = wait.until(ExpectedConditions.presenceOfElementLocated(hamburg));
        Thread.sleep(1000);
        hamdropdown.click();
        Thread.sleep(1000);
        WebElement editorgevent = wait.until(ExpectedConditions.presenceOfElementLocated(editEvent));
        Thread.sleep(1000);
        editorgevent.click();
        Thread.sleep(1000);
    }

    public void setAddbtn() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(addbtn));
        addButton.click();
        Thread.sleep(2000);
    }
    public void setName() throws InterruptedException {
        driver.findElement(name).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setBannerimage() throws InterruptedException {
        driver.findElement(bannerimage).sendKeys("C:\\Users\\Maze Digital\\Pictures\\Screenshots\\Screenshot 2025-07-14 203433.png");
        Thread.sleep(1000);
    }

    public void setCategories() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.findElement(categories).click();
        Thread.sleep(1000);
        List<WebElement> items = driver.findElements(selectCheckbox);
        System.out.println("List items found: " + items.size());
        if (items.size() < 2) {
            System.out.println("Less than 2 items found!");
            return;
        }
        Collections.shuffle(items, new Random());
        int clicked = 0;
        for (WebElement item : items) {
            try {
                item.click();
                clicked++;
            } catch (Exception e) {
                System.out.println("Could not click list item: " + e.getMessage());
            }

            if (clicked == 2) break;
        }
        Thread.sleep(1000);
        new Actions(driver).moveByOffset(10, 10).click().perform();
        Thread.sleep(1000);
    }

    public void setEventlink() throws InterruptedException {
        String[] urls = {
                "https://example.com",
                "https://google.com",
                "https://github.com",
                "https://wikipedia.org",
                "https://stackoverflow.com"
        };
        Random rand = new Random();
        String randomUrl = urls[rand.nextInt(urls.length)];
        driver.findElement(eventlink).sendKeys(randomUrl);
        Thread.sleep(1000);
    }

    public void setStartdate(){
        driver.findElement(startdate).click();
        List<WebElement> allDates = driver.findElements(By.cssSelector("button.MuiPickersDay-root"));
        for (WebElement date : allDates) {
            if (date.getText().equals("15")) {
                date.click();
                break;
            }
        }
    }
    public void setStarttime() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        driver.findElement(starttime).click();
        WebElement hour = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@aria-label='12 hours']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hour);
        hour.click();
        WebElement minute = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@aria-label='5 minutes']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", minute);
        minute.click();
        WebElement pm = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@aria-label='AM']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pm);
        pm.click();
        WebElement okBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='OK']")));
        okBtn.click();
        Thread.sleep(1000);

    }
    public void setEnddate() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        Thread.sleep(1000);
        driver.findElement(enddate).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button.MuiPickersDay-root")));
        List<WebElement> endDates = driver.findElements(By.cssSelector("button.MuiPickersDay-root"));

        for (WebElement date : endDates) {
            if (date.isDisplayed() && date.getText().equals("20")) {
                date.click();
                break;
            }
        }
        Thread.sleep(1000);
    }
    public void setEndtime() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        driver.findElement(endtime).click();
        WebElement hour1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@aria-label='4 hours']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hour1);
        hour1.click();
        WebElement minute1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@aria-label='5 minutes']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", minute1);
        minute1.click();
        WebElement pm1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@aria-label='AM']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pm1);
        pm1.click();
        WebElement okBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='OK']")));
        okBtn1.click();
        Thread.sleep(2000);
    }
    public void setVenue() throws InterruptedException {
        String[] venues = {
                "Taha VANUE 2", "org event", "test org venue", "Taha ki orgnization", "test venue", "tkpcgy", "sfbpzx", "new Hai Venue"
        };
        String randomVenue = venues[new Random().nextInt(venues.length)];
        int retries = 3;
        while (retries-- > 0) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
                WebElement venueInput = wait.until(ExpectedConditions.elementToBeClickable(venue));
                venueInput.click();
                Thread.sleep(300);
                venueInput = wait.until(ExpectedConditions.presenceOfElementLocated(venue));
                venueInput.clear();
                venueInput.sendKeys(randomVenue);
                Thread.sleep(800);
                venueInput.sendKeys(Keys.ARROW_DOWN);
                Thread.sleep(300);
                venueInput.sendKeys(Keys.ENTER);
                Thread.sleep(500);
                break;
            } catch (StaleElementReferenceException e) {
                System.out.println("StaleElementException encountered. Retrying...");
                Thread.sleep(500);
            } catch (Exception e) {
                e.printStackTrace();
                break;
            }
        }
    }
    public void setVendor() throws InterruptedException {
        String[] vendors = {
                "test org venue", "tkpcgy", "sfbpzx", "new Hai Venue"
        };
        String randomVendor = vendors[random.nextInt(vendors.length)];
        WebElement vendorInput = driver.findElement(vendor);
        vendorInput.click();
        Thread.sleep(500);
        vendorInput.sendKeys(randomVendor);
        Thread.sleep(1000);
        vendorInput.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(300);
        vendorInput.sendKeys(Keys.ENTER);
        Thread.sleep(1000);

    }
    public void setLocation() throws InterruptedException {
        driver.findElement(location).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setAddress1() throws InterruptedException {
        driver.findElement(address1).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setAddress2() throws InterruptedException {
        driver.findElement(address2).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setCity() throws InterruptedException {
        driver.findElement(city).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setState() throws InterruptedException {
        String[] states = {
                "Alabama", "Alaska", "Arizona", "Arkansas", "California", "Colorado",
                "Connecticut", "Delaware", "Florida", "Georgia", "Hawaii", "Idaho",
                "Illinois", "Indiana", "Iowa", "Kansas", "Kentucky", "Louisiana",
                "Maine", "Maryland", "Massachusetts", "Michigan", "Minnesota",
                "Mississippi", "Missouri", "Montana", "Nebraska", "Nevada",
                "New Hampshire", "New Jersey", "New Mexico", "New York",
                "North Carolina", "North Dakota", "Ohio", "Oklahoma", "Oregon",
                "Pennsylvania", "Rhode Island", "South Carolina", "South Dakota",
                "Tennessee", "Texas", "Utah", "Vermont", "Virginia", "Washington, D.C.",
                "West Virginia", "Wisconsin", "Wyoming"
        };

        String randomState = states[random.nextInt(states.length)];
        WebElement stateInput = driver.findElement(state);
        stateInput.click();
        Thread.sleep(500);
        stateInput.sendKeys(randomState);
        Thread.sleep(1000);
        stateInput.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(300);
        stateInput.sendKeys(Keys.ENTER);
        Thread.sleep(1000);
    }
    public void setZipcode() throws InterruptedException {
        int randomNum = (int) (Math.random() * 90000) + 10000;
        String fiveDigit = String.valueOf(randomNum);
        System.out.println("Generated Number: " + fiveDigit);
        WebElement inputField = driver.findElement(By.xpath("//input[@id='location.address.zip']"));
        inputField.clear();
        inputField.sendKeys(fiveDigit);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('location.address.zip').value='" + fiveDigit + "';");
        js.executeScript("document.getElementById('location.address.zip').dispatchEvent(new Event('input'));");
        Thread.sleep(4000);
    }
    public void setCustom_recurrence() throws InterruptedException {

        WebElement toggleSwitch = driver.findElement(By.xpath("//input[@name='isRecurring']"));
        String isChecked = toggleSwitch.getAttribute("aria-checked");
        if (!"true".equals(isChecked)) {
            toggleSwitch.click();
        }
        String updatedCheck = toggleSwitch.getAttribute("aria-checked");
        System.out.println("Switch checked: " + updatedCheck);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        WebElement customrecurranceDropdown = wait.until(ExpectedConditions.elementToBeClickable(custom_recurrence));
        customrecurranceDropdown.click();
        Thread.sleep(1000);

        int[] numbersToEnter = {2, 3, 4, 5};
        Thread.sleep(1000);
        int selectedNumber = numbersToEnter[new Random().nextInt(numbersToEnter.length)];
        System.out.println("Selected Number: " + selectedNumber);
        By numberInputLocator = By.xpath("//label[text()='Repeat every']/following::input[1]");
        WebElement numberInput = wait.until(ExpectedConditions.elementToBeClickable(numberInputLocator));
        numberInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        numberInput.sendKeys(Keys.DELETE);
        numberInput.sendKeys(String.valueOf(selectedNumber));
        Thread.sleep(1000);

        By frequencyDropdownLocator = By.xpath("//label[text()='Frequency']/following::div[contains(@class, 'MuiSelect-root')]");
        WebElement frequencyDropdown = wait.until(ExpectedConditions.elementToBeClickable(frequencyDropdownLocator));
        frequencyDropdown.click();
        By dropdownOptionsLocator = By.xpath("//div[@id='menu-frequency']//li");
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptionsLocator));

        int randomIndex = new Random().nextInt(options.size());
        WebElement randomOption = options.get(randomIndex);

        String selectedText = randomOption.getText().trim();
        System.out.println("Selected Frequency: " + selectedText);
        randomOption.click();
        Thread.sleep(1000);

        Actions actions = new Actions(driver);
        actions.moveByOffset(10, 10).click().perform();
        Thread.sleep(1000);
    }
    public void setPinicon() throws InterruptedException {
        driver.findElement(pinicon).click();
        driver.findElement(By.xpath("//div[@class='MuiDialogContent-root css-3fgd3y-MuiDialogContent-root']//div[6][1]")).click();
        Thread.sleep(3000);
    }
    public void setPincolor() throws InterruptedException {
        WebElement colorInput = driver.findElement(pincolor);
        String colorValue = "#DB37E6";

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", colorInput);

        String script =
                "const input = arguments[0];" +
                        "const value = arguments[1];" +
                        "const lastValue = input.value;" +
                        "input.value = value;" +
                        "const event = new Event('input', { bubbles: true });" +
                        "event.simulated = true;" +
                        "const tracker = input._valueTracker;" +
                        "if (tracker) { tracker.setValue(lastValue); }" +
                        "input.dispatchEvent(event);" +
                        "input.dispatchEvent(new Event('change', { bubbles: true }));";

        ((JavascriptExecutor) driver).executeScript(script, colorInput, colorValue);

        Thread.sleep(2000);
    }
    public void setDescription() throws InterruptedException {
        driver.findElement(description).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setParkinginfo() throws InterruptedException {
        driver.findElement(parkinginfo).sendKeys(getRandomString(6));
        Thread.sleep(1000);
    }
    public void setAgeRange(int minPercent, int maxPercent) throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        WebElement minThumb = driver.findElement(ageSliderThumbMin);
        WebElement maxThumb = driver.findElement(ageSliderThumbMax);

        Actions actions = new Actions(driver);

        // Move min thumb
        actions.clickAndHold(minThumb)
                .moveByOffset(minPercent, 0)
                .release()
                .perform();

        Thread.sleep(1000);

        // Move max thumb
        actions.clickAndHold(maxThumb)
                .moveByOffset(-100 + maxPercent, 0) // -100 to go back left, adjust as needed
                .release()
                .perform();

        Thread.sleep(1000);
    }
    public void setAddeventBtn() throws InterruptedException {
        driver.findElement(addeventBtn).click();
        Thread.sleep(3000);
    }
    public void navigateTodiscoverPage() throws InterruptedException {
        driver.get("https://eventpin-api.mazedigital.us/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        Thread.sleep(4000);
    }
}
