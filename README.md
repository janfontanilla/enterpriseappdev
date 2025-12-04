# Hockey Microservices Architecture

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB (running on localhost:27017)
- Node.js 16+ and npm (for React frontend)

## Startup Order

Start services in the following order:

1. MongoDB (if not already running)
2. Eureka Server (port 8761)
3. Hockey Reactive Service (port 8080)
4. API Gateway (port 8081)
5. React Frontend (port 3000)

## Step-by-Step Instructions

### 1. Start MongoDB

Ensure MongoDB is running on localhost:27017:

```bash
# On macOS with Homebrew:
brew services start mongodb-community

# Or start manually:
mongod
```

### 2. Start Eureka Server

```bash
cd eureka-server
mvn spring-boot:run
```

Wait for Eureka to start (you'll see "Started EurekaServerApplication"). Access the dashboard at: http://localhost:8761

### 3. Start Hockey Reactive Service

Open a new terminal:

```bash
cd hockey-reactive-service
mvn spring-boot:run
```

Wait for the service to register with Eureka. The service will be available at:
- HTML UI: http://localhost:8080/teams
- JSON API: http://localhost:8080/teams (with Accept: application/json header)

### 4. Start API Gateway

Open a new terminal:

```bash
cd hockey-api-gateway
mvn spring-boot:run
```

The gateway will be available at: http://localhost:8081/api

### 5. Start React Frontend

Open a new terminal:

```bash
cd react-hockey-ui
npm install
npm start
```

The React app will open at: http://localhost:3000

## Verification

1. Check Eureka Dashboard: http://localhost:8761
   - You should see both `hockey-reactive-service` and `hockey-api-gateway` registered

2. Test Hockey Service directly:
   - HTML: http://localhost:8080/teams
   - JSON: `curl http://localhost:8080/teams -H "Accept: application/json"`

3. Test API Gateway:
   - `curl http://localhost:8081/api/teams`

4. Test React Frontend:
   - Open http://localhost:3000 in your browser

## Troubleshooting

- If MongoDB connection fails, ensure MongoDB is running on localhost:27017
- If Eureka registration fails, ensure Eureka Server is started first
- If CORS errors occur in React, check that API Gateway CORS is configured correctly
- If ports are in use, check and kill processes using those ports

