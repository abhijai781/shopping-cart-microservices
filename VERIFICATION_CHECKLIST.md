# Pre-Deployment Verification Checklist

Use this checklist to verify that everything is working correctly before deployment.

## ✅ Prerequisites Check

- [ ] Java 11+ installed: `java -version`
- [ ] Maven 3.6+ installed: `mvn -version`
- [ ] Node.js 18+ installed: `node -version`
- [ ] npm 9+ installed: `npm -version`
- [ ] Git installed (optional): `git --version`

## ✅ Project Setup

- [ ] All files extracted to `Shopping-cart-app/` directory
- [ ] `start-all.bat` script present (Windows)
- [ ] `start-all.sh` script present (macOS/Linux)
- [ ] All 7 service directories present:
  - [ ] eureka-server/
  - [ ] api-gateway/
  - [ ] product-service/
  - [ ] order-service/
  - [ ] payment-service/
  - [ ] transaction-orchestrator/
  - [ ] log-aggregator/
- [ ] frontend/ directory present with React app

## ✅ Frontend Verification

- [ ] `frontend/package.json` exists and contains:
  - [ ] react
  - [ ] react-dom
  - [ ] react-router-dom
  - [ ] axios
  - [ ] web-vitals
- [ ] `frontend/src/pages/ProductList.tsx` exists
- [ ] `frontend/src/pages/Cart.tsx` exists
- [ ] `frontend/src/pages/Checkout.tsx` exists
- [ ] `frontend/src/App.tsx` exists and has router setup
- [ ] `frontend/src/index.tsx` entry point exists

## ✅ Backend Services Verification

### Eureka Server
- [ ] `eureka-server/pom.xml` exists with spring-cloud-starter-netflix-eureka-server
- [ ] `eureka-server/src/main/java/.../EurekaServerApplication.java` has @EnableEurekaServer
- [ ] `eureka-server/src/main/resources/application.yml` configured for port 8761

### API Gateway
- [ ] `api-gateway/pom.xml` exists with spring-cloud-starter-gateway
- [ ] `api-gateway/src/main/resources/application.yml` has route configuration
- [ ] Routes configured for all 4 services (products, orders, payments, orchestrator)

### Product Service
- [ ] `product-service/pom.xml` has spring-boot-starter-data-jpa and h2
- [ ] `ProductServiceApplication.java` class exists
- [ ] `Product.java` entity with fields: id, name, description, price, quantity
- [ ] `ProductRepository.java` extends JpaRepository
- [ ] `ProductService.java` has CRUD and inventory validation
- [ ] `ProductController.java` has all REST endpoints
- [ ] `DataInitializer.java` loads 8 sample products
- [ ] `application.yml` configured for port 8081 and H2 database

### Order Service
- [ ] `order-service/pom.xml` has openfeign dependency
- [ ] `OrderServiceApplication.java` has @EnableFeignClients
- [ ] `Order.java` entity with status tracking
- [ ] `OrderStatus.java` enum with all statuses
- [ ] `OrderItem.java` embeddable class
- [ ] `OrderRepository.java` with findByCustomerId method
- [ ] `ProductServiceClient.java` Feign client exists
- [ ] `OrderService.java` validates inventory before creating order
- [ ] `OrderController.java` has all REST endpoints
- [ ] `application.yml` configured for port 8082

### Payment Service
- [ ] `payment-service/pom.xml` has datasource configuration
- [ ] `Payment.java` entity with status and paymentMethod
- [ ] `PaymentStatus.java` enum with all statuses
- [ ] `PaymentRepository.java` with findByOrderId method
- [ ] `PaymentService.java` has 90% success rate simulation
- [ ] `PaymentController.java` has all REST endpoints (initiate, process, refund)
- [ ] `application.yml` configured for port 8083 and H2 database

