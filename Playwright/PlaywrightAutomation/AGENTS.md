# AGENTS.md

## Project Overview

This is an enterprise-grade **Web UI test automation framework** built with:

* **Framework:** Playwright
* **Language:** TypeScript
* **Architecture:** Page Object Model (POM)
* **Module System:** ES Modules
* **Browsers:** Chromium, Firefox, WebKit
* **Runner:** `@playwright/test`
* **Reporting:** Playwright HTML Reporter
* **Design Goal:** Scalable, maintainable, strongly typed automation architecture

GitHub Copilot and Codex should always generate code that follows the standards, architecture, naming conventions, and best practices defined in this document.

---

# Core Principles

Copilot must always generate:

* Strongly typed TypeScript code
* Maintainable and reusable Page Objects
* Enterprise-scale folder organization
* Module-wise test organization
* Readable and stable Playwright locators
* Independent and deterministic tests
* Minimal duplication
* Playwright-native patterns
* Auto-waiting locator-based interactions
* Clean separation of concerns

Copilot must avoid:

* Inline locators inside methods/tests
* Hard waits
* Shared test state
* Assertions inside Page Objects
* Weak typing (`any`)
* Monolithic classes
* Logic duplication
* Unnecessary helper abstractions

---

# Recommended TypeScript Configuration

The framework should use strict TypeScript settings.

## Required `tsconfig.json`

```json
{
  "compilerOptions": {
    "target": "ES2022",
    "module": "NodeNext",
    "moduleResolution": "NodeNext",
    "strict": true,
    "noImplicitAny": true,
    "strictNullChecks": true,
    "forceConsistentCasingInFileNames": true,
    "esModuleInterop": true,
    "resolveJsonModule": true,
    "skipLibCheck": true,
    "types": ["node", "@playwright/test"],
    "baseUrl": "."
  },
  "include": [
    "tests",
    "pages",
    "fixtures",
    "utils",
    "api",
    "types",
    "playwright.config.ts"
  ]
}
```

---

# Recommended Project Structure

Strictly follow this folder structure unless explicitly asked otherwise.

```text
project-root/
├── .github/
│   └── copilot-instructions.md
│
├── tests/
│   ├── auth/
│   │   ├── login/
│   │   │   ├── valid-login.spec.ts
│   │   │   ├── invalid-login.spec.ts
│   │   │   └── remember-me.spec.ts
│   │   │
│   │   └── signup/
│   │       ├── signup-success.spec.ts
│   │       └── signup-validation.spec.ts
│   │
│   ├── dashboard/
│   │   ├── dashboard-overview.spec.ts
│   │   └── dashboard-navigation.spec.ts
│   │
│   ├── checkout/
│   │   ├── add-product.spec.ts
│   │   ├── payment-flow.spec.ts
│   │   └── order-confirmation.spec.ts
│   │
│   ├── profile/
│   │   ├── update-profile.spec.ts
│   │   └── change-password.spec.ts
│   │
│   ├── smoke/
│   │   └── critical-path.spec.ts
│   │
│   └── regression/
│       └── full-regression.spec.ts
│
├── pages/
│   ├── base/
│   │   └── base.page.ts
│   │
│   ├── auth/
│   │   ├── login.page.ts
│   │   ├── signup.page.ts
│   │   └── forgot-password.page.ts
│   │
│   ├── dashboard/
│   │   └── dashboard.page.ts
│   │
│   ├── checkout/
│   │   ├── cart.page.ts
│   │   ├── payment.page.ts
│   │   └── confirmation.page.ts
│   │
│   ├── profile/
│   │   └── profile.page.ts
│   │
│   └── components/
│       ├── navbar.component.ts
│       ├── sidebar.component.ts
│       ├── modal.component.ts
│       └── header.component.ts
│
├── fixtures/
│   ├── base-test.ts
│   ├── auth.fixture.ts
│   ├── api.fixture.ts
│   └── data.fixture.ts
│
├── test-data/
│   ├── auth/
│   │   ├── users.json
│   │   └── invalid-users.json
│   │
│   ├── checkout/
│   │   └── products.json
│   │
│   ├── profile/
│   │   └── profile-data.json
│   │
│   └── shared/
│       └── constants.json
│
├── utils/
│   ├── helpers/
│   │   ├── date-helper.ts
│   │   ├── random-helper.ts
│   │   └── retry-helper.ts
│   │
│   ├── constants/
│   │   └── timeout.constants.ts
│   │
│   ├── assertions/
│   │   └── custom-assertions.ts
│   │
│   └── env/
│       └── env.ts
│
├── api/
│   ├── clients/
│   ├── services/
│   └── models/
│
├── types/
│   ├── auth.types.ts
│   ├── checkout.types.ts
│   └── common.types.ts
│
├── reports/
├── screenshots/
├── playwright.config.ts
├── tsconfig.json
├── package.json
└── .env
```

