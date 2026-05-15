import type { Locator, Page } from "@playwright/test";

export class BasePage {
  protected readonly page: Page;

  constructor(page: Page) {
    this.page = page;
  }

  async navigate(path: string): Promise<void> {
    await this.page.goto(path, { waitUntil: "domcontentloaded" });
  }

  async reload(): Promise<void> {
    await this.page.reload();
  }

  async waitForPageLoad(state: "load" | "domcontentloaded" | "networkidle" = "domcontentloaded"): Promise<void> {
    await this.page.waitForLoadState(state);
  }

  async click(locator: Locator): Promise<void> {
    await locator.click();
  }

  async fill(locator: Locator, value: string): Promise<void> {
    await locator.fill(value);
  }

  async press(locator: Locator, key: string): Promise<void> {
    await locator.press(key);
  }

  async selectByValue(locator: Locator, value: string): Promise<void> {
    await locator.selectOption(value);
  }

  async getTitle(): Promise<string> {
    return this.page.title();
  }

  async getText(locator: Locator): Promise<string> {
    return (await locator.textContent()) ?? "";
  }

  async isVisible(locator: Locator): Promise<boolean> {
    return locator.isVisible();
  }

  async acceptNextDialog(): Promise<void> {
    this.page.once("dialog", dialog => dialog.accept());
  }

  async dismissNextDialog(): Promise<void> {
    this.page.once("dialog", dialog => dialog.dismiss());
  }

  async scrollIntoView(locator: Locator): Promise<void> {
    await locator.scrollIntoViewIfNeeded();
  }
}
