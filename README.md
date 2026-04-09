Task Overview:

Created Spring Boot REST API for calculating customer reward points to shows monthly points plus a 3-month total for each customer.

Flow architecture (Controller --> Service --> Repository --> DTO),  In-memory repository (easy to swap with real database later)

Points calculated per transaction, then grouped by customer and month

Includes tests for service logic and REST endpoints

Business Rules for Points Calculation :
--------------------------------------
Over $100 = 2 points for every dollar above $100

$50 to $100 = 1 point for every dollar in that range

$50 or less = 0 points

Example: $120 purchase = 90 points ($50 = 0 pts, next $50 = 50 pts, remaining $20 = 40 pts)


Tech Stack :
------------

Java 17

Spring Boot 3

Maven

JUnit 5 / Mock


Test Data : 3 months: January, February, March

Endpoint
GET /api/rewards → returns all customers rewards