### Transaction Orchestrator
- [ ] `transaction-orchestrator/pom.xml` has openfeign dependency
- [ ] `TransactionOrchestratorApplication.java` has @EnableFeignClients
- [ ] `SagaTransaction.java` entity with status tracking
- [ ] `SagaStatus.java` enum with all saga statuses
- [ ] `OrderServiceClient.java` Feign client exists
- [ ] `PaymentServiceClient.java` Feign client exists
- [ ] `SagaOrchestrationService.java` has:
  - [ ] orchestrateTransaction() method
  - [ ] compensate() method
  - [ ] Error handling
- [ ] `OrchestratorController.java` has all REST endpoints
- [ ] `application.yml` configured for port 8084

### Log Aggregator
- [ ] `log-aggregator/pom.xml` exists
- [ ] `LogEntry.java` entity with id, serviceName, level, message, timestamp
- [ ] `LogRepository.java` with findByServiceName and findByLevel
- [ ] `LogService.java` has CRUD operations
- [ ] `LogController.java` has all REST endpoints
- [ ] `application.yml` configured for port 8085

## ✅ Configuration Files

- [ ] All `pom.xml` files have:
  - [ ] Correct Spring Boot version (2.7.5)
  - [ ] Spring Cloud dependency management (2021.0.4)
  - [ ] Java version set to 11
- [ ] All `application.yml` files have:
  - [ ] Correct server port
  - [ ] Spring application name
  - [ ] Eureka client configuration
  - [ ] H2 database configuration (if applicable)
  - [ ] Actuator management endpoints enabled

## ✅ Dependencies Check

- [ ] All services have spring-cloud-starter-netflix-eureka-client
- [ ] Order & Orchestrator have spring-cloud-starter-openfeign
- [ ] All services have spring-boot-starter-actuator
- [ ] All JDBC services have com.h2database:h2
- [ ] All services have org.springframework.boot:spring-boot-starter-web
- [ ] Product & Order have spring-boot-starter-data-jpa

## ✅ Ports Configuration

- [ ] Frontend: 3000
- [ ] API Gateway: 8080
- [ ] Product Service: 8081
- [ ] Order Service: 8082
- [ ] Payment Service: 8083
- [ ] Transaction Orchestrator: 8084
- [ ] Log Aggregator: 8085
- [ ] Eureka Server: 8761

## ✅ Documentation

- [ ] README.md exists with overview
- [ ] QUICK_START.md exists with setup instructions
- [ ] IMPLEMENTATION_GUIDE.md exists with technical details
- [ ] IMPLEMENTATION_SUMMARY.md exists with checklist
- [ ] Code comments present in critical sections

## ✅ Build & Runtime

- [ ] Run `mvn clean install` in each service directory (or just build later)
- [ ] Verify no compilation errors:
  ```bash
  cd product-service && mvn clean compile
  cd order-service && mvn clean compile
  cd payment-service && mvn clean compile
  cd transaction-orchestrator && mvn clean compile
  cd log-aggregator && mvn clean compile
  cd api-gateway && mvn clean compile
  cd eureka-server && mvn clean compile
  ```

## ✅ Database Verification

- [ ] All H2 databases configured with in-memory storage
- [ ] All ddl-auto set to "update"
- [ ] All H2 consoles enabled
- [ ] H2 accessible at:
  - [ ] http://localhost:8081/h2-console (Product)
  - [ ] http://localhost:8082/h2-console (Order)
  - [ ] http://localhost:8083/h2-console (Payment)
  - [ ] http://localhost:8084/h2-console (Orchestrator)
  - [ ] http://localhost:8085/h2-console (Logs)

## ✅ Startup Verification

### Windows Users
1. [ ] Navigate to project directory
2. [ ] Run `start-all.bat`
3. [ ] Verify 8 terminal windows open (one per service + frontend)
4. [ ] Wait 40-50 seconds for all services to start
5. [ ] Check browser opens to http://localhost:3000

