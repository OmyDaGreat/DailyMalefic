# Mournal

A music journal frontend for the [Liner](../README.md) REST server, built with [Kobweb](https://kobweb.varabyte.com/), a Kotlin web development framework. The server is designed to be used by one person and shared with others, though it can totally go beyond that.

Mournal lives in the `web` module of the Liner repository and uses the entry models from the `shared` module. It is deployed to [mournal.malefic.xyz](https://mournal.malefic.xyz) by the `Deploy Mournal to GitHub Pages` workflow.

## Running locally

With the [Kobweb CLI](https://github.com/varabyte/kobweb-cli) installed:

```bash
cd web
kobweb run
```

Or with Gradle alone, from the repository root:

```bash
./gradlew :web:kobwebStart -t   # serve with live reload on http://localhost:8080
./gradlew :web:kobwebStop       # stop the server
```

The site currently talks to the hosted Liner API at `https://daily.malefic.xyz/api` (see `MainApi.kt`).