---

# Playwright Configuration (`playwright.config.ts`)

Always use TypeScript configuration with ES module syntax.

```ts
import { defineConfig, devices } from '@playwright/test';

export default defineConfig({
  testDir: './tests',

  timeout: 30_000,

  expect: {
    timeout: 5_000,
  },

  fullyParallel: true,

  retries: 1,

  reporter: [
    ['html', { open: 'never' }]
  ],

  use: {
    baseURL: process.env.BASE_URL,

    headless: true,

    screenshot: 'only-on-failure',

    video: 'retain-on-failure',

    trace: 'on-first-retry',

    actionTimeout: 10_000,

    navigationTimeout: 15_000,
  },

  projects: [
    {
      name: 'chromium',
      use: {
        ...devices['Desktop Chrome'],
      },
    },
    {
      name: 'firefox',
      use: {
        ...devices['Desktop Firefox'],
      },
    },
    {
      name: 'webkit',
      use: {
        ...devices['Desktop Safari'],
      },
    },
  ],
});
```

---

# Page Object Model (POM) Standards

## Core Rules

### Architecture Rules

1. One Page Object per page or major component
2. Every Page Object must extend `BasePage`
3. No assertions inside Page Objects
4. Page Objects contain:

   * Locators
   * Actions
   * Navigation
   * State retrieval methods
5. Assertions belong only in spec files
6. Keep methods focused and reusable
7. Avoid business logic inside tests
8. Component objects should be created for reusable UI sections
9. Large pages should be split into smaller reusable components

---

# TypeScript Rules

1. Always type constructor dependencies
2. Use `readonly` for locators
3. Use `protected readonly page: Page`
4. Use explicit return types
5. Never use `any`
6. Prefer interfaces/types for structured data
7. Use typed fixtures
8. Use Playwright's native types:

   * `Page`
   * `Locator`
   * `APIResponse`
   * `BrowserContext`

---

# Locator Declaration Standards

All locators should use inline readonly initialization.

Preferred:

```ts
readonly loginButton =
  this.page.getByRole('button', { name: 'Login' });
```

```ts
readonly emailInput =
  this.page.getByLabel('Email');
```

Avoid unnecessary constructor locator assignments unless dynamic initialization is required.

Avoid:

```ts
constructor(page: Page) {
  super(page);

  this.loginButton = page.getByRole('button', {
    name: 'Login',
  });
}
```

Inline readonly locators are the preferred standard for this framework because they:

* reduce boilerplate
* improve readability
* improve maintainability
* align with modern Playwright TypeScript practices
* keep constructors minimal

---

# Base Page Pattern

All Page Objects must extend a reusable typed BasePage.

## Base Page Template

```ts
import { Locator, Page } from '@playwright/test';

export class BasePage {
  protected readonly page: Page;

  constructor(page: Page) {
    this.page = page;
  }

  async navigate(path: string): Promise<void> {
    await this.page.goto(path);
  }

  async waitForPageLoad(): Promise<void> {
    await this.page.waitForLoadState('domcontentloaded');
  }

  async click(locator: Locator): Promise<void> {
    await locator.click();
  }

  async fill(locator: Locator, value: string): Promise<void> {
    await locator.fill(value);
  }

  async getTitle(): Promise<string> {
    return this.page.title();
  }
}
```

---

# Page Object Standards

## Required Conventions

### File Naming

Use:

```text
login.page.ts
dashboard.page.ts
checkout.page.ts
```

Avoid:

```text
LoginPage.ts
loginPage.ts
page.ts
```

---

# Import Standards

Always omit file extensions in TypeScript imports.

Preferred:

```ts
import { BasePage } from '../base/base.page';
```

```ts
import { LoginPage } from '../../pages/auth/login.page';
```

Avoid:

```ts
import { BasePage } from '../base/base.page.js';
```

