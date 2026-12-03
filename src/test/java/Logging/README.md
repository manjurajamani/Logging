# Lesson 22 – Logging

**Done = logging added to the SauceDemo login tests, so each step and any failure is easy to trace.**

## What is logging?
**Logging** means the test writes a message for every step it does. When a test fails, the log shows exactly which step broke — no guessing.

## How it works
- `log.info("...")` — a normal step message (e.g. "Step 2: Typing username and password")
- `log.log(Level.SEVERE, "...")` — a failure message, written when something goes wrong
- The test is wrapped in `try / catch / finally`:
    - **try** — run the steps, logging each one
    - **catch** — if a step fails, log the failure with the error, then re-throw so TestNG still marks the test failed
    - **finally** — always close the browser

I used `java.util.logging` — it comes built into Java, so no new library is needed.

## Files
- `LoggingTest.java` — 2 SauceDemo login tests with step-by-step logging (valid login, wrong password)
- `pom.xml` — Maven dependencies (Selenium, TestNG)

**Site:** SauceDemo – https://www.saucedemo.com/

## How to run
1. Right-click `LoggingTest.java` → **Run**.
2. Watch the console: every step prints a log line with a timestamp.
3. To see a failure log: change the password in `testValidLogin` to a wrong one and run again — the log shows the SEVERE failure line and which step broke.

## What I learned
- `log.info()` traces each step; `Level.SEVERE` marks failures.
- A good log answers "what happened, in what order, and where did it break?"
- `try / catch / finally` makes sure the failure is logged AND the browser always closes.
- Logging is different from `System.out.println` — it has levels (INFO, WARNING, SEVERE) and timestamps, and in real frameworks it can write to a file.
- Next step in a real framework: Log4j2 or SLF4J with a config file, writing logs to a file for every run.