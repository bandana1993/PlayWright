# Playwright + Java + POM + Cucumber Framework (DemoQA)

## How to run

1. Install Java 17+ and Maven.
2. From project root:
   ```
   mvn clean test
   ```
3. Playwright browsers: after first run you may need to install browsers. On machines without browsers, run:
   ```
   mvn -DskipTests=true package
   # then run Playwright install via your IDE or a small Java program:
   # or run: npx playwright install -- but requires node
   ```

Notes:
- This framework uses Cucumber (JUnit runner).
- Browser is launched non-headless by default (`config.properties`).
- The DemoQA site may have anti-bot measures (captcha). Some registration flows may not complete automatically.