```ts
import { LoginPage } from '../../pages/auth/login.page.js';
```

---

# Locator Strategy Rules

Copilot must always prefer locator strategies in the following order.

| Priority    | Strategy           | Example                                        |
| ----------- | ------------------ | ---------------------------------------------- |
| 1           | `getByRole`        | `page.getByRole('button', { name: 'Submit' })` |
| 2           | `getByLabel`       | `page.getByLabel('Email')`                     |
| 3           | `getByPlaceholder` | `page.getByPlaceholder('Enter email')`         |
| 4           | `getByTestId`      | `page.getByTestId('submit-btn')`               |
| 5           | `getByText`        | `page.getByText('Welcome')`                    |
| Last Resort | CSS selectors      | `page.locator('.submit-btn')`                  |

---

# Locator Best Practices

## Preferred

```ts
page.getByRole('button', { name: 'Save' });
```

```ts
page.getByLabel('Password');
```

```ts
page.getByTestId('login-button');
```

---

## Avoid

```ts
page.locator('//button');
```

```ts
page.$('.button');
```

```ts
page.$eval('.button', el => el.click());
```

---

# Test Spec Standards

## Rules

1. Tests must be organized module-wise by feature/domain
2. Each business module should have its own folder
3. Related test cases should be grouped together
4. Smoke, regression, sanity, and e2e suites may have separate folders
5. Spec files must always end with `.spec.ts`
6. Avoid dumping all tests into a single `tests` folder
7. Tests should remain isolated and independently executable
8. Use fixtures for shared setup
9. Use `expect` only from `@playwright/test`
10. No hardcoded credentials
11. Use descriptive business-focused test names

---

# Spec File Template

```ts
import { expect } from '@playwright/test';
import { test } from '../../../fixtures/base-test';

test.describe('Login Page', () => {
  test.beforeEach(async ({ loginPage }) => {
    await loginPage.navigate('/login');
  });

  test(
    'should log in successfully with valid credentials',
    async ({ loginPage, dashboardPage, users }) => {
      await loginPage.login(
        users.validUser.email,
        users.validUser.password,
      );

      await expect(
        dashboardPage.welcomeMessage,
      ).toBeVisible();
    },
  );
});
```

---

# Typed Fixture Architecture

Use fixtures to centralize Page Object creation.

## Fixture Rules

1. Use typed fixtures
2. Reuse Page Objects through fixtures
3. Avoid manual instantiation inside tests
4. Keep fixture setup lightweight
5. Group reusable setup in fixtures only
6. Fixtures should remain modular and domain-specific

---

# Typed Fixture Template

```ts
import { test as base, expect } from '@playwright/test';

import { LoginPage } from '../pages/auth/login.page';
import { DashboardPage } from '../pages/dashboard/dashboard.page';

import users from '../test-data/auth/users.json';

type TestFixtures = {
  loginPage: LoginPage;
  dashboardPage: DashboardPage;
  users: typeof users;
};

export const test = base.extend<TestFixtures>({
  loginPage: async ({ page }, use) => {
    await use(new LoginPage(page));
  },

  dashboardPage: async ({ page }, use) => {
    await use(new DashboardPage(page));
  },

  users: async ({}, use) => {
    await use(users);
  },
});

export { expect };
```

---

# Test Data Standards

## Rules

1. Store test data module-wise inside `test-data/`
2. Use JSON for static datasets
3. Use environment variables for secrets
4. Never hardcode credentials
5. Keep test data reusable and isolated
6. Separate valid and invalid datasets
7. Shared data should live under `shared/`

---

# Environment Variable Standards

## `.env`

```env
BASE_URL=https://example.com
VALID_PASSWORD=SecurePassword123
```

---

# Environment Helper

```ts
export const ENV = {
  BASE_URL: process.env.BASE_URL ?? '',
  VALID_PASSWORD: process.env.VALID_PASSWORD ?? '',
};
```

---

# Utility Standards

Reusable non-Playwright logic belongs in `utils/`.

## Utility Example

```ts
export function generateRandomEmail(): string {
  const timestamp = Date.now();

  return `testuser${timestamp}@example.com`;
}
```

---

# Enterprise Naming Conventions

