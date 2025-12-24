package stepdefinitions;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pages.BookingPage;

public class BookingSteps {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;
    BookingPage bookingPage;

    @Before
    public void setup() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(1920, 1080)
        );

        page = context.newPage();
        bookingPage = new BookingPage(page);
    }

    @Given("user opens Royal Brothers website")
    public void user_opens_website() {
        bookingPage.openWebsite();
    }

    @When("user selects city {string}")
    public void user_selects_city(String city) {
        bookingPage.selectCity(city);
    }

    @When("user enters booking time interval")
    public void user_enters_booking_time_interval() {
        bookingPage.enterBookingTimeInterval();
    }

    @When("user clicks search")
    public void user_clicks_search() {
        bookingPage.clickSearch();
    }
    @Then("applied date and time should be visible")
    public void applied_date_and_time_should_be_visible() {
        bookingPage.validateAppliedDateAndTime();
    }
    @When("user applies location filter {string}")
    public void user_applies_location_filter(String location) {
        bookingPage.applyLocationFilter(location);
    }
    @Then("user collects bike data and validates location {string}")
    public void user_collects_bike_data_and_validates_location(String location) {
        bookingPage.collectAndValidateBikeData(location);
    }




    @After
    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
