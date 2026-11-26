# Playwright Demo

This project is a simple Playwright setup with one smoke test.

## 1. Open the project folder

```bash
cd "C:\Users\Shaun Anto\eclipse-workspace\Automation\playwright-demo"
```

## 2. Install dependencies

```bash
npm install
```

## 3. Install browsers

```bash
npx playwright install
```

## 4. Run the test

```bash
npx playwright test
```

## 5. Open HTML report

```bash
npx playwright show-report
```

## 6. Run in headed mode

```bash
npx playwright test --headed
```

## Project files

- [playwright.config.ts](playwright.config.ts) - main Playwright config
- [tests/example.spec.ts](tests/example.spec.ts) - sample smoke test
- [package.json](package.json) - scripts and dependencies
