package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import java.util.List;

/**
 * Page Object untuk halaman Shopping Cart
 * URL: http://demowebshop.tricentis.com/cart
 */
public class CartPage extends BasePage {

    // Locators
    @FindBy(className = "cart-item-row")
    private List<WebElement> cartItems;

    @FindBy(name = "removefromcart")
    private List<WebElement> removeCheckboxes;

    @FindBy(name = "updatecart")
    private WebElement updateCartButton;

    @FindBy(name = "continueshopping")
    private WebElement continueShoppingButton;

    @FindBy(className = "product-unit-price")
    private List<WebElement> productPrices;

    @FindBy(className = "product-subtotal")
    private List<WebElement> productSubtotals;

    @FindBy(className = "cart-total")
    private WebElement cartTotal;

    @FindBy(name = "itemquantity")
    private List<WebElement> quantityInputs;

    @FindBy(className = "order-summary-content")
    private WebElement emptyCartMessage;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "termsofservice")
    private WebElement termsCheckbox;

    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Page Actions

    // Buka halaman cart
    public void goToCartPage() {
        driver.get("http://demowebshop.tricentis.com/cart");
        wait.until(ExpectedConditions.urlContains("/cart"));
    }

    // Dapatkan jumlah item di cart
    public int getItemCount() {
        // Menunggu semua item terlihat
        wait.until(ExpectedConditions.visibilityOfAllElements(cartItems));
        return cartItems.size();
    }

    // Hapus item dari cart
    public void removeItem(int itemIndex) {
        if (itemIndex >= 0 && itemIndex < removeCheckboxes.size()) {
            click(removeCheckboxes.get(itemIndex));
            click(updateCartButton);
            // Menunggu item lama hilang
            wait.until(ExpectedConditions.stalenessOf(cartItems.get(0)));
        }
    }

    // Update quantity item
    public void updateQuantity(int itemIndex, int quantity) {
        if (itemIndex >= 0 && itemIndex < quantityInputs.size()) {
            WebElement qtyInput = quantityInputs.get(itemIndex);
            qtyInput.clear();
            qtyInput.sendKeys(String.valueOf(quantity));
            click(updateCartButton);
            // Menunggu total cart diperbarui
            waitForVisible(cartTotal);
        }
    }

    // Dapatkan total cart
    public String getTotal() {
        waitForVisible(cartTotal);
        return getText(cartTotal);
    }

    // Continue shopping
    public void continueShopping() {
        click(continueShoppingButton);
    }

    // Cek apakah cart kosong
    public boolean isEmpty() {
        try {
            return isDisplayed(emptyCartMessage) && getText(emptyCartMessage).contains("Your Shopping Cart is empty!");
        } catch (Exception e) {
            return false;
        }
    }

    // Checkout
    public void checkout() {
        click(termsCheckbox); // Centang terms
        click(checkoutButton);
    }

    // Dapatkan nama produk di cart
    public String getProductName(int index) {
        if (index >= 0 && index < cartItems.size()) {
            // Menggunakan By.className() untuk mencari elemen di dalam item cart
            return cartItems.get(index).findElement(By.className("product-name")).getText();
        }
        return "";
    }
}