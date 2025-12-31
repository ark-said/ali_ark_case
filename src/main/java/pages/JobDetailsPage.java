package pages;

import org.openqa.selenium.WebDriver;

public class JobDetailsPage {
    private WebDriver driver;

    public JobDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLeverPage() {
        try {
            String url = driver.getCurrentUrl();
            return url != null && url.toLowerCase().contains("jobs.lever.co");
        } catch (Exception e) {
            return false;
        }
    }
}
