package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.globaldata.GlobalDatas;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CommonStep {

	@Then("User should verify the status code is {int}")
	public void user_should_verify_the_status_code_is(int expStatusCode) {
		int actStatusCode = GlobalDatas.getGlobalDataInstance().getStatusCode();
		Assert.assertEquals("Verify status code ", expStatusCode, actStatusCode);

	}
	@Given("User sets bearer authorization for ClearCart endpoint")
	public void user_sets_bearer_authorization_for_clear_cart_endpoint() {

	}

	@When("User sends {string} request to the ClearCart endpoint")
	public void user_sends_request_to_the_clear_cart_endpoint(String string) {

	}

	@Then("Verify the response status code is {int}")
	public void verify_the_response_status_code_is(Integer int1) {

	}

	@Then("Verify the response message is {string}")
	public void verify_the_response_message_is(String string) {

	}
}
