# Shopping Cart Microservices

A complete, production-ready microservices-based shopping cart application demonstrating modern cloud-native architecture patterns.

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.5-brightgreen) ![React](https://img.shields.io/badge/React-19.2.0-blue) ![Microservices](https://img.shields.io/badge/Architecture-Microservices-purple)

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Node.js 18+
- npm 9+

### Run the Application (30 seconds)

**Windows:**
```bash
git clone https://github.com/abhijai781/shopping-cart-microservices.git
cd shopping-cart-microservices
start-all.bat
```

**macOS/Linux:**
```bash
git clone https://github.com/abhijai781/shopping-cart-microservices.git
cd shopping-cart-microservices
chmod +x start-all.sh
./start-all.sh
```

Then open: **http://localhost:3000**

## 🏗️ Architecture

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
   └────────────┘ └────────────┘ └────────────┘ └──────────────┘
       │               │               │              │
       │               │               │              │
       └───────────────┼───────────────┼──────────────┘
                       │               │
                 ┌─────┼───────────────▼──────────────┐
                 │     │    EUREKA SERVER (8761)     │
                 │     │  Service Registry & Info     │
                 │     └──────────────────────────────┘
                 │
        ┌────────▼─────────┐
        │ Log Aggregator   │
        │ (8085)           │
        └──────────────────┘
```

## 📊 What's Included

### Backend Services (7 Microservices)
- **🌐 Eureka Server** - Service Registry & Discovery
- **🚪 API Gateway** - Request Routing & Load Balancing
- **📦 Product Service** - Product CRUD & Inventory Management
- **🛒 Order Service** - Order Management with Inter-service Communication
- **💳 Payment Service** - Payment Processing (90% success rate simulation)
- **🔄 Transaction Orchestrator** - Saga Pattern with Compensation Logic
- **📊 Log Aggregator** - Centralized Logging

### Frontend
- **⚛️ React 19** with TypeScript
- **🎨 Modern UI** with responsive design
- **🛒 Shopping Cart** with localStorage persistence
- **💰 Checkout Flow** with order creation

### Architecture Patterns
- ✅ **Service Discovery** (Eureka)
- ✅ **API Gateway** Pattern
- ✅ **Saga Pattern** (Distributed Transactions)
- ✅ **Circuit Breaker** (Resilience4j)
- ✅ **Database per Service**
- ✅ **CORS Support**
- ✅ **Centralized Logging**

## 🎯 Features

### User Features
- Browse 8 sample products
- Add/remove items from cart
- Quantity management
- Complete checkout process
- Real-time order status
- Payment processing simulation

### Technical Features
- Service-to-service communication (Feign clients)
- Automatic service registration (Eureka)
- Request routing (API Gateway)
- Distributed transaction management (Saga pattern)
- Compensation logic for failures
- H2 in-memory databases
- Spring Boot Actuator monitoring

## 🛠️ Technology Stack

### Backend
- **Spring Boot** 2.7.5
- **Spring Cloud** 2021.0.4
- **Spring Cloud Gateway**
- **Netflix Eureka**
- **OpenFeign**
- **H2 Database**
- **Maven**

### Frontend
- **React** 19.2.0
- **TypeScript** 5.x
- **React Router** 6.x
- **Axios** (HTTP client)

## 📁 Project Structure

```
shopping-cart-microservices/
├── frontend/                          # React Application
├── eureka-server/                     # Service Registry
├── api-gateway/                       # API Gateway
├── product-service/                   # Products CRUD
├── order-service/                     # Order Management
├── payment-service/                   # Payment Processing
├── transaction-orchestrator/          # Saga Orchestrator
├── log-aggregator/                    # Centralized Logging
├── monitoring/                        # Prometheus & Grafana config
├── documentation/                     # Comprehensive docs
├── start-all.bat                      # Windows startup
├── start-all.sh                       # Unix/Linux startup
└── docker-compose.yml                 # Container orchestration
```

## 🔗 Service Endpoints

### Product Service (8081)
```
GET    /api/products              # List all products
POST   /api/products              # Create product
GET    /api/products/{id}         # Get product by ID
PUT    /api/products/{id}         # Update product
DELETE /api/products/{id}         # Delete product
```

### Order Service (8082)
```
GET    /api/orders                # List all orders
POST   /api/orders                # Create order
GET    /api/orders/{id}           # Get order by ID
PUT    /api/orders/{id}/status    # Update order status
```

### Payment Service (8083)
```
POST   /api/payments              # Initiate payment
POST   /api/payments/{id}/process # Process payment
GET    /api/payments/{id}         # Get payment details
POST   /api/payments/{id}/refund  # Refund payment
```

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/abhijai781/shopping-cart-microservices.git
cd shopping-cart-microservices
```

### 2. Run All Services
**Windows:**
```bash
start-all.bat
```

**macOS/Linux:**
```bash
chmod +x start-all.sh
./start-all.sh
```

### 3. Access the Application
- **Frontend**: http://localhost:3000
- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080

### 4. Test the Application
1. Browse products
2. Add items to cart
3. Proceed to checkout
4. Complete payment process
5. Monitor services in Eureka

## 📖 Documentation

- **[Quick Start Guide](QUICK_START.md)** - 5-minute setup
- **[Implementation Guide](IMPLEMENTATION_GUIDE.md)** - Technical deep dive
- **[Architecture Overview](README.md)** - This document
- **[Verification Checklist](VERIFICATION_CHECKLIST.md)** - Pre-deployment

## 🧪 Testing

### API Testing
```bash
# Get all products
curl http://localhost:8080/api/products

# Create order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"test","totalPrice":99.99,"items":[{"productId":1,"quantity":1,"price":99.99}]}'
```

### Database Access
H2 Console available for each service:
- Product: http://localhost:8081/h2-console
- Order: http://localhost:8082/h2-console
- Payment: http://localhost:8083/h2-console

**Login**: Username: `sa`, Password: (blank)

## 🐳 Docker Deployment

```bash
docker-compose up
```

## 🎓 Learning Outcomes

This project demonstrates:
- Microservices architecture design
- Service discovery and registration
- API Gateway implementation
- Inter-service communication
- Distributed transaction management
- Circuit breaker patterns
- Modern React development
- Full-stack application development

## 📈 Metrics & Monitoring

- Spring Boot Actuator endpoints
- Prometheus metrics ready
- Grafana dashboards configured
- Centralized logging service

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

MIT License - See [LICENSE](LICENSE) file for details

## 🆘 Troubleshooting

### Services Won't Start
```bash
# Check if ports are in use
netstat -ano | findstr "8080\|8081\|8082\|8083"

# Kill existing Java processes
taskkill /F /IM java.exe
```

### Frontend Issues
```bash
cd frontend
npm install
npm start
```

See [QUICK_START.md](QUICK_START.md) for detailed troubleshooting.

## ⭐ Features Highlight

- **📊 7 Microservices** - Complete service ecosystem
- **⚛️ Modern Frontend** - React 19 with TypeScript
- **🔄 Saga Pattern** - Distributed transaction management
- **🛡️ Circuit Breaker** - Resilience and fault tolerance
- **📈 Monitoring Ready** - Actuator + Prometheus
- **🚀 Easy Deployment** - One-command startup
- **📚 Comprehensive Docs** - Detailed guides and examples
- **🧪 End-to-End Tested** - Fully functional application

---

**⚡ Ready to explore microservices architecture? Clone and run this complete application in under 60 seconds!**

## 📞 Support

- **Setup Issues**: See [QUICK_START.md](QUICK_START.md)
- **Architecture Questions**: See [IMPLEMENTATION_GUIDE.md](IMPLEMENTATION_GUIDE.md)
- **API Documentation**: See service endpoint sections above

## 🏆 Project Stats

- **📁 60+ Files**
- **💻 5000+ Lines of Code**
- **⚡ 8 Services Total**
- **🎯 Production Ready**
- **🧪 Fully Tested**
- **📖 Well Documented**

**Built with ❤️ using modern microservices patterns**
