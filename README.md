# Library Resource Manager (Java Console Project)

A beginner-friendly OOP project based on the given university question. It has **no frontend, database, or external libraries**. The interface is a clean, menu-driven terminal UI.

## Requirements
- JDK 8 or later
- VS Code (optional) or any Java editor

## Run the project

1. Extract the ZIP file.
2. Open the `LibraryResourceManager` folder in VS Code.
3. Open the terminal in that folder.
4. Compile:

   ```bash
   javac -d out src/*.java
   ```

5. Run:

   ```bash
   java -cp out Main
   ```

## Features
1. Abstract `LibraryResource` parent class.
2. Resource ID, title, category and availability.
3. Book, Periodical and Custom resource subclasses.
4. Add new categories while the program is running (for example: E-book, Thesis, Newspaper).
5. Add library members.
6. Borrow and return resources.
7. Automatic due-date calculation.
8. Overdue resource report.
9. Membership-wise fines:
   - Student: Rs. 2 per overdue day
   - Faculty: Rs. 1 per overdue day
10. Overall and category-wise resource utilization report.

## Sample data
The application starts with 5 resources and 2 members so you can test it immediately:
- Members: M101 (Student), M102 (Faculty)
- Resources: R101 to R105

## Important note about overdue testing
A newly borrowed resource will not be overdue immediately. The due date is automatically set to 14 days for Students and 30 days for Faculty. For a quick classroom demonstration, you can temporarily change the due-date line in `LibraryResource.java` to `LocalDate.now().minusDays(3)` inside the `borrow()` method. Change it back to `LocalDate.now().plusDays(loanDays)` after testing.

## Main OOP concepts used
- **Abstraction:** `LibraryResource` is abstract and declares `getResourceType()`.
- **Inheritance:** `BookResource`, `PeriodicalResource` and `CustomResource` extend `LibraryResource`.
- **Method overriding:** Each child class implements `getResourceType()`.
- **Encapsulation:** Data members are private and accessed using getters.
- **Polymorphism:** An `ArrayList<LibraryResource>` stores objects of different child classes.

## Project structure

```text
LibraryResourceManager/
├── README.md
└── src/
    ├── LibraryResource.java
    ├── BookResource.java
    ├── PeriodicalResource.java
    ├── CustomResource.java
    ├── Member.java
    ├── LibraryManager.java
    └── Main.java
```
