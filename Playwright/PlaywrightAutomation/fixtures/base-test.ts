import { test as base, expect } from "@playwright/test";

import { SignupLoginPage } from "../pages/auth/signup-login.page.js";
import { SignupPage } from "../pages/auth/signup.page.js";
import { HomePage } from "../pages/home/home.page.js";
import signupData from "../test-data/signup-data.js";

type TestFixtures = {
  homePage: HomePage;
  signupLoginPage: SignupLoginPage;
  signupPage: SignupPage;
  users: {
    signup: typeof signupData;
  };
};

export const test = base.extend<TestFixtures>({
  homePage: async ({ page }, use) => {
    await use(new HomePage(page));
  },

  signupLoginPage: async ({ page }, use) => {
    await use(new SignupLoginPage(page));
  },

  signupPage: async ({ page }, use) => {
    await use(new SignupPage(page));
  },

  users: async ({}, use) => {
    await use({
      signup: signupData,
    });
  },
});

export { expect };
