# REST-assured + Cucumber + Local AI Demo

A lightweight Java demo framework showing API automation with:
- Java 11
- Maven
- Cucumber BDD
- REST-assured
- Local AI-style payload generation using open-source Faker
- Free public API endpoint with zero paid services

## What is included

- `pom.xml` with test dependencies only
- Cucumber feature file under `src/test/resources/features`
- Step definitions under `src/test/java/com/demo/steps`
- API client wrapper in `src/test/java/com/demo/api`
- `LocalAIDemo` class that generates realistic payloads without external AI costs

## How to run

1. Install Java 17 and Maven.
2. From the project root run:

```bash
mvn test
```

## Demo flow

1. A Cucumber scenario generates a payment payload.
2. The request is sent with REST-assured to a free test endpoint.
3. Assertions verify the HTTP response and returned `id`.

## Notes

- The demo uses `https://jsonplaceholder.typicode.com/posts`, a free public API, for no-cost execution.
- `LocalAIDemo` is intentionally local and offline to avoid paid AI service dependency.
- To connect to your own API, update `ApiClient.BASE_URL` or set `PAYMENT_API_BASE_URL`.
