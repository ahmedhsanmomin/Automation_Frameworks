# GitHub Copilot Instructions — Playwright Automation Framework

## Project Overview

This is a **Web UI test automation framework** built with:

- **Test Runner:** Playwright
- **Language:** JavaScript (CommonJS / ESM)
- **Pattern:** Page Object Model (POM)
- **Browsers:** Chromium, Firefox, WebKit (Safari)
- **Reporting:** Playwright HTML Reporter

Copilot should always generate code that is consistent with this stack and the conventions described below.

---

## Project Structure

Strictly follow this folder layout. Never suggest files outside of this structure without asking first.

```
project-root/
├── .github/
│   └── copilot-instructions.md
├── tests/
│   ├── ui/                        # All UI test spec files
│   │   └── example.spec.js
├── pages/                         # Page Object classes (one file per page/component)
│   └── ExamplePage.js
├── fixtures/                      # Custom Playwright fixtures
│   └── index.js
├── utils/                         # Shared helpers (date utils, string helpers, etc.)
│   └── helpers.js
├── test-data/                     # Static test data (JSON files)
│   └── users.json
├── playwright.config.js           # Playwright configuration
└── package.json
```

---

## Playwright Configuration (`playwright.config.js`)

Always use and respect the following configuration. Do not suggest changes to it unless explicitly asked.

```js
// playwright.config.js
const { defineConfig, devices } = require('@playwright/test');

module.exports = defineConfig({
  testDir: './tests',
  timeout: 30000,
  retries: 1,
  reporter: [['html', { open: 'never' }]],
  use: {
    headless: true,
    screenshot: 'only-on-failure',
    video: 'retain-on-failure',
    trace: 'on-first-retry',
  },
  projects: [
    {
      name: 'chromium',
      use: { ...devices['Desktop Chrome'] },
    },
    {
      name: 'firefox',
      use: { ...devices['Desktop Firefox'] },
    },
    {
      name: 'webkit',
      use: { ...devices['Desktop Safari'] },
    },
  ],
});
```

---

## Page Object Model (POM) Conventions

### Rules

1. **One file per page or major component.** Name files after the page they represent (e.g., `LoginPage.js`, `DashboardPage.js`).
2. **Every Page Object must extend `BasePage`** (see template below).
3. **Locators must be defined as getters** at the top of the class, not inline inside methods.
4. **No assertions inside Page Objects.** Assertions belong only in test spec files.
5. **All actions must be async methods** that return `this` where chaining makes sense.
6. **Never use `page.$()` or `page.$eval()`.** Always use Playwright's locator API (`page.locator()`, `page.getByRole()`, `page.getByTestId()`, etc.).
7. **Prefer `getByRole`, `getByLabel`, `getByTestId`** over CSS selectors or XPath whenever possible.

### BasePage Template

Every new Page Object must start from this base:

```js
// pages/BasePage.js
class BasePage {
  constructor(page) {
    this.page = page;
  }

  async navigate(url) {
    await this.page.goto(url);
  }

  async waitForPageLoad() {
    await this.page.waitForLoadState('domcontentloaded');
  }
}

module.exports = { BasePage };
```

### Page Object Template

Use this exact template when generating a new Page Object:

```js
// pages/ExamplePage.js
const { BasePage } = require('./BasePage');

class ExamplePage extends BasePage {
  constructor(page) {
    super(page);
  }

  // --- Locators ---
  get usernameInput() { return this.page.getByLabel('Username'); }
  get passwordInput() { return this.page.getByLabel('Password'); }
  get submitButton() { return this.page.getByRole('button', { name: 'Submit' }); }
  get errorMessage() { return this.page.getByRole('alert'); }

  // --- Actions ---
  async fillUsername(username) {
    await this.usernameInput.fill(username);
  }

  async fillPassword(password) {
    await this.passwordInput.fill(password);
  }

  async submit() {
    await this.submitButton.click();
  }

  async loginWith(username, password) {
    await this.fillUsername(username);
    await this.fillPassword(password);
    await this.submit();
    return this;
  }
}

module.exports = { ExamplePage };
```

---

## Test Spec Conventions

### Rules

1. **All test files must be placed inside `tests/ui/`** and end with `.spec.js`.
2. **Use `test.describe` blocks** to group related tests by feature or page.
3. **Every test must be independent** — no test should depend on the state left by another.
4. **Use `test.beforeEach`** to handle shared setup (navigate to page, login, etc.).
5. **Assertions use `expect` from `@playwright/test` only.** Never use third-party assertion libraries.
6. **Test names must clearly describe what they verify** in plain English (e.g., `'should show error when password is incorrect'`).
7. **No hardcoded strings for URLs, credentials, or test data in spec files.** Pull from `test-data/` JSON files or environment variables.

