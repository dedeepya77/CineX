# 🎬 CineX – Premium Movie Booking System

CineX is a **console-based movie booking and entertainment management system** built using Core Java. It provides a complete cinema experience through an interactive terminal interface, allowing users to browse movies, book tickets, select seats, order food, apply coupons, make payments, and track bookings.

Designed with a modular architecture, CineX demonstrates practical implementation of Object-Oriented Programming principles, Java Collections, Date-Time APIs, and service-layer design in a real-world scenario.

---

## ✨ Features

### 👤 User Management
- User registration and authentication
- Profile management
- Login/logout functionality
- Loyalty points and spending tracker

### 🎥 Movie Booking
- Browse movie catalogue with ratings and details
- Multiple multiplex support (PVR, AMB, MovieMax)
- Show scheduling and availability checks
- Interactive seat selection
- Real-time booking status tracking

### 🍿 Food Ordering
- Pre-book snacks and beverages
- Cart management
- Food discounts and billing integration

### 🎟️ Coupons & Loyalty
- Movie and food coupons
- Percentage and fixed discounts
- Coupon validation and expiry handling
- Loyalty points redemption

### 💳 Billing & Payments
- GST-inclusive bill generation
- Credit Card, Debit Card, UPI, and Net Banking support
- Transaction recording and spending history

### ⏳ Real-Time Features
- Countdown timer for upcoming shows
- Time-based booking validation
- Live booking status updates

### 🎨 Console Experience
- ANSI color-coded UI
- Splash screen and loading animations
- Emoji-enhanced menus
- Real-time clock display

---

## 🛠️ Tech Stack

- **Language:** Java
- **Architecture:** Console-Based Application
- **Collections:** ArrayList, List
- **Persistence:** In-memory/data-driven structures
- **Date & Time:** Java Time API
- **Libraries:** None (Pure Core Java)

---

## 🧠 OOP Concepts Demonstrated

- **Encapsulation** – Models use private fields with getters/setters.
- **Inheritance** – `AMB`, `PVR`, and `MovieMax` extend `Multiplex`.
- **Abstraction** – `Multiplex` is implemented as an abstract class.
- **Polymorphism** – Multiplex implementations provide customized behavior.
- **Method Overriding** – `setupScreens()` overridden by each multiplex.
- **Composition** – Users, bookings, screens, bills, and coupons are composed of related objects.
- **Enums** – Booking statuses and coupon types.
- **Service-Oriented Design** – Authentication, billing, payment, validation, and countdown services.

---

## 📁 Project Structure

```text
CineX/
├── Main.java
├── data/
├── model/
├── multiplex/
├── service/
├── ui/
└── utils/
```

## 🚀 Sample Flow

Register/Login → Browse Movies → Select Multiplex & Showtime → Choose Seats → Add Food → Apply Coupons → Complete Payment → Generate Bill → View Booking History

---

## 🔮 Future Improvements

- File/database persistence for users and bookings
- QR-code based e-ticket generation
- Email/SMS notifications
- Admin dashboard and analytics
- GUI or web-based version
- Unit testing with JUnit
- Online payment gateway integration

---

⭐ If you found this project interesting, consider starring the repository!
