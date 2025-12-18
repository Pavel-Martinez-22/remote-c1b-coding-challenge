# C1B Coding Challenge API

## Background

This is the API for the C1B Coding Challenge, it is a proxy for the sports open API used in this app built using Spring Boot and Java 17.

## Obtaining an API Key

To obtain an API key, navigate to https://api-sports.io/ and sign up for a free plan. Use the token provided in the `application.properties` file to successfully make API calls. Note that the free plan limits request from a key to 100 per day, so it may be worth utilizing a hard coded response while developing the front end to ensure you don't exceed the limit.

## Building

This app can be built using the following command:
`mvn clean install`

The compiled sources and bundled application can be found in the `target` directory.

## Unit Testing

Unit testing is run with [JUnit 5](https://junit.org/). Tests are run during build, or can be run on their own using command `mvn clean test`

## Running

This app can be run with the following command (assuming it is run from API root): `java -jar ./target/challenge-1.0.0.jar`

This API runs on port 3300.