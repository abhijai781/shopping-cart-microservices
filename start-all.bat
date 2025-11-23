@echo off
REM Shopping Cart App - Complete Startup Script
REM This script starts all microservices and the frontend

echo ========================================
echo Shopping Cart App - Startup Script
echo ========================================
echo.

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed. Please install Maven first.
    exit /b 1
)

REM Check if Node.js is installed
node -v >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Node.js is not installed. Please install Node.js first.
    exit /b 1
)

echo Building all services...
echo.

REM Build Eureka Server
echo Building Eureka Server...
cd eureka-server
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build Eureka Server
    cd ..
    exit /b 1
)
cd ..

REM Build API Gateway
echo Building API Gateway...
cd api-gateway
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build API Gateway
    cd ..
    exit /b 1
)
cd ..

REM Build Product Service
echo Building Product Service...
cd product-service
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build Product Service
    cd ..
    exit /b 1
)
cd ..

REM Build Order Service
echo Building Order Service...
cd order-service
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build Order Service
    cd ..
    exit /b 1
)
cd ..

REM Build Payment Service
echo Building Payment Service...
cd payment-service
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build Payment Service
    cd ..
    exit /b 1
)
cd ..

REM Build Transaction Orchestrator
echo Building Transaction Orchestrator...
cd transaction-orchestrator
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build Transaction Orchestrator
    cd ..
    exit /b 1
)
cd ..

REM Build Log Aggregator
echo Building Log Aggregator...
cd log-aggregator
call mvn clean package -DskipTests -q
if %errorlevel% neq 0 (
    echo ERROR: Failed to build Log Aggregator
    cd ..
    exit /b 1
)
cd ..

echo.
echo ========================================
echo All services built successfully!
echo ========================================
echo.
echo Starting services in separate terminals...
echo.

REM Start Eureka Server
echo Starting Eureka Server on port 8761...
start "Eureka Server" cmd /k "cd eureka-server && mvn spring-boot:run"
timeout /t 5 /nobreak

REM Start Product Service
echo Starting Product Service on port 8081...
start "Product Service" cmd /k "cd product-service && mvn spring-boot:run"
timeout /t 3 /nobreak

REM Start Order Service
echo Starting Order Service on port 8082...
start "Order Service" cmd /k "cd order-service && mvn spring-boot:run"
timeout /t 3 /nobreak

REM Start Payment Service
echo Starting Payment Service on port 8083...
start "Payment Service" cmd /k "cd payment-service && mvn spring-boot:run"
timeout /t 3 /nobreak

REM Start Transaction Orchestrator
echo Starting Transaction Orchestrator on port 8084...
start "Transaction Orchestrator" cmd /k "cd transaction-orchestrator && mvn spring-boot:run"
timeout /t 3 /nobreak

REM Start Log Aggregator
echo Starting Log Aggregator on port 8085...
start "Log Aggregator" cmd /k "cd log-aggregator && mvn spring-boot:run"
timeout /t 3 /nobreak

REM Start API Gateway
echo Starting API Gateway on port 8080...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"
timeout /t 5 /nobreak

REM Start Frontend
echo Starting React Frontend on port 3000...
start "Frontend" cmd /k "cd frontend && npm install && npm start"

echo.
echo ========================================
echo All services are starting!
echo ========================================
echo.
echo Access the application at: http://localhost:3000
echo.
echo Service URLs:
echo - Frontend: http://localhost:3000
echo - API Gateway: http://localhost:8080
echo - Eureka Dashboard: http://localhost:8761
echo - Product Service: http://localhost:8081
echo - Order Service: http://localhost:8082
echo - Payment Service: http://localhost:8083
echo - Transaction Orchestrator: http://localhost:8084
echo - Log Aggregator: http://localhost:8085
echo.
echo Press any key to continue...
pause

