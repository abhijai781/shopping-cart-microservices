# Shopping Cart Microservices Application

A complete, production-ready microservices-based shopping cart application demonstrating modern cloud-native architecture patterns.

## 🎯 Project Overview

This project showcases a fully-functional e-commerce platform built using:
- **Frontend**: React 19 with TypeScript
- **Backend**: 7 Spring Boot Microservices
- **Architecture**: Cloud-native patterns (Service Registry, API Gateway, Saga Pattern, Circuit Breaker)
- **Databases**: H2 in-memory (easily replaceable with PostgreSQL/MySQL)

## 📚 Quick Navigation

- **New Users**: Start with [QUICK_START.md](QUICK_START.md) - Get up and running in 5 minutes
- **Detailed Info**: See [IMPLEMENTATION_GUIDE.md](IMPLEMENTATION_GUIDE.md) - Comprehensive technical documentation
- **Visual Architecture**: Scroll down to see architecture diagrams

## 🚀 Getting Started (30 seconds)

### Windows Users:
```bash
cd Shopping-cart-app
start-all.bat
```

### macOS/Linux Users:
```bash
cd Shopping-cart-app
chmod +x start-all.sh
./start-all.sh
```

Then open: **http://localhost:3000**

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        CLIENT LAYER                             │
│                    React Frontend (Port 3000)                   │
│                   - ProductList Component                       │
│                   - Cart Management                             │
│                   - Checkout Flow                               │
└──────────────────────┬──────────────────────────────────────────┘
                       │ HTTP/REST
