package stepdefinitions;

import io.cucumber.java.en.When;
import pages.ProductsPage;

public class ProductSteps {

    ProductsPage products;

    @When("User prints all product names and prices")
    public void user_prints_all_product_names_and_prices() {

        products = new ProductsPage();

        products.getProductPageTitle();
        products.printAllProductNames();
    }

    @When("User sorts products by {string}")
    public void user_sorts_products_by(String sortType) {

        products = new ProductsPage();

        products.sortProducts(sortType);
        products.printProductNamesAndPrices();
    }
}