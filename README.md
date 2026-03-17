# NASA Image of the Day Manager

A Java Swing desktop application built as a **Java 1 class student project**.  
The app imports NASA *Image of the Day* items from RSS, stores them in a SQL Server database, downloads media files locally, and lets users manage image metadata and tags through a GUI.

## Project goals

- Practice modular Java project structure with Maven multi-module build.
- Practice JDBC data access through a repository pattern.
- Practice desktop GUI development using Swing (NetBeans GUI forms).
- Practice XML/RSS parsing with StAX.
- Practice role-based user features (USER / ADMIN).

## Architecture

This repository is organized as a Maven parent project with 3 modules:

- `dao` – data access layer, models, SQL Server integration.
- `utilities` – helper classes (file download/upload, parsing factory, UI helpers).
- `app` – Swing application (login, main frame, panels, RSS parsing).

## Main features

### Authentication
- Login screen with username/password.
- Registration dialog for creating USER accounts.
- Role-aware navigation after login.

### USER features
- View imported NASA image records in a sortable table.
- See title, publish date, link, description, and image preview.
- Update selected image description.
- Delete selected image (also removes local file if present).
- Manage image-tag relationships:
  - assign tags
  - remove tags
  - drag-and-drop tag assignment

### ADMIN features
- Import RSS directly from NASA feed URL.
- Import RSS from local `.xml/.rss` file.
- Progress bar + status updates during import.
- Delete all imported data and local downloaded assets.
- Manage available tags (create/delete tags).

## Data flow (high level)

1. Admin imports RSS (internet or file).
2. Parser reads RSS items and maps them into `NasaImage` objects.
3. Media files are downloaded into local `assets/` directory.
4. Images are inserted into SQL Server via stored procedures.
5. User/Admin views and edits data through Swing UI.

## Tech stack

- Java 21
- Maven (multi-module)
- Swing + NetBeans form designer
- Microsoft SQL Server (JDBC driver)
- FlatLaf (look-and-feel dependency)
- StAX / XML parser APIs

## Prerequisites

Before running the app, make sure you have:

- JDK 21
- Maven 3.9+
- Microsoft SQL Server running
- Database schema + stored procedures for this app

> Note: the code expects stored procedures (e.g. `createUser`, `selectNasaImages`, `createNasaImage`, `deleteAllData`, `createTag`, `addTagToImage`, etc.).

## Configuration

### 1) Repository implementation

`dao/src/main/resources/config/repository.properties` is already configured to use:

```properties
CLASS_NAME = hr.algebra.dal.sql.SqlRepository
```

### 2) Database connection file

Create this file (it is required but not committed in this repo):

`dao/src/main/resources/config/db.properties`

Example:

```properties
SERVER_NAME=localhost
DATABASE_NAME=NASAImageDb
USER=sa
PASSWORD=YourStrongPassword
```

The app loads these keys through `DataSourceSingleton`.

## Build and run

### Build all modules

```bash
mvn -DskipTests package
```

### Run from IDE (recommended for class project)

1. Open the root project in NetBeans/IntelliJ.
2. Ensure Maven sync finishes.
3. Run main class: `hr.algebra.app.App`.

## Useful test entry points (manual)

There are simple `main`-based test utilities:

- `hr.algebra.test.ConnectionTest`
- `hr.algebra.test.RepositoryFactoryTest`
- `hr.algebra.test.InsertImageTest`
- `hr.algebra.test.SelectImagesTest`
- `hr.algebra.test.DeleteAllDataTest`
- `hr.algebra.test.ImportRssTest`

These are helpful for quick local verification during development.

## Known limitations / notes

- Password handling is plain in current model (student-level project, no hashing layer shown in code).
- Database schema/SP scripts are not included in this repository.
- Import may skip duplicates depending on DB constraints (e.g., unique link).
- Downloaded image files are stored in runtime `assets/` folder.

## Learning outcomes (Java 1)

This project demonstrates:

- object-oriented design with model classes and repository abstraction
- separation of concerns across modules
- JDBC + SQL Server integration
- event-driven Swing programming
- background processing in Swing with `SwingWorker`
- working with external data sources (NASA RSS)
- basic CRUD + many-to-many tag relation handling