┌──────────────────────▼──────────────────────────────────────────┐
│                      API GATEWAY (Port 8080)                    │
│             Spring Cloud Gateway with Routing Rules             │
│         - Route /api/products/* → Product Service               │
│         - Route /api/orders/* → Order Service                   │
│         - Route /api/payments/* → Payment Service               │
│         - Route /api/orchestrator/* → Orchestrator              │
└──────────────────────┬──────────────────────────────────────────┘
                       │
       ┌───────────────┼───────────────┬──────────────┐
       │               │               │              │
       ▼               ▼               ▼              ▼
   ┌────────────┐ ┌────────────┐ ┌────────────┐ ┌──────────────┐
   │ Product    │ │ Order      │ │ Payment    │ │ Transaction  │
   │ Service    │ │ Service    │ │ Service    │ │ Orchestrator │
   │ (8081)     │ │ (8082)     │ │ (8083)     │ │ (8084)       │
   │            │ │            │ │            │ │              │
   │ - CRUD     │ │ - Create   │ │ - Process  │ │ - Saga       │
   │ - Inventory│ │ - Validate │ │ - Status   │ │ - Feign      │
   │ - H2 DB    │ │ - H2 DB    │ │ - H2 DB    │ │ - H2 DB      │
   └────────────┘ └────────────┘ └────────────┘ └──────────────┘
       │               │               │              │
       │               └───────────────┼──────────────┤
       │                               │              │
       └───────────────────────────────┼──────────────┘
                                       │
                         ┌─────────────▼──────────────┐
                         │  EUREKA SERVER (8761)     │
                         │  Service Registry & Info   │
                         │  - Service Discovery       │
                         │  - Health Checks           │
                         └────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│                    SUPPORTING SERVICES                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  Log Aggregator (8085)      | Monitoring                       │
│  - Centralized Logging       | - Actuator Endpoints            │
│  - Log Querying by Service   | - Prometheus Metrics            │
│  - H2 DB for Log Storage     | - Grafana Dashboards            │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

## 🔄 Transaction Flow (Saga Pattern)

```
User Checkout
      │
      ▼
┌──────────────────────────────┐
│  Create Order                │
│  (Order Service)             │
│  Status: PENDING             │
└──────────────────────────────┘
      │
      ▼ SUCCESS
┌──────────────────────────────┐
│  Initiate Payment            │
│  (Payment Service)           │
│  Status: PENDING             │
└──────────────────────────────┘
      │
      ├─────────────────┬─────────────────┐
      │                 │                 │
   SUCCESS            FAIL              TIMEOUT
      │                 │                 │
      ▼                 ▼                 ▼
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│Process       │  │Compensate:   │  │Compensate:   │
│Payment       │  │1.Refund      │  │1.Refund      │
│(90% success) │  │2.Cancel      │  │2.Cancel      │
└──────────────┘  │  Order       │  │  Order       │
      │           └──────────────┘  └──────────────┘
      │
   ┌──┴──┬──────────────┐
   │     │              │
SUCCESS FAIL          TIMEOUT
   │     │              │
   ▼     ▼              ▼
┌─────┐┌────┐        ┌─────┐
│PAID ││FAIL│        │FAIL │
└─────┘└────┘        └─────┘
```

## 📋 Service Details

### Frontend (React)
- **Port**: 3000
- **Technology**: React 19, TypeScript, React Router
- **Features**:
  - Product listing with grid layout
  - Cart management with localStorage
  - Checkout with order creation
  - Real-time status updates

### Eureka Server (Service Registry)
- **Port**: 8761
- **Dashboard**: http://localhost:8761
- **Features**:
  - Automatic service registration
  - Health checks
  - Service discovery

### Product Service
- **Port**: 8081
- **Database**: H2 (jdbc:h2:mem:productdb)
- **Endpoints**: CRUD operations, inventory validation
- **Features**: 8 pre-loaded sample products

### Order Service
- **Port**: 8082
- **Database**: H2 (jdbc:h2:mem:orderdb)
- **Endpoints**: Create, list, update orders
- **Features**: Feign client for Product Service validation

### Payment Service
- **Port**: 8083
- **Database**: H2 (jdbc:h2:mem:paymentdb)
- **Endpoints**: Initiate, process, refund payments
- **Features**: 90% success rate simulation

### Transaction Orchestrator
- **Port**: 8084
- **Database**: H2 (jdbc:h2:mem:orchestratordb)
- **Pattern**: Saga for distributed transactions
- **Features**: Compensation logic, error handling

### Log Aggregator
- **Port**: 8085
- **Database**: H2 (jdbc:h2:mem:logdb)
- **Endpoints**: Query logs by service/level
- **Features**: Centralized logging

### API Gateway
- **Port**: 8080
- **Technology**: Spring Cloud Gateway
- **Features**: Route aggregation, circuit breaker, CORS

## 🎓 Learning Objectives

This project demonstrates:

✅ **Microservices Architecture**
- Independent, loosely-coupled services
- Service-oriented design patterns
- Domain-driven design principles

✅ **Cloud-Native Patterns**
- Service Discovery (Eureka)
- API Gateway (Spring Cloud Gateway)
- Circuit Breaker (Resilience4j)
- Saga Pattern (Distributed Transactions)
- CQRS concepts (separate read/write)

✅ **Communication Patterns**
- REST APIs with Spring Boot
- Feign clients for service-to-service
- HTTP/JSON protocol

✅ **Data Management**
- Multiple databases (polyglot persistence)
- H2 for development/testing
- Transaction management across services

✅ **Resilience & Monitoring**
- Circuit breaker for fault tolerance
- Actuator for metrics
- Centralized logging
- Error handling & compensation

✅ **Frontend Development**
- React with TypeScript
- Component-based architecture
- State management with hooks
- localStorage for persistence

## 📚 Documentation

| Document | Purpose |
|----------|---------|
| [QUICK_START.md](QUICK_START.md) | Get running in 5 minutes |
| [IMPLEMENTATION_GUIDE.md](IMPLEMENTATION_GUIDE.md) | Detailed technical documentation |
| This README | Project overview |

## 🛠️ Tech Stack

**Frontend:**
- React 19.2.0
- TypeScript 5.x
- React Router 6.x
- Axios (HTTP client)

**Backend:**
- Spring Boot 2.7.5
- Spring Cloud 2021.0.4
- Spring Cloud Gateway
- Spring Cloud Netflix Eureka
- Spring Data JPA
- H2 Database
- Resilience4j
- OpenFeign (REST client)

**Tools:**
- Maven 3.6+ (Build)
- Node.js 18+ (Frontend)
- npm 9+ (Package manager)

## 🔐 Security Considerations

Current implementation focuses on architecture patterns. For production, add:
- Spring Security with OAuth2/JWT
- HTTPS/TLS
- API rate limiting
- Request validation
- SQL injection prevention (parameterized queries already used)
- CORS configuration hardening

## 🐳 Docker Deployment

Docker Compose configuration included for containerized deployment:

```bash
docker-compose up
```

Or manually build:
```bash
mvn clean package
docker build -t shopping-cart-app .
docker run -p 3000:3000 shopping-cart-app
```

## 📊 Database Schemas

Each service has its own database:

**Product Service:**
- `products` table with inventory

**Order Service:**
- `orders` table
- `order_items` embedded collection

**Payment Service:**
- `payments` table with status tracking

**Transaction Orchestrator:**
- `sagas` table for saga state management

**Log Aggregator:**
- `logs` table for centralized logging

## 🧪 Testing

### Manual Testing
```bash
# List products
curl http://localhost:8080/api/products

# Create product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","description":"Test","price":99.99,"quantity":5}'

# Create order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"cust123","totalPrice":99.99,"items":[{"productId":1,"quantity":1,"price":99.99}]}'

# Execute saga
curl -X POST "http://localhost:8080/api/orchestrator/saga/execute?orderId=1&amount=99.99&paymentMethod=CREDIT_CARD"
```

### Test Coverage
- Unit tests for services
- Integration tests for APIs
- Load testing with Apache JMeter

## 📈 Future Enhancements

- [ ] Async messaging with RabbitMQ/Kafka
- [ ] Distributed tracing with Sleuth + Zipkin
- [ ] ELK Stack for logging
- [ ] Kubernetes deployment
- [ ] GraphQL API option
- [ ] WebSocket for real-time updates
- [ ] Authentication & Authorization
- [ ] Advanced caching strategies
- [ ] Performance optimization
- [ ] Machine learning recommendations

## 🤝 Contributing

This is an educational project. Feel free to:
- Fork and modify
- Add new features
- Improve documentation
- Share feedback

## 📄 License

MIT License - See LICENSE file for details

## 🆘 Troubleshooting

See [QUICK_START.md](QUICK_START.md) for common issues and solutions.

## 📞 Support

- **Documentation**: See README files
- **Code**: Well-commented code throughout
- **Issues**: Check Troubleshooting section
- **Architecture**: Diagrams in IMPLEMENTATION_GUIDE.md

---

**Ready to start?** → Read [QUICK_START.md](QUICK_START.md)

**Want details?** → Read [IMPLEMENTATION_GUIDE.md](IMPLEMENTATION_GUIDE.md)


