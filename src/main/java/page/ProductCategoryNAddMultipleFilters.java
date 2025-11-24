package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductCategoryNAddMultipleFilters extends BasePage {

    public ProductCategoryNAddMultipleFilters(WebDriver driver) {
        super(driver);
    }


    @FindBy(id = "gh-search-btn")
    private WebElement searchButton;

    @FindBy(xpath = "//a[text()='Electronics']")
    private WebElement electronicsText;

    @FindBy(xpath = "//a[contains(text(),'Cell Phones & Accessories')]")
    private WebElement cellphoneNAccessoriesText;

    @FindBy(xpath = "/html/body/div[3]/div[3]/section[2]/section/div/ul/li/section/div/ul/li[4]/span/a")
    private WebElement cellphoneNSmartphoneText;

    // FILTER POPUP
    @FindBy(xpath = "/html/body/div[3]/div[3]/section[3]/section[2]/div/ul/li[9]/button")
    private WebElement filtersButton;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[3]/div/div[21]/button/h3")
    private WebElement conditionText;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[3]/div/div[21]/div/div/fieldset/div/ul/li[1]/div/div/label/span[1]")
    private WebElement conditionNewText;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[3]/div/div[22]/button/h3")
    private WebElement priceText;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[3]/div/div[22]/div/div/fieldset/div/ul/li[2]/div/label/span")
    private WebElement priceUnderText;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[3]/div/div[25]/button/h3")
    private WebElement itemLocText;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[3]/div/div[25]/div/div/fieldset/div/ul/li[2]/div/label/span")
    private WebElement itemLocUSText;

    @FindBy(xpath = "/html/body/div[4]/div[3]/section[3]/div[1]/div/div[2]/div[4]/div/div/button")
    private WebElement applyButton;

    // ACTION METHODS
    public void clickSearchButton() {
        waitForVisibility(searchButton);
        searchButton.click();
    }

    public void clickElectronicsText() {
        waitForVisibility(electronicsText);
        electronicsText.click();
    }

    public void clickCellphoneNAccessoriesText() {
        waitForVisibility(cellphoneNAccessoriesText);
        cellphoneNAccessoriesText.click();
    }

    public void clickCellphoneNSmartphoneText() {
        waitForVisibility(cellphoneNSmartphoneText);
        cellphoneNSmartphoneText.click();
    }

    public void clickFiltersButton() {
        waitForVisibility(filtersButton);
        filtersButton.click();
    }

    public boolean applyMultipleFilters() {
        try {
            // CONDITION
            waitForVisibility(conditionText);
            conditionText.click();

            waitForVisibility(conditionNewText);
            conditionNewText.click();

            // PRICE
            waitForVisibility(priceText);
            priceText.click();

            waitForVisibility(priceUnderText);
            priceUnderText.click();

            // ITEM LOCATION
            waitForVisibility(itemLocText);
            itemLocText.click();

            waitForVisibility(itemLocUSText);
            itemLocUSText.click();

            // APPLY FILTERS
            waitForVisibility(applyButton);
            applyButton.click();

            return true;   // <= WAJIB DITAMBAHKAN

        } catch (Exception e) {
            System.out.println("Error saat apply filters: " + e.getMessage());
            return false;
        }
    }

}