| Item            | Convention                   | Example               |
| --------------- | ---------------------------- | --------------------- |
| Page files      | kebab-case + `.page.ts`      | `login.page.ts`       |
| Component files | kebab-case + `.component.ts` | `navbar.component.ts` |
| Spec files      | kebab-case + `.spec.ts`      | `valid-login.spec.ts` |
| Fixture files   | kebab-case                   | `base-test.ts`        |
| Utility files   | kebab-case                   | `date-helper.ts`      |
| Classes         | PascalCase                   | `LoginPage`           |
| Methods         | camelCase                    | `fillEmail()`         |
| Variables       | camelCase                    | `loginButton`         |
| Constants       | UPPER_SNAKE_CASE             | `DEFAULT_TIMEOUT`     |
| Types           | PascalCase                   | `UserCredentials`     |

---

# Code Style Rules

## Required

* Use `async/await`
* Use ES module imports
* Use explicit typing
* Use readonly locators
* Prefer inline readonly locator initialization
* Keep constructors minimal
* Keep methods small
* Use descriptive naming
* Use Playwright auto-waiting
* Use Playwright fixtures
* Use reusable Page Objects
* Use module-wise architecture

---

## Avoid

* `.then()` chains
* `waitForTimeout`
* `console.log`
* Inline locators inside methods/tests
* XPath selectors
* Assertions in Page Objects
* Shared mutable state
* Duplicate locators
* Large Page Objects
* Static sleeps

---

# Anti-Patterns to Prevent

## Never Generate

### Hard waits

```ts
await page.waitForTimeout(5000);
```

### Inline locators inside methods

```ts
await page.locator('.btn').click();
```

### Assertions inside Page Objects

```ts
await expect(this.errorMessage).toBeVisible();
```

### Weak typing

```ts
function login(data: any)
```

### Shared test state

```ts
test.describe.configure({
  mode: 'serial',
});
```

---

# Recommended Patterns

## Reusable Actions

```ts
async searchForProduct(productName: string): Promise<void> {
  await this.searchInput.fill(productName);
  await this.searchButton.click();
}
```

---

## Readonly Locators

Always prefer inline readonly locator initialization.

Preferred:

```ts
readonly saveButton =
  this.page.getByRole('button', {
    name: 'Save',
  });
```

```ts
readonly emailInput =
  this.page.getByLabel('Email');
```

Avoid:

```ts
readonly saveButton: Locator;

constructor(page: Page) {
  super(page);

  this.saveButton =
    page.getByRole('button', {
      name: 'Save',
    });
}
```

---

## Strong Constructor Typing

```ts
constructor(page: Page) {
  super(page);
}
```

---

# Scalable Framework Architecture Guidance

## Recommended Large-Scale Structure

As the framework grows:

* Split pages by domain/module
* Introduce component objects
* Create API clients separately
* Add service layers only when necessary
* Keep tests readable and business-focused
* Keep test suites independently executable
* Separate smoke, regression, sanity, and e2e suites

---

## Component Object Example

```ts
import { Locator, Page } from '@playwright/test';

export class NavbarComponent {
  readonly profileMenu =
    this.page.getByRole('button', {
      name: 'Profile',
    });

  constructor(private readonly page: Page) {}

  async openProfileMenu(): Promise<void> {
    await this.profileMenu.click();
  }
}
```

---

# Playwright Best Practices

## Always Prefer

* Auto-waiting locators
* Role-based selectors
* Typed fixtures
* Small reusable methods
* Explicit assertions
* Independent tests
* Stable selectors
* Module-wise architecture

---

## Never Prefer

* CSS-heavy selectors
* Arbitrary waits
* Shared browser state
* Overengineered abstractions
* Assertions hidden in utilities

---

# GitHub Copilot / Codex Guidance

When generating code:

1. Always generate TypeScript
2. Always use ES module syntax
3. Always omit `.js` extensions in imports
4. Always include proper Playwright types
5. Always use typed fixtures
6. Always use readonly locators
7. Always prefer inline readonly locator initialization
8. Always keep constructors minimal
9. Always extend BasePage
10. Always use Playwright locator APIs
11. Always generate maintainable code
12. Always prefer clarity over cleverness
13. Always optimize for scalability
14. Always create tests module-wise
15. Always place specs inside proper feature folders
16. Always separate reusable components
17. Always follow enterprise folder standards

---

# Final Standards

This framework prioritizes:

* Maintainability
* Readability
* Scalability
* Stability
* Strong typing
* Enterprise architecture
* Playwright-native patterns
* Module-wise organization

All generated code must align with these standards at all times.
