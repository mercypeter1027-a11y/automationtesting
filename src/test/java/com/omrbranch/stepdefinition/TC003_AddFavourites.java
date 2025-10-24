package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.omrbranch.CategoryList.CategoryList;
import org.omrbranch.CategoryList.CategoryList_Output_Pojo;
import org.omrbranch.CategoryList.ChildCatList;
import org.omrbranch.ManageUser.UserFavourite_Input_Pojo;
import org.omrbranch.ManageUser.UserFavourite_Output_Pojo;
import org.omrbranch.ProductList.ProductList;
import org.omrbranch.ProductList.ProductList_Input_pojo;
import org.omrbranch.ProductList.ProductList_Output_pojo;
import org.omrbranch.ProductList.Variation;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC003_AddFavourites extends BaseClass {
	Response response;
	String logtoken;
	ArrayList<CategoryList> data;
	ArrayList<ProductList> productData;

	@Given("User sets headers for category list")
	public void user_sets_headers_for_category_list() {
		initRestAssured();
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to the CategoryList endpoint")
	public void user_sends_request_to_the_category_list_endpoint(String type) {
		response = getRequest(type, Endpoints.GETCATEGORY);
		int statusCode = getStatusCode(response);
		System.out.println("Category List Status Code: " + statusCode);
	}

	@Then("User should verify the category response message is {string}")
	public void user_should_verify_the_category_response_message_is(String expectedMessage) {
		CategoryList_Output_Pojo category_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		data = category_Output_Pojo.getData();
	}

	@Then("User saves the category ID for main category {string} and subcategory {string}")
	public void user_saves_the_category_id_for_main_category_and_subcategory(String mainCategory, String subCategory) {
		for (CategoryList categoryList : data) {
			String name = categoryList.getName();
			if (name.equals(mainCategory)) {
				ArrayList<ChildCatList> child_cat_list = categoryList.getChild_cat_list();
				for (ChildCatList childcatlist : child_cat_list) {
					String childCatName = childcatlist.getName();
					if (childCatName.equals(subCategory)) {
						int categoryId = childcatlist.getId();
						String categoryIdText = String.valueOf(categoryId);
						GlobalDatas.getGlobalDataInstance().setCategoryId(categoryId);
						GlobalDatas.getGlobalDataInstance().setCategoryIdText(categoryIdText);

						System.out.println("Saved Category ID: " + categoryIdText);
						break;
					}
				}
				break;
			}
		}
	}

	@Given("User sets headers for product list")
	public void user_sets_headers_for_product_list() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@Given("User sets request body with saved category ID and page number {string}")
	public void user_sets_request_body_with_saved_category_id_and_page_number(String pageNumber) {
		ProductList_Input_pojo product_Input_Pojo = new ProductList_Input_pojo(
				GlobalDatas.getGlobalDataInstance().getCategoryIdText(), pageNumber);
		addPayload(product_Input_Pojo);
	}

	@When("User sends {string} request to the ProductList endpoint")
	public void user_sends_request_to_the_product_list_endpoint(String type) {
		response = getRequest(type, Endpoints.GETPRODUCT);
		int statusCodeProduct = getStatusCode(response);
		System.out.println("Product List Status Code: " + statusCodeProduct);
	}

	@Then("User should verify the product response message is {string}")
	public void user_should_verify_the_product_response_message_is(String expectedMessage) {
		ProductList_Output_pojo product_Output_Pojo = response.as(ProductList_Output_pojo.class);
		productData = product_Output_Pojo.getData();
	}

	@Then("User saves the variant ID of product {string} with specification {string}")
	public void user_saves_the_variant_id_of_product(String productName, String specification) {
		for (ProductList productList : productData) {
			if (productList.getName().equals(productName)) {
				int productId = productList.getId();
				String productIdText = String.valueOf(productId);

				GlobalDatas.getGlobalDataInstance().setProductId(productId);
				GlobalDatas.getGlobalDataInstance().setProductIdText(productIdText);
				System.out.println("Saved Product ID: " + productIdText);

				for (Variation variation : productList.getVariations()) {
					if (variation.getSpecifications().equals(specification)) {
						int variationId = variation.getId();
						String variationIdText = String.valueOf(variationId);

						GlobalDatas.getGlobalDataInstance().setVariationId(variationId);
						GlobalDatas.getGlobalDataInstance().setVariationIdText(variationIdText);
						GlobalDatas.getGlobalDataInstance().setSpecification(specification);

						System.out.println("Saved Variation ID: " + variationIdText);
						return;
					}
				}
			}
		}
	}

	@Then("User should verify the specification is {string}")
	public void user_should_verify_the_specification_is(String expectedSpec) {
		Assert.assertEquals("Specification mismatch", expectedSpec,
				GlobalDatas.getGlobalDataInstance().getSpecification());
	}

	@Given("User sets bearer authorization using the saved logtoken for favourites")
	public void user_sets_bearer_authorization_using_the_saved_logtoken_for_favourites() {
		initRestAssured();
		List<Header> headerList = new ArrayList<>();
		headerList.add(new Header("accept", "application/json"));
		headerList.add(new Header("Content-Type", "application/json"));
		headerList.add(new Header("Authorization", "Bearer " + logtoken));

		Headers headers = new Headers(headerList);
		addHeaders(headers);
	}

	@Given("User sets request body with saved variant ID to add to favourites")
	public void user_sets_request_body_with_saved_variant_id_to_add_to_favourites() {
		String productIdText = GlobalDatas.getGlobalDataInstance().getProductIdText();
		String variationIdText = GlobalDatas.getGlobalDataInstance().getVariationIdText();
		UserFavourite_Input_Pojo input = new UserFavourite_Input_Pojo(productIdText, variationIdText);
		addPayload(input);
	}

	@When("User sends {string} request to the ManageFavourites endpoint")
	public void user_sends_request_to_the_manage_favourites_endpoint(String type) {
		response = getRequest(type, Endpoints.GETMANAGEUSERFAVOURITES);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
		System.out.println("Favourites Status Code: " + statusCode);
	}

	@Then("User should verify the favourites response message is {string}")
	public void user_should_verify_the_favourites_response_message_is(String expectedMessage) {
		UserFavourite_Output_Pojo output = response.as(UserFavourite_Output_Pojo.class);
		String actualMessage = output.getMessage();
		GlobalDatas.getGlobalDataInstance().setFavouriteMessage(actualMessage);
		Assert.assertEquals("Favourite response message mismatch", expectedMessage, actualMessage);
		System.out.println("Response Message: " + actualMessage);
	}

	@When("User sends {string} request to the GetFavourites endpoint")
	public void user_sends_request_to_the_get_favourites_endpoint(String type) {
		response = getRequest(type, Endpoints.GETFAVOURITES);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);
		System.out.println("Get Favourites Status Code: " + statusCode);
	}

	@Then("User should verify the favourites list response message is {string}")
	public void user_should_verify_the_favourites_list_response_message_is(String expectedMessage) {
		UserFavourite_Output_Pojo output = response.as(UserFavourite_Output_Pojo.class);
		String actualMessage = output.getMessage();
		Assert.assertEquals("Favourites list message mismatch", expectedMessage, actualMessage);
		System.out.println("Favourites List Response: " + actualMessage);
	}
}