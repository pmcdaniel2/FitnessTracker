# Fitness Activity Tracker

**Author:** Pashyn McDaniel

## Project Description

The Fitness Activity Tracker is a Java application that lets users record and manage physical activities. I chose this project because I wanted to create something useful for tracking activity and keeping workout information organized.

The current version uses a Java Swing graphical user interface and supports walking and running activities.

## Features

- Add walking and running activities
- Record the date, duration, distance in miles, and calories burned
- View saved activities
- Search activities by activity type or date
- Update an activity
- Delete an activity
- View summary statistics for activity count, total minutes, and total calories
- Save activities to a local file and load them when the application starts

## Technologies and Java Concepts

- Java
- Java Swing
- Object-oriented programming
- Classes, objects, constructors, getters, and setters
- Inheritance
- ArrayList
- File input and output using object serialization
- Basic input validation and exception handling

## Project Structure

```text
src/
└── tracker/
    ├── Activity.java
    ├── ActivityTracker.java
    ├── WalkingActivity.java
    ├── RunningActivity.java
    └── MainGUI.java
```

## How to Run

1. Open the project in Eclipse or another Java IDE.
2. Make sure the five Java files are in the `tracker` package.
3. Run `MainGUI.java`.
4. Use the fields and buttons in the window to add, view, search, update, or delete activities.

The application creates a local file named `activities.dat` to store activity information. Keep this file in the program's working directory if you want the saved activities to load the next time you run the application.

## Screenshots

Add screenshots of the running application to the `screenshots` folder and link them here. For example:

```markdown
![Main window](screenshots/main-window.png)
![Activity list](screenshots/activities.png)
![Statistics](screenshots/statistics.png)
```

## Notes

The current version focuses on walking and running. Additional activity types and expanded statistics could be added in a future version.
