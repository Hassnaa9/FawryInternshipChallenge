# Quantum Car Factory

A Java-based car simulation system.

## Features

### 1. Car Creation with Multiple Engine Types
Create cars with three different engine configurations:
- **Gasoline Engine**: Traditional fuel-based engine
- **Electronic Engine**: Electric-powered engine
- **Hybrid Engine**: mixed engine that switches between electric and gasoline based on speed

![Car Creation Feature](assets/image.png)

### 2. Car Control Operations
- **Start Car**: Initialize the car and set initial speed to 0
- **Stop Car**: Safely stop the car (requires speed to be 0 first)
- **Accelerate**: Increase speed by 20 km/h (maximum 200 km/h)
- **Brake**: Decrease speed by 20 km/h (minimum 0 km/h)

![Car Control Operations](assets/image-1.png)
### 3. Dynamic Engine Replacement
Replace the car's engine while maintaining the car's state. The new engine takes over at the current speed.

![Engine Replacement Feature](assets/image-2.png)

### 4. Real-time Engine Information
Get detailed information about the current engine type and status. For hybrid cars, see which engine is currently active.

![Engine Information Display](assets/image-3.png)

### 5. Hybrid Engine Intelligence
The hybrid engine automatically switches between electric and gasoline modes:
- Uses electric engine for speeds below 50 km/h
- Switches to gasoline engine for speeds 50 km/h and above
- Seamlessly transitions between modes during acceleration/deceleration

![Hybrid Engine Switching](assets/image-5.png)