### Spec File Template

```js
// tests/ui/login.spec.js
const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../../pages/LoginPage');
const users = require('../../test-data/users.json');

test.describe('Login Page', () => {
  let loginPage;

  test.beforeEach(async ({ page }) => {
    loginPage = new LoginPage(page);
    await loginPage.navigate('/login');
  });

  test('should log in successfully with valid credentials', async () => {
    await loginPage.loginWith(users.validUser.email, users.validUser.password);
    // assertion goes here
  });

  test('should show an error with invalid credentials', async () => {
    await loginPage.loginWith(users.invalidUser.email, users.invalidUser.password);
    await expect(loginPage.errorMessage).toBeVisible();
  });
});
```

---

## Custom Fixtures (`fixtures/index.js`)

Use fixtures to share Page Object instances or global setup across tests.

```js
// fixtures/index.js
const { test: base } = require('@playwright/test');
const { LoginPage } = require('../pages/LoginPage');

exports.test = base.extend({
  loginPage: async ({ page }, use) => {
    const loginPage = new LoginPage(page);
    await use(loginPage);
  },
});

exports.expect = base.expect;
```

When a test needs a Page Object, Copilot should suggest importing from `fixtures/index.js` rather than instantiating Page Objects directly in the spec file.

---

## Test Data Conventions

1. All test data lives in `test-data/` as `.json` files.
2. Sensitive values (passwords, tokens) must use `process.env.VARIABLE_NAME` — never hardcode them.
3. Use a `.env` file locally (via `dotenv`) and never commit it to source control.

```json
// test-data/users.json
{
  "validUser": {
    "email": "test@example.com",
    "password": "process.env.VALID_PASSWORD"
  },
  "invalidUser": {
    "email": "wrong@example.com",
    "password": "wrongpassword"
  }
}
```

---

## Utility Helpers (`utils/helpers.js`)

Keep all reusable non-Playwright logic here (date formatting, string generation, random data, etc.).

```js
// utils/helpers.js

/**
 * Generates a random email address for test use.
 * @returns {string}
 */
function generateRandomEmail() {
  const id = Date.now();
  return `testuser+${id}@example.com`;
}

module.exports = { generateRandomEmail };
```

---

## Locator Strategy — Priority Order

Copilot must always prefer locators in this order:

| Priority | Strategy | Example |
|----------|----------|---------|
| 1st | `getByRole` | `page.getByRole('button', { name: 'Login' })` |
| 2nd | `getByLabel` | `page.getByLabel('Email')` |
| 3rd | `getByPlaceholder` | `page.getByPlaceholder('Enter email')` |
| 4th | `getByTestId` | `page.getByTestId('submit-btn')` |
| 5th | `getByText` | `page.getByText('Welcome back')` |
| Last resort | CSS selector | `page.locator('.submit-button')` |

**Never suggest XPath unless there is absolutely no alternative.**

---

## Code Style Rules

- Use `async/await` everywhere. Never use `.then()` chains in test or page code.
- Use `const` by default. Only use `let` when the variable is reassigned.
- Always `await` Playwright actions — never call them without `await`.
- Keep methods small and focused. If a method exceeds ~15 lines, suggest splitting it.
- Add a JSDoc comment above every public method in Page Objects.
- No `console.log` statements in committed code — use Playwright's built-in tracing instead.

---

## Naming Conventions

| Item | Convention | Example |
|------|-----------|---------|
| Page Object files | PascalCase | `LoginPage.js` |
| Spec files | kebab-case + `.spec.js` | `user-login.spec.js` |
| Test data files | kebab-case | `users.json` |
| Helper files | camelCase | `helpers.js` |
| CSS classes (locators) | Only as last resort | `.error-message` |
| Test descriptions | Plain English, sentence case | `'should redirect to dashboard after login'` |
| Page Object methods | camelCase verbs | `fillEmail()`, `clickSubmit()` |
| Locator getters | camelCase nouns | `emailInput`, `submitButton` |

---

## What Copilot Should NOT Do

- Do not add `await page.waitForTimeout()` (hard waits) — use `waitForSelector`, `waitForLoadState`, or auto-waiting locators instead.
- Do not generate tests that share state or depend on execution order.
- Do not use `page.evaluate()` to interact with elements — use Playwright locators.
- Do not add `try/catch` blocks in tests — let Playwright handle errors and retries.
- Do not install or suggest additional assertion libraries (e.g., Chai, Jest `expect`).
- Do not create helper functions inside spec files — they belong in `utils/`.
- Do not suggest inline locators inside action methods — locators go in getters only.
