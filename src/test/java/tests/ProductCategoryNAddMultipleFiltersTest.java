package tests;

import core.BaseTest;
import core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ProductCategoryNAddMultipleFilters;

public class ProductCategoryNAddMultipleFiltersTest extends BaseTest {

    @Test
    public void verifyUserCanApplyMultipleFilters() {

        ProductCategoryNAddMultipleFilters page =
                new ProductCategoryNAddMultipleFilters(DriverManager.getDriver());

        page.clickSearchButton();
        page.clickElectronicsText();
        page.clickCellphoneNAccessoriesText();
        page.clickCellphoneNSmartphoneText();
        page.clickFiltersButton();


        boolean isSuccess = page.applyMultipleFilters();

        Assert.assertTrue(isSuccess, "Filter tags did not appear — filters failed to apply!");
    }
}
