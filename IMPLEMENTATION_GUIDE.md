# Shopping Cart App - Complete Microservices Implementation

This is a complete microservices-based shopping cart application with React frontend and Spring Boot backend services.

## Architecture Overview

### Frontend
- **React 19** with TypeScript
- **React Router** for navigation
- **Axios** for HTTP requests
- Pages: ProductList, Cart, Checkout

### Backend Microservices

1. **Eureka Server** (Port 8761)
   - Service registry and discovery
   - All services register with Eureka

2. **API Gateway** (Port 8080)
   - Routes requests to appropriate microservices
   - Circuit breaker pattern for resilience
   - Routes:
     - `/api/products/**` → Product Service (8081)
     - `/api/orders/**` → Order Service (8082)
     - `/api/payments/**` → Payment Service (8083)
     - `/api/orchestrator/**` → Transaction Orchestrator (8084)

3. **Product Service** (Port 8081)
   - CRUD operations for products
   - Inventory management
   - H2 in-memory database
   - Endpoints:
     - GET `/api/products` - List all products
     - GET `/api/products/{id}` - Get product by ID
     - POST `/api/products` - Create product
     - PUT `/api/products/{id}` - Update product
     - DELETE `/api/products/{id}` - Delete product
     - POST `/api/products/{id}/validate-inventory` - Validate and reduce inventory

4. **Order Service** (Port 8082)
   - Manage orders and order items
   - Validates inventory via Product Service (Feign client)
   - H2 in-memory database
   - Endpoints:
     - GET `/api/orders` - List all orders
     - GET `/api/orders/{id}` - Get order by ID
     - GET `/api/orders/customer/{customerId}` - Get orders by customer
     - POST `/api/orders` - Create order
     - PUT `/api/orders/{id}/status` - Update order status

5. **Payment Service** (Port 8083)
   - Payment processing with 90% success rate simulation
   - Payment refunds and cancellations
   - H2 in-memory database
   - Endpoints:
     - POST `/api/payments` - Initiate payment
     - POST `/api/payments/{id}/process` - Process payment
     - GET `/api/payments/{id}` - Get payment details
     - GET `/api/payments/order/{orderId}` - Get payment by order
     - POST `/api/payments/{id}/refund` - Refund payment

6. **Transaction Orchestrator** (Port 8084)
   - Implements Saga pattern for distributed transactions
   - Orchestrates Order + Payment workflow
   - Handles compensation (rollback) on failure
   - H2 in-memory database
   - Endpoints:
     - POST `/api/orchestrator/saga/execute` - Execute saga
     - GET `/api/orchestrator/saga/{sagaId}` - Get saga details
     - GET `/api/orchestrator/saga/order/{orderId}` - Get saga by order

7. **Log Aggregator** (Port 8085)
   - Centralized logging service
   - Collects logs from all services
   - H2 in-memory database
   - Endpoints:
     - GET `/api/logs` - Get all logs
     - GET `/api/logs/service/{serviceName}` - Get logs by service
     - GET `/api/logs/level/{level}` - Get logs by level
     - POST `/api/logs` - Create log entry

### Monitoring
- Spring Boot Actuator endpoints available on all services
- Prometheus metrics configuration included in `monitoring/prometheus.yml`
- Grafana configuration in `monitoring/grafana-datasource.yml`

## Prerequisites

- Java 11+
- Maven 3.6+
- Node.js 18+
- npm 9+

## Setup and Running

