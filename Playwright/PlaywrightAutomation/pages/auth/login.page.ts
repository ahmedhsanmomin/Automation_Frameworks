import type { Locator, Page } from "@playwright/test";

import { BasePage } from "../base/base.page.js";

export class LoginPage extends BasePage {
  readonly emailInput = this.page.locator('form[action="/login"] input[name="email"]');
  readonly passwordInput = this.page.locator('form[action="/login"] input[name="password"]');
  readonly loginButton = this.page.getByRole("button", { name: "Login" });

  constructor(page: Page) {
    super(page);
  }

  async login(email: string, password: string): Promise<void> {
    await this.fill(this.emailInput, email);
    await this.fill(this.passwordInput, password);
    await this.click(this.loginButton);
  }
}
