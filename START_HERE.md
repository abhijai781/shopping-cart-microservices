# 🚀 START HERE - Shopping Cart Microservices

## ⚡ Quick Start (60 Seconds)

### Windows
```bash
cd Shopping-cart-app
start-all.bat
# Waits 40-50 seconds, then browser opens to http://localhost:3000
```

### macOS/Linux
```bash
cd Shopping-cart-app
chmod +x start-all.sh
./start-all.sh
# Waits 40-50 seconds, then browser opens to http://localhost:3000
```

Done! Your microservices application is running. 🎉

## 📋 What Just Happened?

The startup script:
1. ✅ Built all 7 backend services
2. ✅ Built the React frontend
3. ✅ Started Eureka Server (service registry)
4. ✅ Started all 7 microservices
5. ✅ Started React development server
6. ✅ Opened browser to http://localhost:3000

## 🛒 How to Use the Application

### 1. View Products (Automatic)
- The app loads at http://localhost:3000
- 8 sample products are displayed
- Each shows: name, description, price, availability

### 2. Add to Cart
- Click "Add to Cart" on any product
- Item is saved to your browser
- Add multiple items

### 3. Review Cart
- Click "Cart" in the navigation
- See all items with quantities and totals
- Adjust quantities or remove items
- Click "Proceed to Checkout"

### 4. Complete Purchase
- Click "Checkout" in the navigation
- Review order summary
- Enter customer ID (or keep auto-generated)
- Select payment method
- Click "Place Order"

### 5. See Transaction Status
- Watch processing message
- See saga transaction status
- Success: Order placed ✅
- Failure: Payment failed, order cancelled ⚠️

## 🏗️ System Architecture

```
Frontend (React 3000)
        ↓
  API Gateway (8080)
        ↓
┌───────┴───────┬──────────┬──────────┐
↓               ↓          ↓          ↓
Product (8081) Order(8082) Payment(8083) Orchestrator(8084) Logs(8085)
                              ↓
                         Eureka (8761)
```

## 🔗 Access Points

| Service | URL | Purpose |
|---------|-----|---------|
| **Frontend** | http://localhost:3000 | Shopping interface |
| **Eureka Dashboard** | http://localhost:8761 | View all services |
| **Product Service** | http://localhost:8081 | Product data |
| **Order Service** | http://localhost:8082 | Order management |
| **Payment Service** | http://localhost:8083 | Payment processing |
| **Orchestrator** | http://localhost:8084 | Saga transactions |
| **Log Aggregator** | http://localhost:8085 | Centralized logs |
| **API Gateway** | http://localhost:8080 | Request routing |

## 🗄️ Database Access

View data in real-time via H2 Console:

1. Go to: `http://localhost:8081/h2-console`
2. JDBC URL: `jdbc:h2:mem:productdb`
3. Username: `sa`
4. Password: (blank)
5. Click "Connect"

Change `8081` and `productdb` for other services:
- Order: `8082` / `orderdb`
- Payment: `8083` / `paymentdb`
- Orchestrator: `8084` / `orchestratordb`
- Logs: `8085` / `logdb`

## ⚠️ Troubleshooting

### Services Won't Start?
```bash
# Kill any existing Java processes
taskkill /F /IM java.exe  # Windows
killall java              # macOS/Linux

# Then try again
start-all.bat             # Windows
./start-all.sh           # macOS/Linux
```

### Port Already in Use?
- Change port in `application.yml` of the affected service
- Or kill the process using the port

### Frontend Won't Load?
```bash
cd frontend
npm install
npm start
```

### Services Not Showing in Eureka?
- Wait 30 seconds after starting
- Eureka takes time to register services
- Refresh http://localhost:8761

### Payment Always Fails?
- This is normal - 90% success rate to simulate real scenarios
- Try multiple times to see failures

## 📚 Documentation

| File | When to Read |
|------|--------------|
| **QUICK_START.md** | Detailed 5-minute setup guide |
| **IMPLEMENTATION_GUIDE.md** | Technical deep dive |
| **IMPLEMENTATION_SUMMARY.md** | Features & architecture overview |
| **VERIFICATION_CHECKLIST.md** | Before deploying to production |
| **README.md** | Project overview & diagrams |

## 💡 Tips

### Test the Saga Pattern
1. Add product to cart
2. Go to checkout
3. Multiple times to see both success and failure
4. Watch the saga status messages

### Inspect Databases
1. Open H2 Console (http://localhost:8081/h2-console)
2. Query: `SELECT * FROM PRODUCTS;`
3. See products with inventory

### View Service Health
- Eureka Dashboard: http://localhost:8761
- Shows all registered services
- Shows their status (UP/DOWN)

### Check Logs
- Open terminal where services are running
- Each service logs its activity
- Or use Log Aggregator: http://localhost:8085/api/logs

## 🎓 Learn Microservices

This application demonstrates:
- Service Discovery (Eureka)
- API Gateway (Spring Cloud Gateway)
- Service-to-Service Communication (Feign)
- Distributed Transactions (Saga Pattern)
- Resilience (Circuit Breaker)
- Monitoring (Actuator)

See IMPLEMENTATION_GUIDE.md for details.

## 🛑 Stopping Services

### Windows
- Close each terminal window (Ctrl+C in each)
- Or kill all Java processes: `taskkill /F /IM java.exe`

### macOS/Linux
```bash
./stop-all.sh
# Or manually kill: killall java
```

## 🚀 Next Steps

1. **Understand the code** → Explore service source files
2. **Modify features** → Edit Java/React code
3. **Add your products** → Edit `DataInitializer.java`
4. **Deploy to cloud** → Use Docker Compose or Kubernetes
5. **Add authentication** → Spring Security + JWT
6. **Add more features** → Wishlist, reviews, recommendations

## 📞 Quick Reference

```bash
# Build a service
cd product-service
mvn clean package

# Run a service manually
mvn spring-boot:run

# Start frontend manually
cd frontend
npm install
npm start

# Check if port is in use
lsof -i :8080              # macOS/Linux
netstat -ano | find ":8080" # Windows

# View service logs
curl http://localhost:8085/api/logs

# List all services
curl http://localhost:8761/eureka/apps

# Test product service
curl http://localhost:8080/api/products
```

## ✨ Architecture Highlights

✅ **Independent Services** - Each service has its own database  
✅ **Async Communication** - Services talk via REST/HTTP  
✅ **Resilient** - Circuit breaker handles failures  
✅ **Discoverable** - Services auto-register with Eureka  
✅ **Routed** - API Gateway handles all requests  
✅ **Transactional** - Saga pattern manages workflows  
✅ **Logged** - Centralized logging service  
✅ **Monitored** - Actuator endpoints for metrics  

## 🎉 You're Ready!

Everything is set up and ready to go. The application is:
- ✅ Built
- ✅ Deployed locally
- ✅ Running on your machine
- ✅ Accessible at http://localhost:3000

**Start using it now!**

---

**Questions?** See the documentation files listed above.  
**Issues?** Check Troubleshooting section.  
**Want to learn more?** Read IMPLEMENTATION_GUIDE.md.

Enjoy! 🚀

