# 💰 Budget Tracker

A personal finance management application built with Java that helps users track income, manage expenses, and achieve savings goals through intelligent monthly budgeting.

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

Budget Tracker is a console-based financial management tool designed to help individuals take control of their personal finances. The application provides a comprehensive system for tracking income sources, managing recurring expenses, and working toward savings goals with automatic monthly calculations and carry-over balances.

### Why This Project?

This project was developed as a learning exercise to strengthen Java programming skills while solving a real-world problem. It demonstrates proficiency in:
- Object-oriented programming principles
- File I/O and data persistence
- User authentication and data security
- Application architecture and design patterns

## ✨ Features

### Core Functionality
- **User Authentication**: Secure login system with multi-user support
- **Income Tracking**: Record income from multiple sources (salary, freelance, etc.)
- **Expense Management**: Track recurring expenses with customizable durations
- **Savings Goals**: Set financial goals with automatic monthly allocation calculations
- **Monthly Advancement**: Simulate month-to-month budget progression with automatic deductions
- **Budget Analysis**: Comprehensive monthly breakdown showing income, expenses, and projected balance

### Smart Features
- **Carry-Over Balance**: Automatically carries remaining funds to the next month
- **Goal Progress Tracking**: Visual progress indicators for savings goals
- **Flexible Duration**: Different timeframes for expenses and goals
- **Priority Processing**: Expenses are processed before savings to ensure critical payments
- **Goal Extension**: Automatically extends goal duration if insufficient funds are available

### Data Management
- **Persistent Storage**: User data saved securely to disk using Java serialization
- **Cross-Platform**: Automatically detects OS and stores data in appropriate system directories
  - Windows: `%LOCALAPPDATA%\MonetizeTracker`
  - macOS: `~/Library/Application Support/MonetizeTracker`
  - Linux: `~/.local/share/MonetizeTracker`
- **Multi-User Support**: Each user has their own budget data and authentication

## 🛠️ Technologies Used

- **Language**: Java 17+
- **Data Storage**: Java Serialization (`.dat` files)
- **Data Structures**: HashMap for efficient data retrieval
- **Design Patterns**: 
  - Model-View-Controller (MVC) architecture
  - Separation of concerns with dedicated manager classes
  - Interface-based design for recurring items

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- A terminal/command prompt
- (Optional) An IDE like VS Code, IntelliJ IDEA, or Eclipse

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/budget-tracker.git
   cd budget-tracker
   ```

2. **Compile the project**
   ```bash
   # From the project root directory
   javac -d bin src/*.java
   ```

3. **Run the application**
   ```bash
   java -cp bin BudgetApp
   ```

### Quick Start

1. **First Time Users**:
   - Enter your email when prompted
   - Create a password (will be stored for future logins)
   - Start adding your income and expenses

2. **Returning Users**:
   - Enter your registered email and password
   - Your previous data will be loaded automatically

## 📖 Usage

### Main Menu Options

```
1. Add Income       - Record income from various sources
2. Add Expense      - Add recurring monthly expenses
3. Add Saving Goal  - Set savings targets with timeframes
4. Show Monthly Breakdown - View detailed budget summary
5. Advance by 1 month - Process monthly deductions and progress
6. Show Goal Progress - Track savings goal achievements
X. Exit - Save and logout
```

### Example Workflow

```java
// 1. Add monthly income
Income Source: Salary
Amount: $3500

// 2. Add recurring expense
Expense: Rent
Monthly Amount: $1200
Duration: 12 months

// 3. Add savings goal
Goal: Emergency Fund
Total Amount: $10000
Duration: 20 months
→ System calculates: $500/month needed

// 4. View monthly breakdown
Total Income: $3500.00
Expenses: $1200.00
Goals: $500.00
Projected Remaining: $1800.00

// 5. Advance to next month
→ Expenses deducted automatically
→ Savings contributions applied
→ Remaining balance carried over
```

## 📁 Project Structure

```
budget-tracker/
├── src/
│   ├── BudgetApp.java          # Main application entry point
│   ├── BudgetManager.java      # Core budget logic and calculations
│   ├── BudgetData.java         # Data storage container
│   ├── UserManager.java        # User authentication and persistence
│   ├── User.java               # User model
│   ├── Expense.java            # Expense model
│   ├── Goal.java               # Savings goal model
│   └── RecurringItem.java      # Interface for recurring items
├── .gitignore                  # Git ignore rules (includes users.dat)
└── README.md                   # This file
```

### Key Classes

- **BudgetApp**: Main application class handling user interface and menu navigation
- **BudgetManager**: Manages all budget operations including calculations and monthly processing
- **UserManager**: Handles user authentication, data loading/saving, and cross-platform file management
- **BudgetData**: Container class storing all user's financial data using HashMaps
- **User**: Represents a user with credentials and associated budget data
- **Expense**: Models a recurring expense with duration tracking
- **Goal**: Models a savings goal with progress tracking and monthly calculations

## 🔒 Security Considerations

**Current Implementation**:
- Passwords stored in plain text (⚠️ **NOT PRODUCTION READY**)
- Data files stored locally with OS-level permissions
- `.gitignore` configured to prevent accidental commit of user data

**Future Security Enhancements**:
- Implement password hashing (bcrypt)
- Add password strength requirements
- Encrypt sensitive data files
- Add session management
- Implement two-factor authentication

## 🚧 Future Enhancements

### Planned Features
- [ ] **Database Migration**: Replace file serialization with SQLite/PostgreSQL
- [ ] **Web Interface**: Spring Boot REST API + React frontend
- [ ] **Data Visualization**: Charts and graphs for spending patterns
- [ ] **Budget Categories**: Categorize expenses for better analysis
- [ ] **Import/Export**: CSV import for bank statements
- [ ] **Recurring Income**: Support for recurring income sources
- [ ] **Budget Alerts**: Notifications for overspending or goal milestones
- [ ] **Mobile App**: React Native or Flutter implementation
- [ ] **Cloud Deployment**: AWS/Azure hosting for multi-device access

### Architecture Evolution
- [ ] Migrate to proper MVC architecture
- [ ] Implement RESTful API design
- [ ] Add comprehensive unit and integration tests
- [ ] Set up CI/CD pipeline
- [ ] Containerize with Docker
- [ ] Add logging framework (SLF4J/Logback)

## 🧪 Testing

Currently, the application uses manual testing. Future updates will include:
- JUnit test suite for core functionality
- Integration tests for user workflows
- Test coverage reporting
- Automated testing in CI/CD pipeline

## 🤝 Contributing

This is a personal learning project, but suggestions and feedback are welcome!

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Your Name**
- GitHub: [@MinHydro](https://github.com/MinHydro)
- LinkedIn: [Minh Long Hang](https://www.linkedin.com/in/MinhLongHang/)
- Email: minhlonghang.student@gmail.com

## 🙏 Acknowledgments

- Built as a learning project to master Java and software development principles
- Inspired by the need for simple, effective personal finance management
- Special thanks to the Java community for excellent documentation and resources

---

## 📊 Development Status

**Current Version**: 1.0.0 (Console Application)  
**Status**: Active Development  
**Last Updated**: October 2025

### Changelog

#### Version 1.0.0 (Current)
- ✅ Multi-user authentication system
- ✅ Income, expense, and goal tracking
- ✅ Monthly budget calculations
- ✅ Cross-platform data storage
- ✅ Interactive console interface

---

<div align="center">
  
**⭐ If you find this project helpful, please consider giving it a star!**

Made with ☕ and Java

</div>