### macOS/Linux Users
1. [ ] Navigate to project directory
2. [ ] Run `chmod +x start-all.sh`
3. [ ] Run `./start-all.sh`
4. [ ] Verify services building and starting
5. [ ] Browser should open to http://localhost:3000

## ✅ Service Health Check

Once all services are running:

### Eureka Dashboard
- [ ] Visit http://localhost:8761
- [ ] Verify all 7 services are registered:
  - [ ] product-service
  - [ ] order-service
  - [ ] payment-service
  - [ ] transaction-orchestrator
  - [ ] log-aggregator
  - [ ] api-gateway (might show as "unknown")
  - [ ] eureka-server

### API Gateway
- [ ] `curl http://localhost:8080/actuator/health` returns UP

### Product Service
- [ ] `curl http://localhost:8080/api/products` returns list of 8 products
- [ ] `curl http://localhost:8081/h2-console` loads H2 console

### Frontend
- [ ] http://localhost:3000 loads
- [ ] Products page displays 8 products
- [ ] Add to cart functionality works
- [ ] Cart page shows items
- [ ] Checkout page loads

## ✅ Functional Testing

### Product Listing
- [ ] Navigate to Products page
- [ ] All 8 sample products load
- [ ] Product details visible (name, price, description, quantity)
- [ ] Add to Cart buttons work

### Cart Management
- [ ] Add product to cart
- [ ] Navigate to Cart page
- [ ] Item appears in cart
- [ ] Quantity can be updated
- [ ] Remove button works
- [ ] Cart total calculates correctly
- [ ] Clear cart button empties cart

### Checkout & Saga
- [ ] Add product to cart
- [ ] Go to Checkout
- [ ] Review order summary
- [ ] Enter customer ID (or use auto-generated)
- [ ] Select payment method
- [ ] Click Place Order
- [ ] Monitor processing message
- [ ] Verify saga status message appears
- [ ] Check if payment succeeds or fails (90% success rate)

### Order Confirmation
- [ ] After successful checkout, message shows "Order placed successfully!"
- [ ] Cart is cleared
- [ ] Can verify order in database via H2 console

### Error Handling
- [ ] Empty cart checkout shows error
- [ ] API errors display user-friendly messages
- [ ] Payment failures show compensation status

## ✅ Data Verification

### H2 Console Access
- [ ] Product Service: http://localhost:8081/h2-console
  - [ ] JDBC URL: `jdbc:h2:mem:productdb`
  - [ ] Username: `sa`
  - [ ] Password: (blank)
  - [ ] Verify PRODUCTS table has 8 rows
  
- [ ] Order Service: http://localhost:8082/h2-console
  - [ ] JDBC URL: `jdbc:h2:mem:orderdb`
  - [ ] Verify ORDERS table after checkout
  
- [ ] Payment Service: http://localhost:8083/h2-console
  - [ ] JDBC URL: `jdbc:h2:mem:paymentdb`
  - [ ] Verify PAYMENTS table after checkout
  
- [ ] Transaction Orchestrator: http://localhost:8084/h2-console
  - [ ] JDBC URL: `jdbc:h2:mem:orchestratordb`
  - [ ] Verify SAGAS table has saga transaction record

## ✅ Performance Check

- [ ] Services start within 40-50 seconds total
- [ ] Frontend loads products quickly (<1 second)
- [ ] Cart updates instantly
- [ ] Checkout completes within 3-5 seconds
- [ ] No console errors in browser DevTools

## ✅ Final Verification

- [ ] All 8 services running without errors
- [ ] Frontend responsive and working
- [ ] Complete checkout flow successful
- [ ] No port conflicts
- [ ] No database connection issues
- [ ] All microservices communicate correctly
- [ ] Saga pattern working (compensation on failure)

## 🎉 Success Criteria

✅ All checks passed?
✅ Ready for deployment!

---

If any check fails, see QUICK_START.md troubleshooting section or IMPLEMENTATION_GUIDE.md for detailed help.

