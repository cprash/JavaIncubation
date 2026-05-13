package web.cucumber.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.junit.Assert;
import web.cucumber.helpers.TestContext;
import web.cucumber.pages.SignInPage;
import web.cucumber.utils.UserDetailsUtils;

import java.io.IOException;

public class SignInSignOutSteps {
    private TestContext testContext;

    public SignInSignOutSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("I am signed into my Account")
    public void iAmSignedIntoMyAccount() throws IOException, InvalidFormatException {
        SignInPage signInPage = testContext.getPageObjectManager().getHomePage().goToSignInPage();
        signInPage.signIn(UserDetailsUtils.getUsername(), UserDetailsUtils.getPwd());
    }

    @When("I sign out")
    public void iSignOut() {
        testContext.getPageObjectManager().getTopNavigationBarPage().clickSignOut();
    }

    @Then("Sign out should be successful")
    public void signoutShouldBeSuccessful() {
        Assert.assertTrue(testContext.getPageObjectManager().getSignInPage().getAuthLbl().isDisplayed());
    }
}
