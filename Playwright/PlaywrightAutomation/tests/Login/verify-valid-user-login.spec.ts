import { test, expect } from "../../fixtures/base-test.js";
import registerData from "../../test-data/register-data.js";
import { createRuntimeUser, deleteRuntimeUser, saveRuntimeUser } from "../../utils/runtime-user.js";

test("Verify user login with correct email and password.", async ({
  homePage,
  signupLoginPage,
  signupPage,
  users,
}) => {
  test.slow();

  const user = createRuntimeUser(registerData.user.name, users.signup.password);

  await homePage.navigate("/");
  await expect.poll(() => homePage.isOnHomePage(), {
    message: "User is not on the Home Page.",
  }).toBeTruthy();

  await homePage.clickSignupLogin();
  await signupLoginPage.signup(user.name, user.email);
  await signupPage.selectTitle("Mr.");
  await signupPage.fillForm(users.signup);
  await signupPage.clickCreateAccount();
  await expect(signupPage.accountCreatedText, "New user is not registered.").toBeVisible();

  saveRuntimeUser(user);

  await signupPage.clickContinue();
  await homePage.clickLogout();
  await homePage.clickSignupLogin();
  await expect.poll(() => signupLoginPage.isOnSignupLoginPage(), {
    message: "User is not on the Signup / Login Page.",
  }).toBeTruthy();

  await signupLoginPage.login(user);
  await expect(homePage.isProfileNameVisible(user.name), "User profile name does not match or user not login.").toBeTruthy();

  await homePage.clickDeleteAccount();
  await expect(homePage.accountDeletedText, "User account is not deleted.").toBeVisible();
  deleteRuntimeUser();
  
});
