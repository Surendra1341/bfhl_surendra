# BFHL Surendra

Spring Boot REST API for the BFHL campus hiring API round.

## Endpoint

`POST /bfhl`

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

## Configuration

The app reads these values from environment variables, with local defaults in `src/main/resources/application.properties`:

```text
BFHL_FULL_NAME=Surendra Singh Chouhan
BFHL_DOB=09032004
BFHL_EMAIL=surendrasingh231206@acropolis.in
BFHL_ROLL_NUMBER=0827CS231265
PORT=8080
```

The response `user_id` is generated as `full_name_ddmmyyyy`, with spaces converted to underscores and the name lowercased.

## Run

```bash
./mvnw spring-boot:run
```

## Test

```bash
./mvnw test
```
