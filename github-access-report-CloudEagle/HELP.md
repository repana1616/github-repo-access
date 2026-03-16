# GitHub Organization Access Report

This project generates a report showing which users have access to which repositories within a GitHub organization.

## Features

- Connects to GitHub REST API
- Retrieves organization repositories
- Fetches repository collaborators
- Aggregates user to repository access
- Exposes REST API returning JSON report

## Technology Stack

- Java 17
- Spring Boot
- Maven
- GitHub REST API

## Configuration

Edit `application.properties`

github.token=YOUR_GITHUB_TOKEN  
github.org=YOUR_ORGANIZATION

## Running the Application


mvn spring-boot:run


## API Endpoint


GET /api/github/access-report


Example:


http://localhost:8080/api/github/access-report


## Example Output


{
"john": ["repo1","repo2"],
"alice": ["repo2"]
}


## Design Decisions

- Layered architecture (Controller → Service → Client)
- GitHub REST API integration
- Aggregation using HashMap
- Simple scalable design
