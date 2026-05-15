import { test, expect } from "fixtures/base-test.js";

test("Verify invalid user login.", async ({
  homePage,
  signupLoginPage
}) => {
  test.slow();

  await homePage.navigate("/");
  await expect.poll(() => homePage.isOnHomePage(), {
    message: "User is not on the Home Page.",
  }).toBeTruthy();

  await homePage.clickSignupLogin();
  await expect(signupLoginPage.isLoginTextVisible(),"Login text is not visible.").toBeTruthy();
  
  await signupLoginPage.enterLoginCredentials("ahmed@yopmail.com", "password");
  await signupLoginPage.clickLoginButton();

  await expect(signupLoginPage.isInvalidCredentials(), "Invalid credentials text not visible.").toBeTruthy();  
});