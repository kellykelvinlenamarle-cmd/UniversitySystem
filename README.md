# University Management System (Event-Driven Architecture)

Event Programming - Final Project (Week 10). JavaFX + MySQL.

## How to run
1. Install JDK 17+, Maven and MySQL.
2. Run `schema.sql` in MySQL Workbench (creates `university_db`, `programs` and `students`).
3. Set your MySQL password in `src/main/java/com/university/DatabaseUtil.java`.
4. Run `mvn clean javafx:run` (or run `App.java` from VS Code / NetBeans).

## Learning outcomes
| LO | Implementation |
|----|----------------|
| LO1 EDA principles | UI (FXML + controllers) is separated from the database, which is only reached through `DatabaseUtil` |
| LO2 Producer-Consumer | `LoadStudentsTask` and the save `Task` in `StudentController` run DB work on background threads |
| LO3 Scheduled tasks | `App.java` uses `ScheduledExecutorService.scheduleAtFixedRate()` every 5 seconds |
| LO4 Event communication | Button `onAction` events, `TableColumn` property bindings, Save button `disableProperty` binding, `MainController` view switching |
