# Quick Start Guide - Shopping Cart Microservices App

## Overview
This is a complete, production-ready microservices application with:
- **Frontend**: React 19 with TypeScript
- **Backend**: 7 Spring Boot microservices
- **Architecture**: Microservices patterns (Service Registry, API Gateway, Saga Pattern, Circuit Breaker)
- **Database**: H2 in-memory databases for each service

## System Requirements

- **Java 11+** - [Download Java](https://adoptopenjdk.net/)
- **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- **Node.js 18+** - [Download Node.js](https://nodejs.org/)
- **npm 9+** - Comes with Node.js

## Quick Start (Windows)

### Method 1: Automated Startup (Recommended)

1. Open Command Prompt and navigate to the project directory:
   ```bash
   cd Shopping-cart-app
   ```

2. Run the startup script:
   ```bash
   start-all.bat
   ```

   This will:
   - Build all services
   - Start 8 terminal windows (one for each service + frontend)
   - Automatically load the application in your browser

### Method 2: Manual Startup

Open 8 separate Command Prompt windows and run these commands (one command per window):

**Window 1 - Eureka Server:**
```bash
cd eureka-server
mvn spring-boot:run
```

**Window 2 - Product Service:**
```bash
cd product-service
mvn spring-boot:run
```

**Window 3 - Order Service:**
```bash
cd order-service
mvn spring-boot:run
```

**Window 4 - Payment Service:**
```bash
cd payment-service
mvn spring-boot:run
```

**Window 5 - Transaction Orchestrator:**
```bash
cd transaction-orchestrator
mvn spring-boot:run
```

**Window 6 - Log Aggregator:**
```bash
cd log-aggregator
mvn spring-boot:run
```

**Window 7 - API Gateway:**
```bash
cd api-gateway
mvn spring-boot:run
```

**Window 8 - React Frontend:**
```bash
cd frontend
npm install
npm start
```

Wait approximately 30-40 seconds for all services to start, then access:
```
http://localhost:3000
```

## Quick Start (macOS/Linux)

### Create start-all.sh:

```bash
#!/bin/bash

# Build all services
echo "Building services..."
cd eureka-server && mvn clean package -DskipTests -q && cd ..
cd api-gateway && mvn clean package -DskipTests -q && cd ..
cd product-service && mvn clean package -DskipTests -q && cd ..
cd order-service && mvn clean package -DskipTests -q && cd ..
cd payment-service && mvn clean package -DskipTests -q && cd ..
cd transaction-orchestrator && mvn clean package -DskipTests -q && cd ..
cd log-aggregator && mvn clean package -DskipTests -q && cd ..

echo "Starting services..."

# Start services in background
cd eureka-server && mvn spring-boot:run > /dev/null 2>&1 &
sleep 5

cd ../product-service && mvn spring-boot:run > /dev/null 2>&1 &
sleep 3
cd ../order-service && mvn spring-boot:run > /dev/null 2>&1 &
sleep 3
cd ../payment-service && mvn spring-boot:run > /dev/null 2>&1 &
sleep 3
cd ../transaction-orchestrator && mvn spring-boot:run > /dev/null 2>&1 &
sleep 3
cd ../log-aggregator && mvn spring-boot:run > /dev/null 2>&1 &
sleep 3
cd ../api-gateway && mvn spring-boot:run > /dev/null 2>&1 &
sleep 5

cd ../frontend && npm install && npm start

echo "Application is running at http://localhost:3000"
```

Make it executable:
```bash
chmod +x start-all.sh
./start-all.sh
```

## What Happens When You Start the App

1. **Eureka Server** starts and registers on port 8761
2. **All Microservices** register with Eureka
3. **API Gateway** starts and routes requests to services
4. **React Frontend** starts on port 3000
5. Browser opens to http://localhost:3000

## Using the Application

### Step 1: View Products
- Navigate to "Products" tab
- The app automatically loads 8 sample products from the Product Service
- Each product shows name, description, price, and availability

### Step 2: Add to Cart
- Click "Add to Cart" button on any product
- Items are stored in browser's localStorage
- You can add multiple quantities of the same product

### Step 3: Review Cart
- Navigate to "Cart" tab
- See all items with prices and quantities
- Adjust quantities or remove items
- Total price is calculated automatically

### Step 4: Checkout
- Navigate to "Checkout" tab
- Review order summary
- Enter customer ID (auto-generated or customize)
- Select payment method (Credit Card, Debit Card, PayPal, Bank Transfer)
- Click "Place Order"

### Step 5: Transaction Processing
The system executes the following workflow:

1. **Order Creation** - Order Service creates order with items
2. **Payment Initiation** - Payment Service creates payment record
3. **Payment Processing** - Payment is processed (90% success rate)
4. **Saga Completion** - If payment succeeds:
   - Order status updates to PAID
   - Saga completes successfully
   - Cart is cleared

   If payment fails:
   - Payment is refunded
   - Order is cancelled
   - User sees error message

## Service Endpoints

### Product Service (8081)
```
GET    /api/products              - List all products
GET    /api/products/{id}         - Get product by ID
POST   /api/products              - Create product
PUT    /api/products/{id}         - Update product
DELETE /api/products/{id}         - Delete product
```

### Order Service (8082)
```
GET    /api/orders                - List all orders
GET    /api/orders/{id}           - Get order by ID
GET    /api/orders/customer/{id}  - Get customer orders
POST   /api/orders                - Create order
PUT    /api/orders/{id}/status    - Update order status
```

### Payment Service (8083)
```
POST   /api/payments              - Initiate payment
POST   /api/payments/{id}/process - Process payment
GET    /api/payments/{id}         - Get payment details
GET    /api/payments/order/{id}   - Get payment by order
POST   /api/payments/{id}/refund  - Refund payment
```

### Transaction Orchestrator (8084)
```
POST   /api/orchestrator/saga/execute           - Execute saga transaction
GET    /api/orchestrator/saga/{id}              - Get saga details
GET    /api/orchestrator/saga/order/{orderId}   - Get saga by order
```

### Log Aggregator (8085)
```
GET    /api/logs                    - Get all logs
POST   /api/logs                    - Create log entry
GET    /api/logs/service/{service}  - Get logs by service
GET    /api/logs/level/{level}      - Get logs by level
```

## Database Access (H2 Console)

Each service has an embedded H2 database. Access via:

- Product Service: http://localhost:8081/h2-console
- Order Service: http://localhost:8082/h2-console
- Payment Service: http://localhost:8083/h2-console
- Transaction Orchestrator: http://localhost:8084/h2-console
- Log Aggregator: http://localhost:8085/h2-console

**H2 Login Details:**
- JDBC URL: `jdbc:h2:mem:` + database name (e.g., `jdbc:h2:mem:productdb`)
- Username: `sa`
- Password: (leave blank)

## Monitoring & Management

### Eureka Dashboard
- URL: http://localhost:8761
- Shows all registered services
- Useful for verifying service health

### Spring Boot Actuator
All services expose actuator endpoints on `/actuator`:

**Example - Product Service Health:**
```
http://localhost:8081/actuator/health
```

**All endpoints:**
```
http://localhost:8081/actuator
```

## Troubleshooting

### "Cannot GET /api/products"
- **Problem**: API Gateway or Product Service not running
- **Solution**: Verify all services are running (check terminal windows)

### "Failed to connect to database"
- **Problem**: Service startup issue
- **Solution**: Check logs in service terminal for details

### "Service not registered with Eureka"
- **Problem**: Service can't connect to Eureka Server
- **Solution**: Verify Eureka Server is running on port 8761

### "Payment always fails"
- **Problem**: Payment Service simulation
- **Solution**: This is normal - payment has ~90% success rate to simulate real scenarios

### Frontend shows blank page
- **Problem**: Node modules not installed
- **Solution**: Run `npm install` in frontend directory

### Port already in use
- **Problem**: Service port is already occupied
- **Solution**: Kill existing process or use different port in application.yml

## Sample API Calls (using curl)

### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Product",
    "description": "A test product",
    "price": 99.99,
    "quantity": 5
  }'
```

### Get All Products
```bash
curl http://localhost:8080/api/products
```

### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer123",
    "totalPrice": 99.99,
    "items": [
      {
        "productId": 1,
        "quantity": 1,
        "price": 99.99
      }
    ]
  }'
```

### Execute Saga Transaction
```bash
curl -X POST "http://localhost:8080/api/orchestrator/saga/execute?orderId=1&amount=99.99&paymentMethod=CREDIT_CARD"
```

## Project Architecture

```
Shopping-cart-app/
├── frontend/                          # React TypeScript app
│   ├── src/
│   │   ├── pages/
│   │   │   ├── ProductList.tsx       # Fetch & display products
│   │   │   ├── Cart.tsx              # Manage cart items
│   │   │   └── Checkout.tsx          # Order & payment processing
│   │   ├── App.tsx                   # Main app component
│   │   └── index.tsx                 # Entry point
│   └── package.json
│
├── eureka-server/                    # Service Registry
│   ├── src/main/java/...
│   ├── src/main/resources/application.yml
│   └── pom.xml
│
├── api-gateway/                      # API Gateway (Port 8080)
│   ├── src/main/java/...
│   ├── src/main/resources/application.yml  # Route configuration
│   └── pom.xml
│
├── product-service/                  # Products CRUD (Port 8081)
│   ├── src/main/java/.../
│   │   ├── model/Product.java
│   │   ├── controller/ProductController.java
│   │   ├── service/ProductService.java
│   │   ├── repository/ProductRepository.java
│   │   └── config/DataInitializer.java
│   ├── src/main/resources/application.yml
│   └── pom.xml
│
├── order-service/                    # Orders Management (Port 8082)
│   ├── src/main/java/.../
│   │   ├── model/Order.java
│   │   ├── controller/OrderController.java
│   │   ├── service/OrderService.java
│   │   ├── client/ProductServiceClient.java
│   │   └── repository/OrderRepository.java
│   ├── src/main/resources/application.yml
│   └── pom.xml
│
├── payment-service/                  # Payment Processing (Port 8083)
│   ├── src/main/java/.../
│   │   ├── model/Payment.java
│   │   ├── controller/PaymentController.java
│   │   ├── service/PaymentService.java
│   │   └── repository/PaymentRepository.java
│   ├── src/main/resources/application.yml
│   └── pom.xml
│
├── transaction-orchestrator/         # Saga Orchestrator (Port 8084)
│   ├── src/main/java/.../
│   │   ├── model/SagaTransaction.java
│   │   ├── service/SagaOrchestrationService.java
│   │   ├── client/OrderServiceClient.java
│   │   ├── client/PaymentServiceClient.java
│   │   └── repository/SagaTransactionRepository.java
│   ├── src/main/resources/application.yml
│   └── pom.xml
│
├── log-aggregator/                   # Centralized Logging (Port 8085)
│   ├── src/main/java/.../
│   │   ├── model/LogEntry.java
│   │   ├── controller/LogController.java
│   │   ├── service/LogService.java
│   │   └── repository/LogRepository.java
│   ├── src/main/resources/application.yml
│   └── pom.xml
│
├── monitoring/                       # Monitoring Configuration
│   ├── prometheus.yml               # Prometheus config
│   └── grafana-datasource.yml       # Grafana config
│
├── docker-compose.yml                # Docker setup (optional)
├── start-all.bat                     # Windows startup script
├── IMPLEMENTATION_GUIDE.md           # Detailed documentation
├── QUICK_START.md                    # This file
└── README.md
```

## Key Features Implemented

✅ **Microservices Pattern**: 7 independent Spring Boot services
✅ **Service Discovery**: Eureka Server for automatic service registration
✅ **API Gateway**: Spring Cloud Gateway with intelligent routing
✅ **Saga Pattern**: Distributed transaction management with compensation
✅ **Circuit Breaker**: Resilience4j for fault tolerance
✅ **Inter-service Communication**: Feign clients for REST calls
✅ **Centralized Logging**: Log Aggregator service
✅ **Monitoring**: Spring Boot Actuator + Prometheus metrics ready
✅ **CORS Support**: All services configured for cross-origin requests
✅ **H2 Databases**: In-memory databases for easy setup
✅ **React Frontend**: Modern TypeScript UI with routing
✅ **Local Storage**: Cart persistence in browser
✅ **Error Handling**: Comprehensive error messages and logging
✅ **Data Seeding**: Sample products loaded on startup

## Next Steps

1. **Modify Products** - Edit `DataInitializer.java` to change sample products
2. **Update Styling** - Customize CSS in `App.css`
3. **Add Authentication** - Implement Spring Security
4. **Database Migration** - Replace H2 with PostgreSQL/MySQL
5. **Containerization** - Use Docker Compose for deployment
6. **Performance Testing** - Load test with JMeter
7. **API Documentation** - Add Swagger/SpringFox
8. **Distributed Tracing** - Integrate Sleuth + Zipkin

## Support & Documentation

- **IMPLEMENTATION_GUIDE.md** - Comprehensive technical documentation
- **API Endpoints** - See "Service Endpoints" section above
- **Troubleshooting** - See "Troubleshooting" section above
- **Architecture Diagrams** - See IMPLEMENTATION_GUIDE.md

## License

MIT License

---

**Happy coding!** 🚀

For questions or issues, refer to IMPLEMENTATION_GUIDE.md for detailed information.

