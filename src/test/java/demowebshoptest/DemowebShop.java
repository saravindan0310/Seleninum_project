package demowebshoptest;

import org.testng.annotations.Test;

import basetest.BaseTest;
import demowebShopPages.BillingAddressPage;
import demowebShopPages.CheckoutPage;
import demowebShopPages.ConfirmationPage;
import demowebShopPages.LoginPage;
import demowebShopPages.PaymentPage;
import demowebShopPages.ProductPage;
import demowebShopPages.ShippingAddressPage;
import demowebShopPages.ShoppingCartPage;

public class DemowebShop extends BaseTest{
	@Test
	public void demowebShopReg() throws Throwable
	{
		ProductPage product = login.loginDetails("saravindan123@gmail.com", "Qwerty654321");
		
		ShoppingCartPage cart = product.productCatalogue();

		CheckoutPage checkout = cart.cartDetails("enjoy", "12345");
		
		BillingAddressPage bill =checkout.checkoutDetails("Chidambaram","siva nagar","608401", "8534057560");
		
		ShippingAddressPage shipping = bill.billingPage();
		
	    PaymentPage payment =  shipping.shippingAddress();
		
	    ConfirmationPage confirmation = payment.paymentDetails();

	    confirmation.confirmationDetails();
	}
	
}
