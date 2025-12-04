#!/bin/bash

echo "Starting Hockey Microservices Architecture..."
echo ""

echo "Step 1: Checking MongoDB..."
if ! pgrep -x "mongod" > /dev/null; then
    echo "MongoDB is not running. Please start MongoDB first:"
    echo "  brew services start mongodb-community"
    echo "  or"
    echo "  mongod"
    exit 1
fi
echo "MongoDB is running."
echo ""

echo "Step 2: Starting Eureka Server (port 8761)..."
cd eureka-server
mvn spring-boot:run > ../eureka.log 2>&1 &
EUREKA_PID=$!
echo "Eureka Server starting (PID: $EUREKA_PID). Waiting 15 seconds..."
sleep 15
cd ..

echo "Step 3: Starting Hockey Reactive Service (port 8080)..."
cd hockey-reactive-service
mvn spring-boot:run > ../hockey-service.log 2>&1 &
HOCKEY_PID=$!
echo "Hockey Service starting (PID: $HOCKEY_PID). Waiting 15 seconds..."
sleep 15
cd ..

echo "Step 4: Starting API Gateway (port 8081)..."
cd hockey-api-gateway
mvn spring-boot:run > ../gateway.log 2>&1 &
GATEWAY_PID=$!
echo "API Gateway starting (PID: $GATEWAY_PID). Waiting 10 seconds..."
sleep 10
cd ..

echo "Step 5: Starting React Frontend (port 3000)..."
cd react-hockey-ui
if [ ! -d "node_modules" ]; then
    echo "Installing npm dependencies..."
    npm install
fi
npm start > ../react.log 2>&1 &
REACT_PID=$!
cd ..

echo ""
echo "All services are starting!"
echo ""
echo "Service PIDs:"
echo "  Eureka Server: $EUREKA_PID"
echo "  Hockey Service: $HOCKEY_PID"
echo "  API Gateway: $GATEWAY_PID"
echo "  React Frontend: $REACT_PID"
echo ""
echo "Access points:"
echo "  Eureka Dashboard: http://localhost:8761"
echo "  Hockey Service UI: http://localhost:8080/teams"
echo "  API Gateway: http://localhost:8081/api/teams"
echo "  React Frontend: http://localhost:3000"
echo ""
echo "Logs are in: eureka.log, hockey-service.log, gateway.log, react.log"
echo ""
echo "To stop all services, run: ./stop-all.sh"
echo "Or manually kill PIDs: kill $EUREKA_PID $HOCKEY_PID $GATEWAY_PID $REACT_PID"

