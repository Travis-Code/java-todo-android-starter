# Beginner Java To-Do App (Android Studio Ready)

This project is a beginner-friendly To-Do List app starter built in Java.

It includes:
- A **runnable console app** (`core/`) to learn logic first.
- An **Android-ready folder** (`android/`) where you can move/reuse the same logic in Android Studio.

## What the app does

The app lets you:
- Add tasks
- List tasks
- Mark tasks as completed
- Remove tasks

Core classes are simple on purpose:
- `Task` model object
- `TodoManager` for CRUD operations on tasks
- `Main` as a command-line runner

## Project structure

```text
java-todo-android-starter/
├─ core/
│  ├─ build.gradle
│  ├─ settings.gradle
│  └─ src/com/example/todo/
│     ├─ core/
│     │  ├─ Task.java
│     │  └─ TodoManager.java
│     └─ cli/
│        └─ Main.java
├─ android/
│  └─ app/src/main/
│     ├─ java/com/example/todoandroid/
│     └─ res/
│        ├─ layout/
│        └─ values/
└─ README.md
```

## Run the Java console app locally

From project root:

```zsh
cd /Users/boom/java-todo-android-starter
mkdir -p out
javac -d out $(find core/src -name "*.java")
java -cp out com.example.todo.cli.Main
```

## Open in Android Studio (recommended flow)

1. Open Android Studio.
2. Click **Open**.
3. Select folder: `java-todo-android-starter`.
4. If prompted, let Gradle sync.
5. Create a new Android Activity (or copy this into an Android project) and reuse logic from:
   - `core/src/com/example/todo/core/Task.java`
   - `core/src/com/example/todo/core/TodoManager.java`

## Push this project to GitHub

If this folder is not yet a git repo:

```zsh
cd /Users/boom/java-todo-android-starter
git init
git add .
git commit -m "Initial beginner Java todo app"
```

Create an empty GitHub repo (for example `java-todo-android-starter`) and then:

```zsh
git remote add origin https://github.com/<your-username>/java-todo-android-starter.git
git branch -M main
git push -u origin main
```

If you use SSH:

```zsh
git remote add origin git@github.com:<your-username>/java-todo-android-starter.git
git branch -M main
git push -u origin main
```

## Next beginner upgrade ideas

- Save tasks to file or database
- Add due dates and priority
- Build Android UI with `RecyclerView` + add/complete/delete actions
- Persist on Android with `Room` database
