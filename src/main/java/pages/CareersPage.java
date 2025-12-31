package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CareersPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Careers')]")
    private WebElement careersHeader;

    @FindBy(xpath = "//ul[@class='glide__slides']")
    private WebElement locationsBlock;

    @FindBy(xpath = "//div[@class='col-12 d-flex flex-wrap p-0 career-load-more']")
    private WebElement teamsBlock;

    @FindBy(xpath = "//div[@class='elementor-widget-container']//div[@class='elementor-swiper']")
    private WebElement lifeAtInsiderBlock;

    @FindBy(xpath = "//a[contains(text(),'quality-assurance')]")
    private WebElement qaPageLink;

    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isLocationsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(locationsBlock)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTeamsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(teamsBlock)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLifeAtInsiderDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(lifeAtInsiderBlock)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void goToQAPage() {
        driver.get("https://useinsider.com/careers/quality-assurance/");
    }

    public boolean isCareersHeaderVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(careersHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
