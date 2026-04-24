# 🚗 Quantum Car Factory

A simple car factory simulation with different engine types, built with Java.

---

## ✨ Features

- **3 Engine Types**: Gasoline, Electric, and Hybrid
- **Factory Pattern**: Easy car creation and engine replacement
- **Smart Hybrid Engine**: Automatically switches between electric (≤50 km/h) and gasoline (>50 km/h) for cost optimization
- **Speed Control**: Accelerate (20 km/h increments) up to 200 km/h, brake, start, and stop

---

## 🏗️ Project Structure

```
Fawry/
├── Car.java              # Car class with speed control
├── CarFactory.java       # Factory for creating cars with different engines
├── Main.java             # Demo and test cases
├── Engines/
│   ├── IEngine.java      # Engine interface
│   ├── GasolineEngine.java   # Gas-powered engine
│   ├── ElectronicEngine.java # Electric engine
│   └── MixedHybridEngine.java # Hybrid (gas + electric)
└── README.md
```

---

## 🚀 Quick Start

### Compile
```bash
javac Main.java Car.java CarFactory.java Engines/*.java
```

### Run
```bash
java Main
```

---

## 🎯 Usage Examples

### Create a Car
```java
CarFactory factory = new CarFactory();

// Create cars with different engines
Car gasCar = factory.createCar("gas");
Car electricCar = factory.createCar("electric");
Car hybridCar = factory.createCar("hybrid");
```

### Replace an Engine
```java
factory.replaceEngine(gasCar, "hybrid");
```

### Car Operations
```java
car.start();      // Start the engine at 0 km/h
car.accelerate(); // Increase speed by 20 km/h (max 200 km/h)
car.brake();      // Decrease speed by 20 km/h
car.stop();       // Stop the engine (must be at 0 km/h)
```

---

## 🏎️ Engine Types

| Engine | Description | Best For |
|--------|-------------|----------|
| ⛽ Gasoline | Traditional gas engine | High speeds, long distances |
| ⚡ Electric | Battery-powered engine | City driving, eco-friendly |
| 🔄 Hybrid | Smart switching engine | Cost optimization, versatility |

---

## 🧪 Test Coverage

The `Main.java` includes comprehensive tests for:
- ✅ All car types (Gas, Electric, Hybrid)
- ✅ Hybrid engine switching (electric ↔ gasoline)
- ✅ Maximum speed limit (200 km/h)
- ✅ Engine replacement
- ✅ Error handling (accelerate without starting, stop at speed, etc.)
- ✅ Unknown engine type handling

---

## 📝 Notes

- Simple and clean design
- Easy to extend with new engine types
- No external dependencies required

---

**Built with ❤️ using Java**