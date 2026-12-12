package tests;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProductsPage;
import pages.LoginPage;
import utils.ExcelUtils;

import java.util.ArrayList;
import java.util.List;

import static java.util.Collections.reverseOrder;
import static java.util.Collections.sort;

public class ProductPageTest extends  baseTest {
    private ProductsPage productPage;

    @DataProvider(name = "productsData")
    public Object[][] provideProductData(java.lang.reflect.Method method) {
        String path = "/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/AutomationCapStone/src/test/java/resources/testdata/TestData.xlsx";
        Object[][] allRowsAndCols = ExcelUtils.getSheetData(path, "Products");

        List<Object[]> matchingRows = new ArrayList<>();
        String testName = method.getName();

        for (int r = 0; r < allRowsAndCols.length; r++) {
            String username = String.valueOf(allRowsAndCols[r][3]).trim();
            String password = String.valueOf(allRowsAndCols[r][4]).trim();
            String sortOption = allRowsAndCols[r][5] == null ? "" : String.valueOf(allRowsAndCols[r][5]).trim();
            String productName = allRowsAndCols[r][6] == null ? "" : String.valueOf(allRowsAndCols[r][6]).trim();
            String expectedResult = allRowsAndCols[r][7] == null ? "" : String.valueOf(allRowsAndCols[r][7]).trim();

            if (rowMatchesTest(testName, sortOption, productName, expectedResult)) {
                matchingRows.add(new Object[]{username, password, sortOption, productName, expectedResult});
            }
        }
        System.out.println("Test: " + testName + " | Matched rows: " + matchingRows.size());
        return matchingRows.toArray(new Object[0][]);
    }

    private boolean rowMatchesTest(String testName, String sortOption, String productName, String expectedResult) {
        switch (testName) {
            case "checkDescription":
                return "Each product card shows a description".equals(expectedResult);
            case "checkInventoryPageLoaded":
                return "Inventory page and product list are displayed".equals(expectedResult);
            case "checkSixProductCards":
                return "Six product cards are displayed".equals(expectedResult);
            case "checkProductImagesDisplayed":
                return "Product images are displayed".equals(expectedResult);
            case "checkAddToCartButtonsAvailable":
                return "Add to cart button is available for each product".equals(expectedResult);
            case "checkSorting":
                return !sortOption.isEmpty() && productName.isEmpty();
            case "checkInventoryBackToPage":
                return "Inventory page is displayed again".equals(expectedResult);
            case "checkDetailsProductName":
                return "Details page shows the selected product name".equals(expectedResult);
            case "checkDetailsProductPrice":
                return "Details page shows the selected product price".equals(expectedResult);
            case "checkCartBadgeDisplaysOne":
                return "Cart badge displays 1".equals(expectedResult);
            case "checkSortOpenAndRevisitInventory":
                return "Product details open and inventory can be revisited".equals(expectedResult);
            case "checkProductDetailsOpens":
                return !productName.isEmpty()
                        && sortOption.isEmpty()
                        && !"Details page shows the selected product name".equals(expectedResult)
                        && !"Details page shows the selected product price".equals(expectedResult)
                        && !"Inventory page is displayed again".equals(expectedResult)
                        && !"Cart badge displays 1".equals(expectedResult)
                        && !"Product details open and inventory can be revisited".equals(expectedResult);
            default:
                return false;
        }
    }

    @BeforeMethod
    public void login(){
        LoginPage loginpage=new LoginPage(driver);
        loginpage.setUsername("standard_user");
        loginpage.setPassword("secret_sauce");
        loginpage.clickLogin();

        this.productPage=new ProductsPage(driver);
    }

    @Test(dataProvider = "productsData")
    public void checkDescription(String username, String password, String sortOption, String productName, String expectedResult) {
        if("Each product card shows a description".equals(expectedResult)) {
            Assert.assertTrue(
                    productPage.areDescriptionDisplayed(),
                    "Expected all product descriptions on the Products page to be displayed and non-empty."
            );
        }
    }

