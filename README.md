# game-card-mrdle
Simple android proyect that sets the game card information digitally.
## Structure
The project is structured in the following way:

        app/
        ├─ src/main/
        │   ├─ kotlin/com/game-card-mrdle/
        │   │   ├─ data/
        │   │   │   ├─ db/
        │   │   │   │   ├─ AppDatabase.kt
        │   │   │   │   ├─ FlywayLikeMigrator.kt
        │   │   │   ├─ dao/
        │   │   │   │   ├─ UserDao.kt
        │   │   │   │   ├─ ProductDao.kt
        │   │   │   │   ├─ OrderDao.kt
        │   │   │   ├─ entities/
        │   │   │   │   ├─ User.kt
        │   │   │   │   ├─ Product.kt
        │   │   │   │   ├─ Order.kt
        │   │   ├─ ui/
        │   │   │   ├─ MainActivity.kt
        │   │   │   ├─ HomeViewModel.kt
        │   │   │   ├─ HomeScreen.kt
        │   ├─ assets/
        │   │   ├─ migrations/
        │   │   │   ├─ schema_history.sql
        │   │   │   ├─ V1__init.sql
        │   │   │   ├─ V2__seed_users.sql
        │   │   │   ├─ V3__seed_products.sql
        │   │   │   ├─ V4__seed_orders.sql

## Database Migrations
The project uses a Flyway-like migration system to manage database schema changes. 
Migration scripts are stored in the `assets/migrations/` directory and are executed 
in order based on their version numbers. 
Each migration script should follow the naming convention `V{version}__{description}.sql`, 
where `{version}` is a sequential number and `{description}` is a brief description of the migration. 
The `FlywayLikeMigrator` class is responsible for executing these migration scripts against the database, 
ensuring that the schema is up-to-date and that any necessary data seeding is performed. 
The `schema_history.sql` file is used to track the applied migrations and their versions, 
allowing for easy rollback and management of database changes over time.  

## Icons Instructions
Crea un PNG de 48×48 o 96×96

    res/mipmap-mdpi/ic_launcher.png
    res/mipmap-hdpi/ic_launcher.png
    res/mipmap-xhdpi/ic_launcher.png
    res/mipmap-xxhdpi/ic_launcher.png
    res/mipmap-xxxhdpi/ic_launcher.png

O más fácil:

👉 Android Studio tiene un generador de iconos  
    
    File → New → Image Asset

Esto te creará automáticamente todas las carpetas mipmap-*.