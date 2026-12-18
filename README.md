# aromatrack-java



\# AromaTrack (Java)



AromaTrack is a Java-based inventory and customer management (CRM) system designed for perfume businesses. It tracks fragrance stock across different bottle sizes and concentrations, and maintains customer profiles with purchase history and scent preferences.



\## Key Features



\- \*\*Fragrance Catalog \& Variants\*\*: Manage perfumes by brand, concentration (`EDT`, `EDP`, `Parfum`), and presentation size (e.g., 50ml, 100ml, 5ml/10ml).

\- \*\*Inventory Tracking\*\*: Track stock levels, minimum stock alerts, and inventory movements (entries/sales).

\- \*\*Customer Management (CRM)\*\*: Store customer contact info, preferred olfactory families (woody, citrus, sweet, fresh, etc.), birthday reminders, and purchase history.

\- \*\*Sales \& Reporting\*\*: Record sales with automatic stock deduction and generate basic summaries (top-selling fragrances, frequent buyers, monthly revenue).



\## Planned Tech Stack



\- \*\*Language\*\*: Java 21

\- \*\*Framework\*\*: Spring Boot (REST API)

\- \*\*Build Tool\*\*: Maven

\- \*\*Persistence\*\*: Spring Data JPA / Hibernate

\- \*\*Database\*\*: H2 (development/testing) / MySQL (production)

\- \*\*Testing\*\*: JUnit 5 \& Mockito



\## Project Architecture



src/

├── main/

│   ├── java/com/aromatrack/

│   │   ├── controller/   # REST endpoints

│   │   ├── service/      # Business logic \& stock rules

│   │   ├── repository/   # Data access layer

│   │   ├── model/        # Entities (Perfume, Variant, Customer, Sale)

│   │   └── dto/          # Request/Response objects

│   └── resources/        # Application configuration

└── test/                 # Unit and integration tests