    @Test(dataProvider = "productsData")
    public void checkInventoryPageLoaded(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Inventory page and product list are displayed".equals(expectedResult)) {
            return;
        }
        Assert.assertTrue(productPage.isInventoryPageDisplayed(), "Inventory page should be displayed.");
        Assert.assertFalse(productPage.getProductNames().isEmpty(), "Product list should not be empty.");
    }

    @Test(dataProvider = "productsData")
    public void checkSixProductCards(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Six product cards are displayed".equals(expectedResult)) {
            return;
        }
        Assert.assertEquals(productPage.getProductCount(),6, "Expected 6 product cards on the Products page.");
    }

    @Test(dataProvider = "productsData")
    public void checkSorting(String username, String password, String sortOption, String productName, String expectedResult) {
        // Only run this test on rows that specify a SortOption
        if (sortOption == null || sortOption.trim().isEmpty()) {
            return;
        }
        if (productName != null && !productName.trim().isEmpty()) {
            return; // handled by combined test below
        }

        String option = sortOption.trim();
        productPage.selectOptionDropDown(option);
        if ("Name (A to Z)".equals(option)){
            List<String>actual=productPage.getProductNames();
            List<String> expected=new ArrayList<>(actual);
            sort(expected);
            Assert.assertEquals(actual,expected,"Mismatch for sort: " + option);
        }
        else if ("Name (Z to A)".equals(option)){
            List<String>actual=productPage.getProductNames();
            List<String> expected=new ArrayList<>(actual);
            expected.sort(reverseOrder());
            Assert.assertEquals(actual,expected,"Mismatch for sort: " + option);
        }
        else if ("Price (low to high)".equals(option)){
            List<Double>actual=parsePrices(productPage.getProductPrices());;
            List<Double> expected=new ArrayList<>(actual);
            sort(expected);
            Assert.assertEquals(actual,expected,"Mismatch for sort: " + option);
        }
        else if ("Price (high to low)".equals(option)){
            List<Double>actual=parsePrices(productPage.getProductPrices());;
            List<Double> expected=new ArrayList<>(actual);
            expected.sort(reverseOrder());
            Assert.assertEquals(actual,expected,"Mismatch for sort: " + option);
        }
    }


    @Test(dataProvider = "productsData")
    public void checkProductDetailsOpens(String username, String password, String sortOption, String productName, String expectedResult) {
        if (productName == null || productName.trim().isEmpty()) {
            return;
        }
        if (sortOption != null && !sortOption.trim().isEmpty()) {
            return;
        }
        if (expectedResult != null && (
                expectedResult.contains("selected product name")
                        || expectedResult.contains("selected product price")
                        || expectedResult.contains("Inventory page is displayed again"))) {
            return;
        }

        productPage.openProductByName(productName.trim());
        Assert.assertTrue(productPage.isProductDetailsDisplayed(), "Details page should open for: " + productName);
    }

    @Test(dataProvider = "productsData")
    public void checkInventoryBackToPage(String username, String password, String sortOption, String productName, String expectedResult) {
        if(!"Inventory page is displayed again".equals(expectedResult)) {
            return;
        }
            productPage.openProductByName(productName.trim());
            productPage.backToProductPage();
            Assert.assertTrue(productPage.isInventoryPageDisplayed(), "Inventory page should be displayed.");
            Assert.assertFalse(productPage.getProductNames().isEmpty(), "Product list should not be empty.");
    }

    @Test(dataProvider = "productsData")
    public void checkProductImagesDisplayed(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Product images are displayed".equals(expectedResult)) {
            return;
        }
        Assert.assertTrue(productPage.imagesDisplayed(), "All product images should be displayed.");
    }

    @Test(dataProvider = "productsData")
    public void checkDetailsProductName(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Details page shows the selected product name".equals(expectedResult)) {
            return;
        }
        String expectedName = productName.trim();
        productPage.openProductByName(expectedName);
        String actualName = productPage.getProductName().trim();
        Assert.assertEquals(actualName, expectedName, "Details page product name did not match selected product.");
    }

    @Test(dataProvider = "productsData")
    public void checkDetailsProductPrice(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Details page shows the selected product price".equals(expectedResult)) {
            return;
        }
        String targetProduct = productName.trim();
        String expectedPrice = productPage.getProductPrice(targetProduct).trim();
        String actualPrice = productPage.getDetailsProductPrice().trim();
        Assert.assertEquals(actualPrice, expectedPrice, "Details page price did not match product price.");
    }

    @Test(dataProvider = "productsData")
    public void checkAddToCartButtonsAvailable(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Add to cart button is available for each product".equals(expectedResult)) {
            return;
        }
        Assert.assertTrue(productPage.areAddToCartButtonsEnabled(), "Add to cart button should be available for each product.");
    }

    @Test(dataProvider = "productsData")
    public void checkCartBadgeDisplaysOne(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Cart badge displays 1".equals(expectedResult)) {
            return;
        }
        productPage.addProductToCartByName(productName.trim());
        String actualBadge = productPage.getCartBadgeCount().trim();
        Assert.assertEquals(actualBadge, "1", "Cart badge should show 1 after adding: " + productName);
    }
    @Test(dataProvider = "productsData")
    public void checkSortOpenAndRevisitInventory(String username, String password, String sortOption, String productName, String expectedResult) {
        if (!"Product details open and inventory can be revisited".equals(expectedResult)) {
            return;
        }
        productPage.selectOptionDropDown(sortOption.trim());
        productPage.openProductByName(productName.trim());
        Assert.assertTrue(productPage.isProductDetailsDisplayed(), "Product details should open.");
        productPage.backToProductPage();
        Assert.assertTrue(productPage.isInventoryPageDisplayed(), "Inventory page should be revisited.");

    }
    private List<Double> parsePrices(List<String> rawPrices) {
        List<Double> prices = new ArrayList<>(rawPrices.size());
        for (String price : rawPrices) {
            prices.add(Double.parseDouble(price.replace("$", "").trim()));
        }
        return prices;
    }




}
