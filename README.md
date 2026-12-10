# TripTrack | Android Travel Management Application

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)

## Overview

TripTrack is a native Android application designed to simplify travel planning and itinerary management. Users can organize vacations, manage associated excursions, schedule alerts, and generate travel reports through a centralized mobile interface.

The application was developed using Java and Android Studio, with an emphasis on object-oriented programming, persistent data storage, modular architecture, and data integrity.

[Visit the TripTrack Website and Download the Application](https://shawn-sanchez96.github.io/triptrack/)

## Application Screenshots

### Application Interface

<p align="center">
  <img src="screenshots/home.jpeg" width="30%" alt="TripTrack Home Screen">
  <img src="screenshots/vacation-search.png" width="30%" alt="Vacation Search">
  <img src="screenshots/vacation-details.png" width="30%" alt="Vacation Details">
</p>

<p align="center">
  <b>Home Screen | Vacation Search | Vacation Details</b>
</p>

### Travel Management and Reporting

<p align="center">
  <img src="screenshots/add-vacation.png" width="30%" alt="Create Vacation">
  <img src="screenshots/add-excursion.png" width="30%" alt="Create Excursion">
  <img src="screenshots/excursion-report.png" width="30%" alt="Excursion Summary Report">
</p>

<p align="center">
  <b>Create Vacation | Create Excursion | Dynamic Reporting</b>
</p>

### Alerts, Sharing and Data Integrity

<p align="center">
  <img src="screenshots/vacation-alerts.png" width="30%" alt="Vacation Alerts">
  <img src="screenshots/vacation-sharing.png" width="30%" alt="Native Android Sharing">
  <img src="screenshots/deletion-validation.png" width="30%" alt="Deletion Validation">
</p>

<p align="center">
  <b>Scheduled Alerts | Native Sharing | Deletion Validation</b>
</p>

## Key Features

- **Vacation Management:** Create, view, update, delete, and search vacation records.
- **Excursion Management:** Organize multiple excursions associated with individual vacations.
- **Date Validation:** Validate vacation dates and ensure excursions occur within their associated vacation's date range.
- **Automated Alerts:** Schedule notifications for important travel dates.
- **Report Generation:** Generate vacation and excursion summary reports.
- **Persistent Storage:** Store and retrieve travel information locally using Room and SQLite.
- **Information Sharing:** Share vacation details through Android's native sharing functionality.
- **User Interface:** Navigate through dedicated screens with a travel-inspired visual design.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application logic and object-oriented development |
| Android SDK | Native mobile application development |
| Room | Database abstraction and persistence |
| SQLite | Relational database storage |
| XML | User interface layouts and resources |
| Gradle | Build automation and dependency management |
| JUnit | Unit testing |
| Android Studio | Integrated development environment |
| Git | Version control |

## Software Architecture

TripTrack uses a layered application architecture that separates user interface components, application logic, and database operations.

```text
Presentation Layer
    Activities and Adapters
            |
Application Logic
    Validation, Alerts and Reports
            |
Repository Layer
    VacationRepository
            |
Data Access Layer
    VacationDAO and ExcursionDAO
            |
Persistence Layer
    Room Database / SQLite
```

This separation of responsibilities promotes maintainability, modularity, and testability.

## Database Design

The application implements a relational database using Room and SQLite.

```text
Vacation (1) -------- (Many) Excursion
```

Each vacation can contain multiple associated excursions, allowing users to organize detailed travel itineraries while maintaining structured relationships between records.

Database operations are managed through dedicated Data Access Objects (DAOs) and a repository layer.

## Software Engineering Concepts

The development of TripTrack demonstrates practical application of:

- Object-oriented programming
- Encapsulation, inheritance, and polymorphism
- Repository design pattern
- Separation of concerns
- Relational database design
- CRUD operations
- Input validation
- Event-driven programming
- Modular application architecture
- Unit and instrumentation testing
- Version control

### Object-Oriented Report Generation

The reporting system uses a shared parent class and specialized report implementations.

```text
TravelReport
    |
    |-- VacationSummaryReport
    |
    |-- ExcursionSummaryReport
```

This structure demonstrates inheritance and polymorphism while supporting reusable and extensible report-generation functionality.

## Project Structure

```text
app/
└── src/
    ├── main/
    │   ├── java/com/shawn/vacationscheduler/
    │   │   ├── adapter/
    │   │   ├── dao/
    │   │   ├── database/
    │   │   ├── entities/
    │   │   ├── reports/
    │   │   └── repository/
    │   ├── res/
    │   └── AndroidManifest.xml
    ├── test/
    └── androidTest/
```

## Testing and Validation

The project includes unit and Android instrumentation tests.

Application validation logic is designed to maintain data integrity by enforcing valid travel dates and relationships between vacations and excursions.

## Getting Started

### Prerequisites

- Android Studio
- Compatible Java Development Kit
- Android SDK
- Android emulator or physical Android device

### Installation

1. Clone the repository:

```bash
git clone https://github.com/shawn-sanchez96/triptrack-android.git
```

2. Open the project in Android Studio.
3. Allow Gradle to synchronize dependencies.
4. Select an Android emulator or connected physical device.
5. Build and run the application.

## Future Enhancements

- Cloud-based data synchronization
- User authentication
- Interactive maps and destination integration
- Travel expense tracking
- Intelligent itinerary recommendations
- Expanded automated test coverage

## Author

**Shawn Sanchez**

Software Engineering | Java | Python | SQL | Application Development

[GitHub Profile](https://github.com/shawn-sanchez96)
