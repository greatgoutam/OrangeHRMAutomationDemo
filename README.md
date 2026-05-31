## OrangeHRM Hybrid Selenium Framework

Java + Selenium + TestNG + Page Object Model + PageFactory + ExtentReports Spark.

### Project structure

```
OrangeHRMAutomation/
├── pom.xml
├── testng.xml
├── scripts/run-tests.ps1
└── src/test/
    ├── java/
    │   ├── core/        # driver, config, base test, waits
    │   ├── pages/       # page objects (PageFactory)
    │   ├── reporting/   # ExtentReports
    │   ├── tests/       # TestNG test classes
    │   └── utils/       # screenshot helper
    └── resources/
        └── config.properties
```

### Test cases
1. **LogoPresenceTest** - verifies OrangeHRM logo in header
2. **DataSecurityPromiseTest** - hover Resources → Data Security Promise, verify Rackspace text, screenshot

### Run tests

```powershell
powershell -ExecutionPolicy Bypass -File scripts\run-tests.ps1
```

Or with Maven installed:

```powershell
mvn test
```

### Reports
- Extent HTML: `test-output/extent/ExtentReport_<timestamp>.html`
- Screenshots: `test-output/screenshots/`

### Open in Cursor
Double-click `OrangeHRMAutomation.code-workspace` or use **File → Open Folder**.
