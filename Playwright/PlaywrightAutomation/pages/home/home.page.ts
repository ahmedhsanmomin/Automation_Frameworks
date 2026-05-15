import type { Locator, Page } from "@playwright/test";
import { BasePage } from "../base/base.page.js";
import { CONSTANTS } from "../../utils/constants.js";

export class HomePage extends BasePage {
  readonly homeButton = this.page.getByRole("link", { name: "Home" });
  readonly signupLoginButton = this.page.getByRole("link", { name: "Signup / Login" });
  readonly deleteAccountButton = this.page.getByRole("link", { name: "Delete Account" });
  readonly logoutButton = this.page.getByRole("link", { name: "Logout" });
  readonly accountDeletedText = this.page.getByText("Account Deleted!");

  constructor(page: Page) {
    super(page);
  }

  async isOnHomePage(): Promise<boolean> {
    return (await this.getTitle()) === CONSTANTS.AUTOMATION_EXERCISE_HOME_TITLE;
  }

  isProfileNameVisible(name: string): Promise<boolean> {
    return this.page.getByText(`Logged in as ${name}`).isVisible();
  }

  async clickSignupLogin(): Promise<void> {
    await this.click(this.signupLoginButton);
  }

  async clickLogout(): Promise<void> {
    await this.click(this.logoutButton);
  }

  async clickDeleteAccount(): Promise<void> {
    await this.click(this.deleteAccountButton);
  }

  async isAccountDeleted(): Promise<boolean> {
    return await this.accountDeletedText.isVisible();
  }
}
