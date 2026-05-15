import type { Page } from "@playwright/test";

import { BasePage } from "../base/base.page.js";
import type { SignupData } from "../../test-data/signup-data.js";
import { CONSTANTS } from "../../utils/constants.js";

export class SignupPage extends BasePage {  
  readonly enterAccountInformationTitle = this.page.getByText("Enter Account Information");
  readonly passwordInput = this.page.getByLabel("Password");
  readonly dayDropdown = this.page.locator("#days");
  readonly monthDropdown = this.page.locator("#months");
  readonly yearDropdown = this.page.locator("#years");
  readonly firstNameInput = this.page.locator("#first_name");
  readonly lastNameInput = this.page.locator("#last_name");
  readonly addressInput = this.page.locator("#address1");
  readonly countryDropdown = this.page.locator("#country");
  readonly stateInput = this.page.locator("#state");
  readonly cityInput = this.page.locator("#city");
  readonly zipcodeInput = this.page.locator("#zipcode");
  readonly mobileNumberInput = this.page.locator("#mobile_number");
  readonly createAccountButton = this.page.getByRole("button", { name: "Create Account" });
  readonly accountCreatedText = this.page.getByText("Account Created!");
  readonly continueButton = this.page.getByRole("link", { name: "Continue" });

  constructor(page: Page) {
    super(page);
  }

  async isOnSignupPage(): Promise<boolean> {
    return (await this.getTitle()) === CONSTANTS.AUTOMATION_EXERCISE_SIGNUP_TITLE;
  }

  async selectTitle(title: "Mr." | "Mrs."): Promise<void> {
    await this.click(this.page.getByLabel(title));
  }

  async selectDateOfBirth(data: SignupData): Promise<void> {
    await this.selectByValue(this.dayDropdown, data.day);
    await this.selectByValue(this.monthDropdown, data.month);
    await this.selectByValue(this.yearDropdown, data.year);
  }

  async fillForm(data: SignupData): Promise<void> {
    await this.fill(this.passwordInput, data.password);
    await this.selectDateOfBirth(data);
    await this.fill(this.firstNameInput, data.firstName);
    await this.fill(this.lastNameInput, data.lastName);
    await this.fill(this.addressInput, data.address);
    await this.selectByValue(this.countryDropdown, data.country);
    await this.fill(this.stateInput, data.state);
    await this.fill(this.cityInput, data.city);
    await this.fill(this.zipcodeInput, data.zipcode);
    await this.fill(this.mobileNumberInput, data.mobile);
  }

  async clickCreateAccount(): Promise<void> {
    await this.click(this.createAccountButton);
  }

  async clickContinue(): Promise<void> {
    await this.click(this.continueButton);
  }
}
