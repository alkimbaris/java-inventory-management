#Inventory Stock Management System
Project Overview
This is a robust, Java-based console application designed to manage product inventory, track stock movements, and generate analytical reports. The system emphasizes Object-Oriented Programming (OOP) principles, data persistence, and user input validation to ensure a crash-free experience.

Group Members

Alkım Barış

Key Features
Dynamic Inventory Management: Add, search, and list products with real-time updates.

Automated Data Persistence (Bonus): Automatically saves and loads data using File I/O through FileManager.

Robust Error Handling: Implemented try-catch blocks globally to prevent crashes from invalid numeric or format inputs.

Data Validation: Strict Encapsulation rules prevent negative values for prices, quantities, and thresholds.

Stock Tracking: Records transactions (Stock In/Out) and updates balances accordingly.

Advanced Sorting:  Sorting functionality to organize products by Name or Price.

Detailed Reporting: Generates inventory summaries and low-stock alerts based on user-defined thresholds.

Technical Specifications & OOP Usage
Encapsulation: All fields are private with public getters and setters containing logic-based validation.

Overloaded Constructors: Implemented in the Product class to allow flexible object initialization.

Collections Framework: - ArrayList: Used for dynamic management of Products, Transactions, and Categories.

Arrays: Used for static data such as fixed category definitions.

Input Management: Handled via Scanner with buffer clearing to maintain menu stability.

File Structure
Main.java: The core menu-driven interface with exception handling.

Product.java: The data model for inventory items.

Inventory.java: Handles the business logic and collection management.

Category.java: Manages categorization using arrays and sub-lists.

Transaction.java: Tracks history of stock changes.

FileManager.java: Handles .txt file operations for data durability.

Report.java: Logic for summary calculations and filtering.

How to Run
Open the project in any Java IDE (IntelliJ, Eclipse, or VS Code).

Compile and run Main.java.

Use the console menu (1-9) to navigate.

Note: Select Option 7 ("Save and Exit") to ensure your data is written to the local storage file.