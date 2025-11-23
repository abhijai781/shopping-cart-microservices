#!/bin/bash

# Shopping Cart App - Unix/Linux/macOS Startup Script
# This script builds and starts all microservices and the frontend

set -e

echo "========================================"
echo "Shopping Cart App - Startup Script"
echo "========================================"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed. Please install Maven first."
    exit 1
fi

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "ERROR: Node.js is not installed. Please install Node.js first."
    exit 1
fi

# Create a log directory
mkdir -p logs

echo "Building all services..."
echo ""

# Function to build a service
build_service() {
    service_name=$1
    echo "Building $service_name..."
    cd "$service_name"
    mvn clean package -DskipTests -q > ../logs/${service_name}_build.log 2>&1
    if [ $? -eq 0 ]; then
        echo "✓ $service_name built successfully"
    else
        echo "✗ ERROR: Failed to build $service_name"
        cat ../logs/${service_name}_build.log
        exit 1
    fi
    cd ..
}

# Build all services
build_service "eureka-server"
build_service "api-gateway"
build_service "product-service"
build_service "order-service"
build_service "payment-service"
build_service "transaction-orchestrator"
build_service "log-aggregator"

echo ""
echo "========================================"
echo "All services built successfully!"
echo "========================================"
echo ""
echo "Starting services..."
echo ""

# Function to start a service
start_service() {
    service_name=$1
    port=$2
    echo "Starting $service_name on port $port..."
    cd "$service_name"
    mvn spring-boot:run > ../logs/${service_name}_run.log 2>&1 &
    SERVICE_PID=$!
    echo $SERVICE_PID > ../logs/${service_name}.pid
    cd ..
    sleep 3
}

# Start services in order
start_service "eureka-server" "8761"
start_service "product-service" "8081"
start_service "order-service" "8082"
start_service "payment-service" "8083"
start_service "transaction-orchestrator" "8084"
start_service "log-aggregator" "8085"
start_service "api-gateway" "8080"

echo ""
echo "Starting React Frontend..."
cd frontend
npm install > ../logs/frontend_npm.log 2>&1
npm start > ../logs/frontend_run.log 2>&1 &
FRONTEND_PID=$!
echo $FRONTEND_PID > ../logs/frontend.pid
cd ..

echo ""
echo "========================================"
echo "All services are starting!"
echo "========================================"
echo ""
echo "Access the application at: http://localhost:3000"
echo ""
echo "Service URLs:"
echo "- Frontend: http://localhost:3000"
echo "- API Gateway: http://localhost:8080"
echo "- Eureka Dashboard: http://localhost:8761"
echo "- Product Service: http://localhost:8081"
echo "- Order Service: http://localhost:8082"
echo "- Payment Service: http://localhost:8083"
echo "- Transaction Orchestrator: http://localhost:8084"
echo "- Log Aggregator: http://localhost:8085"
echo ""
echo "Service logs are available in: ./logs/ directory"
echo ""
echo "To stop all services, run: ./stop-all.sh"
echo ""

