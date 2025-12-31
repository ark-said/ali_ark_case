package pages;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class QualityAssurancePage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    @FindBy(xpath = "//a[contains(text(),'See all QA jobs')]")
    private WebElement seeAllJobsButton;

    @FindBy(id = "select2-filter-by-location-container")
    private WebElement locationFilter;

    @FindBy(id = "select2-filter-by-department-container")
    private WebElement departmentFilter;

    @FindBy(css = "div.position-list-item, div.job-item, li.job")
    private List<WebElement> jobListItems;

    private final By jobPosition = By.xpath(".//p[@class='position-title font-weight-bold']");
    private final By jobDepartment = By.xpath(".//span[@class='position-department text-large font-weight-600 text-primary']");
    private final By jobLocation = By.xpath(".//div[@class='position-location text-large']");
    private final By viewRoleButton = By.xpath(".//a[contains(text(),'View Role')]");

    public QualityAssurancePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickSeeAllJobs() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(seeAllJobsButton)).click();
        } catch (Exception e) {
            By fallback = By.xpath("//a[contains(text(),'jobs')]");
            wait.until(ExpectedConditions.elementToBeClickable(fallback)).click();
        }
    }

    public void filterIstanbul() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locationFilter)).click();
        } catch (Exception ignored) {}

        By istanbulOption = By.xpath("//select[@id='filter-by-location']/option[@class='job-location istanbulturkiye' and text()='Istanbul, Turkiye']");
        wait.until(ExpectedConditions.elementToBeClickable(istanbulOption)).click();
    }

    public void filterQA() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(departmentFilter)).click();
        } catch (Exception ignored) {}

        By qaOption = By.xpath("//select[@id='filter-by-department']/option[@class='job-team qualityassurance' and text()='Quality Assurance']");
        wait.until(ExpectedConditions.elementToBeClickable(qaOption)).click();
    }

    public List<WebElement> getJobList() {
        return jobListItems;
    }

    public boolean validateJobTexts() {
        if (jobListItems == null || jobListItems.isEmpty()) {
            throw new RuntimeException("Job list is empty");
        }

        for (WebElement job : jobListItems) {
            String position = job.findElement(jobPosition).getText().toLowerCase();
            String department = job.findElement(jobDepartment).getText().toLowerCase();
            String location = job.findElement(jobLocation).getText().toLowerCase();

            Assert.assertTrue(position.contains("quality assurance"));
            Assert.assertTrue(department.contains("quality assurance"));
            Assert.assertTrue(location.contains("istanbul"));
        }
        return true;
    }

    public void clickFirstViewRole() {
        WebElement firstJob = getJobList().get(0);
        WebElement viewRoleButton = firstJob.findElement(this.viewRoleButton);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", viewRoleButton
        );

        try {
            viewRoleButton.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewRoleButton);
        }
    }
}
