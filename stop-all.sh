#!/bin/bash

# Shopping Cart App - Stop Script
# This script stops all running microservices and frontend

echo "Stopping all services..."
echo ""

# Function to stop a service
stop_service() {
    service_name=$1
    if [ -f "logs/${service_name}.pid" ]; then
        pid=$(cat logs/${service_name}.pid)
        if kill -0 $pid 2>/dev/null; then
            echo "Stopping $service_name (PID: $pid)..."
            kill $pid
            rm logs/${service_name}.pid
        fi
    fi
}

# Stop all services
stop_service "frontend"
stop_service "api-gateway"
stop_service "transaction-orchestrator"
stop_service "log-aggregator"
stop_service "payment-service"
stop_service "order-service"
stop_service "product-service"
stop_service "eureka-server"

echo ""
echo "All services stopped!"
echo ""

