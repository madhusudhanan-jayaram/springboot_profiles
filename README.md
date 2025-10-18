Spring Boot Profiles Example

This small project demonstrates Spring Boot profiles with profile-specific beans.

Structure
- src/main/java: application sources
- src/main/resources: application.properties, application-dev.properties, application-prod.properties
- src/test/java: simple Spring tests that activate `dev` and `prod` profiles

How to run
1. Build & test:

   mvn test

2. Run the app with the default (dev) profile:

   mvn spring-boot:run

3. Run the app with a specific profile (prod):

   mvn -Dspring-boot.run.profiles=prod spring-boot:run

Endpoints
- GET /api/profiles -> returns active and default profiles
- GET /api/greeting  -> returns a greeting provided by the profile-specific bean

Notes
- Default profile is `dev` (set in application.properties)
- The GreetingService is implemented differently for `dev` and `prod` profiles

