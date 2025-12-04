#!/bin/bash

echo "Stopping all Hockey Microservices..."

pkill -f "eureka-server"
pkill -f "hockey-reactive-service"
pkill -f "hockey-api-gateway"
pkill -f "react-scripts"

echo "All services stopped."

