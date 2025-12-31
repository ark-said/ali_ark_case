package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.CareersPage;
import pages.HomePage;
import pages.JobDetailsPage;
import pages.QualityAssurancePage;

import java.time.Duration;

public class InsiderTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private HomePage homePage;
    private CareersPage careersPage;
    private QualityAssurancePage qaPage;
    private JobDetailsPage jobDetailsPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        homePage = new HomePage(driver);
        careersPage = new CareersPage(driver);
        qaPage = new QualityAssurancePage(driver, wait);
        jobDetailsPage = new JobDetailsPage(driver);
    }

    @Test
    public void insiderCareerTest() {
        driver.get("https://insiderone.com/");

        Assert.assertTrue(homePage.isHomePageOpened());
        homePage.acceptCookieBanner();

        careersPage.goToQAPage();

        qaPage.clickSeeAllJobs();
        qaPage.filterIstanbul();
        qaPage.filterQA();

        Assert.assertFalse(qaPage.getJobList().isEmpty());
        Assert.assertTrue(qaPage.validateJobTexts());

        String originalWindow = driver.getWindowHandle();
        qaPage.clickFirstViewRole();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        wait.until(ExpectedConditions.urlContains("jobs.lever.co"));
        Assert.assertTrue(jobDetailsPage.isLeverPage());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
