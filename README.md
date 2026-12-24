# GeoCall V4 — QA Automation POC (`qa-automation-v4-poc`)

Clean, isolated Maven + TestNG + Cucumber + Selenium **4-layer** QA automation POC targeting [`geocall-dev-poc`](https://github.com/srisritP2/geocall-dev-poc) and publishing results to [`test-results-poc`](https://github.com/srisritP2/test-results-poc).

## Architecture (4 Layers)

```
src/test/resources/features/*.feature         # Feature Files
src/test/java/StepDefinitions/*.java          # Step Definitions & Hooks
src/main/java/com/qa/pages/*.java             # Page Objects
src/main/java/com/qa/locators/*.java          # Locators
```

## Local Execution

```bash
# Compile only
mvn test-compile

# Run rapid smoke suite headless against default POC URL
mvn test -Dheadless=true "-Dcucumber.filter.tags=(@rapid-smoke) and not @quarantine"

# Override target URL (e.g., local preview server)
mvn test -Dheadless=true -Durl=http://127.0.0.1:4173/#/login "-Dcucumber.filter.tags=(@rapid-smoke) and not @quarantine"
```

Generated reports:
- Cucumber JSON: `target/cucumber-reports/CucumberTestReport.json`
- Cucumber HTML: `target/cucumber-reports/cucumber-pretty`
- Extent Spark HTML: `test-output/SparkReport/Spark.html`

## CI/CD Workflow

`.github/workflows/selenium-tests.yml`:
- Triggers on `repository_dispatch` (`deployment_ready`), `workflow_dispatch`, and `pull_request` (`main`).
- Always enforces `and not @quarantine` (see `Tickets.feature` for the quarantined sample scenario).
- Uses `client_payload.target_url` and `client_payload.execution_profile` on `deployment_ready`.
- Runs an `if: always()` upload step **before** failing on non-zero Maven exit code, pushing `gcv4-YYYYMMDD-HHMMSS.json` to `srisritP2/test-results-poc` with a 3-attempt `git pull --rebase && git push` retry loop.

## Required GitHub Secrets

In `srisritP2/qa-automation-v4-poc`:
- **`TEST_RESULTS_PAT`** — PAT with `Contents: Read and write` permission on `srisritP2/test-results-poc`.

## Author & Ownership

© 2026 **SriSri T** — All code, framework design, and automation suite belong to SriSri T.  
LinkedIn: https://www.linkedin.com/in/srisri-t/