### 1. Start Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
# OR
mvn clean package
java -jar target/eureka-server-0.0.1-SNAPSHOT.jar
```
Access Eureka Dashboard: http://localhost:8761

### 2. Start API Gateway
```bash
cd api-gateway
mvn spring-boot:run
# OR
mvn clean package
java -jar target/api-gateway-0.0.1-SNAPSHOT.jar
```

### 3. Start Product Service
```bash
cd product-service
mvn spring-boot:run
# OR
mvn clean package
java -jar target/product-service-0.0.1-SNAPSHOT.jar
```
H2 Console: http://localhost:8081/h2-console

### 4. Start Order Service
```bash
cd order-service
mvn spring-boot:run
# OR
mvn clean package
java -jar target/order-service-0.0.1-SNAPSHOT.jar
```
H2 Console: http://localhost:8082/h2-console

### 5. Start Payment Service
```bash
cd payment-service
mvn spring-boot:run
# OR
mvn clean package
java -jar target/payment-service-0.0.1-SNAPSHOT.jar
```
H2 Console: http://localhost:8083/h2-console

### 6. Start Transaction Orchestrator
```bash
cd transaction-orchestrator
mvn spring-boot:run
# OR
mvn clean package
java -jar target/transaction-orchestrator-0.0.1-SNAPSHOT.jar
```
H2 Console: http://localhost:8084/h2-console

### 7. Start Log Aggregator
```bash
cd log-aggregator
mvn spring-boot:run
# OR
mvn clean package
java -jar target/log-aggregator-0.0.1-SNAPSHOT.jar
```
H2 Console: http://localhost:8085/h2-console

### 8. Start React Frontend
```bash
cd frontend
npm install
npm start
```
Application: http://localhost:3000

## Default Application Flow

1. **User visits** http://localhost:3000
2. **ProductList page** fetches products from API Gateway
3. **Add to Cart** stores items in local state
4. **Cart page** displays selected items
5. **Checkout** creates an order and initiates payment saga
6. **Transaction Orchestrator** manages the order+payment workflow:
   - Creates order in Order Service
   - Initiates payment in Payment Service
   - Processes payment (90% success rate)
   - Updates order status on success
   - Compensates (refunds/cancels) on failure

## Database Access

All services use H2 in-memory databases. Access via:
- Product Service: http://localhost:8081/h2-console
- Order Service: http://localhost:8082/h2-console
- Payment Service: http://localhost:8083/h2-console
- Transaction Orchestrator: http://localhost:8084/h2-console
- Log Aggregator: http://localhost:8085/h2-console

Default H2 credentials:
- JDBC URL: jdbc:h2:mem:<dbname> (e.g., jdbc:h2:mem:productdb)
- Username: sa
- Password: (leave blank)

## Key Features

### Microservices Patterns Implemented

1. **Service Discovery** - Eureka Server
2. **API Gateway** - Spring Cloud Gateway with routing
3. **Feign Clients** - Service-to-service communication
4. **Circuit Breaker** - Resilience4j for fault tolerance
5. **Saga Pattern** - Distributed transaction management with compensation
6. **Centralized Logging** - Log Aggregator service
7. **Monitoring** - Spring Boot Actuator + Prometheus metrics
8. **CORS Support** - All services enabled for cross-origin requests

### Database Models

**Product**
- id, name, description, price, quantity

**Order**
- id, customerId, status, totalPrice, items, createdAt, updatedAt

**OrderItem** (Embeddable)
- productId, quantity, price

**Payment**
- id, orderId, amount, status, paymentMethod, createdAt, updatedAt

**SagaTransaction**
- id, orderId, paymentId, status, failureReason

**LogEntry**
- id, serviceName, level, message, timestamp

## Testing the Application

### Sample Product Creation
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "quantity": 10
  }'
```

### Sample Order Creation
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer123",
    "totalPrice": 999.99,
    "items": [
      {
        "productId": 1,
        "quantity": 1,
        "price": 999.99
      }
    ]
  }'
```

### Execute Saga Transaction
```bash
curl -X POST "http://localhost:8080/api/orchestrator/saga/execute?orderId=1&amount=999.99&paymentMethod=CREDIT_CARD"
```

## Troubleshooting

### Services not registering with Eureka
- Check if Eureka Server is running on port 8761
- Verify network connectivity between services
- Check application.yml eureka.client.service-url.defaultZone

### Cannot connect to H2 Console
- Ensure the service is running
- Use correct JDBC URL (e.g., jdbc:h2:mem:productdb)
- Username: sa, Password: (blank)

### Frontend cannot reach backend
- Verify API Gateway is running on port 8080
- Check CORS configuration is enabled
- Verify all microservices are registered with Eureka

### Payment service always returns 500 error
- Check if database is initialized properly
- Verify spring.jpa.hibernate.ddl-auto is set to 'update'
- Check H2 console for table creation

## Project Structure

```
Shopping-cart-app/
├── frontend/                    # React frontend
│   ├── src/
│   │   ├── pages/              # ProductList, Cart, Checkout
│   │   ├── App.tsx             # Main component
│   │   └── index.tsx           # Entry point
│   └── package.json
├── eureka-server/              # Service Registry
├── api-gateway/                # API Gateway
├── product-service/            # Product CRUD Service
├── order-service/              # Order Management Service
├── payment-service/            # Payment Processing Service
├── transaction-orchestrator/   # Saga Orchestrator
├── log-aggregator/             # Log Collection Service
├── monitoring/                 # Prometheus & Grafana config
└── README.md                   # This file
```

## Next Steps for Production

1. Replace H2 with PostgreSQL/MySQL
2. Add Spring Security for authentication/authorization
3. Implement message queues (RabbitMQ/Kafka) for async communication
4. Add comprehensive error handling and retry logic
5. Implement circuit breaker configurations
6. Add distributed tracing (Sleuth + Zipkin)
7. Set up comprehensive logging (ELK Stack)
8. Implement rate limiting and throttling
9. Add input validation and sanitization
10. Deploy using Docker and Kubernetes

## Notes

- All services use H2 in-memory databases (data is lost on restart)
- Payment service has 90% success rate to simulate real-world scenarios
- Services communicate via HTTP/REST with Feign clients
- API Gateway provides single entry point to frontend
- All services register with Eureka for service discovery
- Transaction Orchestrator uses Saga pattern for distributed transactions

## License

MIT License

