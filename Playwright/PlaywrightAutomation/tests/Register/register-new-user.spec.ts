import { test, expect } from "../../fixtures/base-test.js";
import registerData from "../../test-data/register-data.js";
import { createRuntimeUser, saveRuntimeUser } from "../../utils/runtime-user.js";

test("Register new user", async ({ homePage, signupLoginPage, signupPage, users }) => {
  test.slow();

  const user = createRuntimeUser(registerData.user.name, users.signup.password);

  await homePage.navigate("/");
  await expect.poll(() => homePage.isOnHomePage(), {
    message: "User is not on the Home Page.",
  }).toBeTruthy();

  await homePage.clickSignupLogin();
  await expect.poll(() => signupLoginPage.isOnSignupLoginPage(), {
    message: "User is not on the Signup / Login Page.",
  }).toBeTruthy();

  await signupLoginPage.signup(user.name, user.email);
  await expect.poll(() => signupPage.isOnSignupPage(), {
    message: "User is not on the Signup Page.",
  }).toBeTruthy();

  await signupPage.selectTitle("Mr.");
  await signupPage.fillForm(users.signup);
  await signupPage.clickCreateAccount();
  await expect(await signupPage.accountCreatedText,
    "New user is not registered.").toBeVisible();

  await signupPage.clickContinue();
  await expect(await homePage.isProfileNameVisible(user.name),
  "Logged in as text not visible.").toBeTruthy();
  
  await homePage.clickDeleteAccount();
  await expect(await homePage.isAccountDeleted(),
    "Account Deleted text not visible.").toBeTruthy();

  saveRuntimeUser(user);
});
