import type { Locator, Page } from "@playwright/test";

import { BasePage } from "../base/base.page.js";
import { loginData } from "../../test-data/login-data.js";
import type { RuntimeUser } from "../../types/user.types.js";
import { CONSTANTS } from "../../utils/constants.js";

export class SignupLoginPage extends BasePage {
  readonly nameInput = this.page.getByPlaceholder("Name");
  readonly signupEmailInput = this.page.locator('form[action="/signup"] input[name="email"]');
  readonly signupButton = this.page.getByRole("button", { name: "Signup" });
  readonly loginEmailInput = this.page.locator('form[action="/login"] input[name="email"]');
  readonly loginPasswordInput = this.page.getByPlaceholder("Password");
  readonly loginButton = this.page.getByRole("button", { name: "Login" });
  readonly loginToAccountText = this.page.locator('h2:has-text("Login to your account")');
  readonly errorMessage = this.page.getByText('Your email or password is incorrect!');
  readonly emailExists = this.page.getByText('Email Address already exist!', { exact: true });

  constructor(page: Page) {
    super(page);
  }

  async isOnSignupLoginPage(): Promise<boolean> {
    return (await this.getTitle()) === CONSTANTS.AUTOMATION_EXERCISE_SIGNUP_LOGIN_TITLE;
  }

  async signup(name: string, email: string): Promise<void> {
    await this.fill(this.nameInput, name);
    await this.fill(this.signupEmailInput, email);
    await Promise.all([
      this.page.waitForURL("**/signup", { waitUntil: "domcontentloaded" }),
      this.click(this.signupButton),
    ]);
  }

  async isLoginTextVisible(): Promise<boolean> {
    return this.loginToAccountText.isVisible();
  }

  async enterValidUserLoginData(): Promise<void> {
    await this.fill(this.loginEmailInput, loginData.validUser.email);
    await this.fill(this.loginPasswordInput, loginData.validUser.password);
  }

  async enterLoginCredentials(email:string, password:string): Promise<void> {
    await this.fill(this.loginEmailInput, email);
    await this.fill(this.loginPasswordInput, password);
  }

  async fillLoginForm(user: RuntimeUser): Promise<void> {
    await this.fill(this.loginEmailInput, user.email);
    await this.fill(this.loginPasswordInput, user.password);
  }

  async login(user: RuntimeUser): Promise<void> {
    await this.fillLoginForm(user);
    await this.clickLoginButton();
  }

  async clickLoginButton(): Promise<void> {
    await this.click(this.loginButton);
  }

  async isInvalidCredentials(): Promise<boolean> {
    return await this.errorMessage.isVisible();
  }

  async isEmailAlreadyExists(): Promise<boolean> {
    return await this.emailExists.isVisible();
  }
}
