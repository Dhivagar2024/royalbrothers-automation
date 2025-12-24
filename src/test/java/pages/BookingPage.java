package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.Assert;
import com.microsoft.playwright.Locator;

import java.util.List;

public class BookingPage {

    private final Page page;

    public BookingPage(Page page) {
        this.page = page;
    }

    public void openWebsite() {
        page.navigate("https://www.royalbrothers.com/");
        page.waitForLoadState();
    }

    public void selectCity(String city) {
        page.waitForSelector(
                "#autocomplete-input",
                new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE)
        );

        page.fill("#autocomplete-input", city);
        page.click("img[alt='Select " + city + "']");
    }

    public void enterBookingTimeInterval() {

        // ========= PICKUP DATE =========
        page.locator("input[name='pickup']:visible").click();
        page.locator("div.picker--opened div[aria-label='28 Dec, 2025']").click();

        // ========= PICKUP TIME =========
        page.locator("input[name='pickup_time']:visible").click();
        page.locator("div.picker--opened li[aria-label='10:00 AM']").click();

        // ========= DROPOFF DATE =========
        page.locator("input[name='dropoff']:visible").click();
        page.locator("div.picker--opened div[aria-label='30 Dec, 2025']").click();

        // ========= DROPOFF TIME =========
        page.locator("input[name='dropoff_time']:visible").click();
        page.locator("div.picker--opened li[aria-label='9:30 PM']").click();
        page.keyboard().press("Escape");
    }

    public void clickSearch() {

        page.waitForSelector(
                "button:has-text('Search'):visible",
                new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE)
        );

        page.locator("button:has-text('Search'):visible").click();
    }

    public void validateAppliedDateAndTime() {

        String pickupDate =
                page.locator("input[name='pickup']:visible")
                        .first()
                        .getAttribute("data-selected");

        String pickupTime =
                page.locator("input[name='pickup_time']:visible")
                        .first()
                        .getAttribute("data-selected");

        String dropoffDate =
                page.locator("input[name='dropoff']:visible")
                        .first()
                        .getAttribute("data-selected");

        String dropoffTime =
                page.locator("input[name='dropoff_time']:visible")
                        .first()
                        .getAttribute("data-selected");

        System.out.println("Pickup Date  : " + pickupDate);
        System.out.println("Pickup Time  : " + pickupTime);
        System.out.println("Dropoff Date : " + dropoffDate);
        System.out.println("Dropoff Time : " + dropoffTime);

        Assert.assertNotNull(pickupDate, "Pickup date not applied");
        Assert.assertTrue(pickupDate.contains("2025-12-28"),
                "Pickup date not applied correctly");

        Assert.assertNotNull(pickupTime, "Pickup time not applied");

        Assert.assertNotNull(dropoffDate, "Dropoff date not applied");
        Assert.assertTrue(dropoffDate.contains("2025-12-30"),
                "Dropoff date not applied correctly");

        Assert.assertNotNull(dropoffTime, "Dropoff time not applied");
    }
    public void applyLocationFilter(String location) {

        // Open Location filter panel
        page.locator("div:has-text('Location')").first().click();

        // ✅ Click ONLY DESKTOP location (for=loc_xx)
        page.locator("label[for^='loc_']:has-text('" + location + "')")
                .first()
                .click();
        page.locator("button:has-text('Apply Filter')")
                .click();

        page.waitForLoadState(LoadState.NETWORKIDLE);
    }
    public void collectAndValidateBikeData(String expectedLocation) {

        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Capture ALL visible bike names at once
        List<String> bikeModels =
                page.locator("h6.bike_name").allInnerTexts();

        // Capture all availability texts (dropdown or placeholder)
        List<String> availabilityTexts =
                page.locator(
                        "span.dropdown-selected, select[name='location'] option[selected], select[name='location'] option:first-child"
                ).allInnerTexts();

        int bikeCount = bikeModels.size();
        Assert.assertTrue(bikeCount > 0, "No bikes found after applying location filter");

        System.out.println("Total Bikes Processed: " + bikeCount);
        System.out.println("================================");

        for (int i = 0; i < bikeCount; i++) {

            String bikeModel = bikeModels.get(i).trim();
            String availableAt = availabilityTexts.get(i).trim();

            System.out.println("Bike Model   : " + bikeModel);
            System.out.println("Available At : " + availableAt);
            System.out.println("--------------------------------");

            // Validate ONLY when real location is present
            if (!availableAt.equalsIgnoreCase("Select pickup location")) {
                Assert.assertTrue(
                        availableAt.contains(expectedLocation),
                        "Bike available at wrong location: " + availableAt
                );
            }
        }
    }








}



