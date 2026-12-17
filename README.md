# Orders API - GitHub Actions and Docker training starter

## Prerequisites
- JDK 21
- Maven 3.9+ (or use the Maven wrapper if added by your team)
- Git
- Docker Desktop / Docker Engine
- GitHub account and Docker Hub account for the publishing lab

## Run locally
```bash
mvn clean verify
mvn spring-boot:run
curl http://localhost:8080/api/orders/health
```

## Build and run with Docker
```bash
docker build -t orders-api:local .
docker run --rm --name orders-api -p 8080:8080 orders-api:local
curl http://localhost:8080/api/orders/health
```

## GitHub Actions
1. Push the project to a GitHub repository.
2. The Java CI workflow runs on pushes and pull requests to `main`.
3. For image publishing, create a Docker Hub access token.
4. Add repository Actions secrets:
   - `DOCKERHUB_USERNAME`
   - `DOCKERHUB_TOKEN`
5. Push to `main` or push a version tag such as `v1.0.0`.
6. Confirm the image exists in Docker Hub.

Do not use your Docker Hub account password as a workflow secret. Use an access token.
