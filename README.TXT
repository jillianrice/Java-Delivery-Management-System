Project Title: Delivery Fleet Manager

Purpose:
- Simple Java program to manage a fleet of delivery vehicles.
- Tracks vehicles, assigns deliveries, handles special cases (like traffic jams).

Files:
1. CargoVan.java - Class for cargo van type delivery vehicle.
2. DeliveryVehicle.java - Base class for all delivery vehicles.
3. DeliveryManager.java - Handles adding vehicles, assigning deliveries, and status updates.
4. Operational.java - Interface with operational methods vehicles must implement.
5. TrafficJamException.java - Custom exception when a vehicle is stuck in traffic.
6. Main.java - Entry point, runs the program, sets up vehicles and deliveries.

How it works:
- Main creates some delivery vehicles.
- DeliveryManager stores and manages them.
- Operations like 'drive', 'deliver' come from Operational interface.
- Traffic jams throw TrafficJamException.

How to run:
- Compile all .java files.
- Either use the existing Main.java or make your own.
- Edit CargoVan details in Main to set specifics.

Date:
April 2025
