# Spring Boot API Gateway Demo

A simple demonstration of Spring Cloud Gateway with two microservices: **User Service** and **Order Service**.

## 📋 Architecture Overview

```
Client Request
     ↓
API Gateway (Port 8050)
     ↓
     ├─→ User Service (Port 8051)
     └─→ Order Service (Port 8052)
```

The API Gateway routes requests to the appropriate microservice based on the URL path:
- `/users/**` → User Service
- `/orders/**` → Order Service

## 🛠️ Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **Git** (optional)

## 📁 Project Structure

```
apiGatewayDemo/
├── api-gateway/          # API Gateway service
├── user-service/         # User microservice
├── order-service/        # Order microservice
└── README.md            # This file
```

## 🚀 How to Start the Services

You need to start all three services in **separate terminal windows**.

### Step 1: Start User Service

Open a terminal and navigate to the user-service directory:

```powershell
cd user-service
mvn spring-boot:run
```

Wait until you see: `Started UserServiceApplication`

### Step 2: Start Order Service

Open a **new terminal** and navigate to the order-service directory:

```powershell
cd order-service
mvn spring-boot:run
```

Wait until you see: `Started OrderServiceApplication`

### Step 3: Start API Gateway

Open a **third terminal** and navigate to the api-gateway directory:

```powershell
cd api-gateway
mvn spring-boot:run
```

Wait until you see: `Started ApiGatewayApplication`

## ✅ Verify the Services

### 1. Check Service Health

**User Service (Direct Access):**
```powershell
curl http://localhost:8051/users/health
```
Expected: `User Service is running!`

**Order Service (Direct Access):**
```powershell
curl http://localhost:8052/orders/health
```
Expected: `Order Service is running!`

### 2. Test API Gateway Routing

**Get All Users (via Gateway):**
```powershell
curl http://localhost:8050/users
```

**Get All Orders (via Gateway):**
```powershell
curl http://localhost:8050/orders
```

### 3. Test Individual Endpoints

#### User Service Endpoints

**Get all users:**
```powershell
# Direct access
curl http://localhost:8051/users

# Via API Gateway
curl http://localhost:8050/users
```

**Get user by ID:**
```powershell
# Direct access
curl http://localhost:8051/users/1

# Via API Gateway
curl http://localhost:8050/users/1
```

**Create a new user:**
```powershell
# Via API Gateway
curl -X POST http://localhost:8050/users -H "Content-Type: application/json" -d "{\"name\":\"Alice Brown\",\"email\":\"alice@example.com\"}"
```

#### Order Service Endpoints

**Get all orders:**
```powershell
# Direct access
curl http://localhost:8052/orders

# Via API Gateway
curl http://localhost:8050/orders
```

**Get order by ID:**
```powershell
# Direct access
curl http://localhost:8052/orders/1

# Via API Gateway
curl http://localhost:8050/orders/1
```

**Create a new order:**
```powershell
# Via API Gateway
curl -X POST http://localhost:8050/orders -H "Content-Type: application/json" -d "{\"userId\":1,\"product\":\"Monitor\",\"amount\":299.99}"
```

## 🌐 Using Browser (Alternative to curl)

You can also test GET endpoints directly in your browser:

- **All Users via Gateway:** http://localhost:8050/users
- **User by ID via Gateway:** http://localhost:8050/users/1
- **All Orders via Gateway:** http://localhost:8050/orders
- **Order by ID via Gateway:** http://localhost:8050/orders/1

## 📊 Understanding API Gateway

The API Gateway acts as a **single entry point** for all client requests. Here's what it does:

1. **Routing:** Directs requests to the correct microservice based on URL patterns
2. **Load Balancing:** Can distribute requests across multiple instances (not shown in this demo)
3. **Security:** Can add authentication/authorization (not implemented in this simple demo)
4. **Monitoring:** Provides a central point for logging and monitoring

### How Routing Works

The gateway configuration in `api-gateway/src/main/resources/application.yml` defines:

```yaml
routes:
  - id: user-service
    uri: http://localhost:8051
    predicates:
      - Path=/users/**
```

This means: "Any request to `/users/**` should be forwarded to `http://localhost:8051`"

## 🎯 Key Concepts Demonstrated

1. **Microservices Architecture:** Separate services for different business domains
2. **API Gateway Pattern:** Single entry point for client requests
3. **Service Independence:** Each service runs on its own port and can be deployed independently
4. **RESTful APIs:** Standard HTTP methods (GET, POST) for CRUD operations
5. **In-Memory Storage:** Simple data storage for demonstration (no database required)

## 🛑 Stopping the Services

Press `Ctrl+C` in each terminal window to stop the services.

## 📝 Sample Data

### Users (Pre-loaded)
- ID: 1, Name: John Doe, Email: john@example.com
- ID: 2, Name: Jane Smith, Email: jane@example.com
- ID: 3, Name: Bob Johnson, Email: bob@example.com

### Orders (Pre-loaded)
- ID: 1, UserID: 1, Product: Laptop, Amount: $999.99
- ID: 2, UserID: 2, Product: Mouse, Amount: $29.99
- ID: 3, UserID: 1, Product: Keyboard, Amount: $79.99

## 🔧 Troubleshooting

**Port already in use:**
- Make sure no other applications are using ports 8050, 8051, or 8052
- You can change ports in each service's `application.yml` file

**Service not starting:**
- Ensure Java 17+ is installed: `java -version`
- Ensure Maven is installed: `mvn -version`
- Check for errors in the terminal output

**Gateway not routing:**
- Make sure User and Order services are running before starting the Gateway
- Check the Gateway logs for routing information

## 📚 Next Steps

To extend this demo, you could:
- Add a database (H2, PostgreSQL, etc.)
- Implement service discovery with Eureka
- Add authentication/authorization
- Implement circuit breakers with Resilience4j
- Add distributed tracing with Zipkin
- Containerize with Docker

---

**Happy Learning! 🎉**
