# ci-triage-playground

Minimal Java 21 + Spring Boot (Maven) repository used to trigger real passing and failing GitHub Actions CI runs for testing the AI-Assisted CI/CD Failure Triage Bot.

## Running Tests Locally

```bash
mvn test
```

## CI Workflow

GitHub Actions (`.github/workflows/ci.yml`) runs `mvn test` on every push to `main` and every pull request.
