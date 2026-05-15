import { test, expect } from "../../fixtures/base-test.js";
import registerData from "../../test-data/register-data.js";
import { createRuntimeUser, saveRuntimeUser } from "../../utils/runtime-user.js";

test("Register user with existing email.", async ({ homePage, signupLoginPage, signupPage, users }) => {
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

  await signupLoginPage.signup("Ahmed", "ahmed@yopmail.com"); 
  await expect(signupLoginPage.isEmailAlreadyExists(),
    "Email already exist message not visible.")
    .toBeTruthy();


});
