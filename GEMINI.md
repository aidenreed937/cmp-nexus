# Gemini Workspace for cmp-nexus

This document provides guidance and automations for developing the `cmp-nexus` project with Gemini.

## 1. Project Overview

`cmp-nexus` is a full-stack application built with **Kotlin Multiplatform**, sharing code across Android, iOS, Desktop, Web, and a JVM-based backend.

- **Shared UI:** The user interface is built with **Compose Multiplatform**, allowing for a consistent look and feel across all client platforms.
- **Shared Business Logic:** The `shared` module contains the core business logic, accessible by all client applications and the server.
- **Backend:** A **Ktor**-based server provides backend services and APIs.

### Modules

- `shared`: The heart of the application. Contains pure Kotlin code, including data models, business logic, and platform-agnostic view models.
- `composeApp`: Holds the Compose Multiplatform UI code (`commonMain`), platform-specific entry points (e.g., `androidMain`, `iosMain`), and dependencies for the client applications.
- `server`: A Ktor application that serves as the backend. It can also access the `shared` module for common logic and models.
- `iosApp`: The Xcode project wrapper for the iOS application.

## 2. Development Workflow

### Running the Application

You can run the application on different platforms using the following Gradle tasks:

- **Android:**

  ```bash
  ./gradlew :composeApp:installDebug
  ```

- **Desktop (JVM):**

  ```bash
  ./gradlew :composeApp:run
  ```

- **Web (JavaScript):**

  ```bash
  ./gradlew :composeApp:jsBrowserDevelopmentRun
  ```

- **Web (WebAssembly):**

  ```bash
  ./gradlew :composeApp:wasmJsBrowserDevelopmentRun
  ```

- **Backend Server:**

  ```bash
  ./gradlew :server:run
  ```

### Common Development Tasks

- **Adding a new UI screen:** Create a new Composable function in `composeApp/src/commonMain/kotlin/com/aidenreed/nexus/ui/`.
- **Adding shared business logic:** Add new Kotlin files/classes to `shared/src/commonMain/kotlin/com/aidenreed/nexus/`.
- **Adding a new API endpoint:** Modify `server/src/main/kotlin/com/aidenreed/nexus/Application.kt` to add new Ktor routes.
- **Adding a new dependency:** Add the dependency to `gradle/libs.versions.toml` and then to the appropriate `build.gradle.kts` file.

## 3. Prompts for Gemini

Here are some useful prompts to accelerate your development.

### Code Generation

- **/prompts:generate-unit-tests "Create unit tests for the `Greeting` class in the shared module."**
  *Use this to generate tests for your shared business logic.*

- **"Create a new Composable screen named `ProfileScreen` that displays a user's name and email. Place it in a new file under `composeApp/src/commonMain/kotlin/com/aidenreed/nexus/ui/profile/`."**
  *Use this to quickly scaffold new UI screens.*

- **"In the Ktor server, create a new GET endpoint at `/api/v1/user/{id}` that returns a user object from the shared module."**
  *Use this to add new API routes to your backend.*

- **"Add a new function to the `Platform` interface in the `shared` module called `getAppVersion()` and provide the Android implementation in `Platform.android.kt`."**
  *Use this to extend your platform-specific APIs.*

### Code Understanding

- **/prompts:explain-code "Explain the `App.kt` file in the `composeApp` module."**
  *Use this to get a clear explanation of any part of the codebase.*

- **"Explain how the `shared` module is used by the `composeApp` and `server` modules."**
  *Use this to understand the project's architecture.*

### Refactoring & Best Practices

- **/prompts:code-review-performance "Review the `App.kt` file and suggest performance improvements for the Composables."**
  *Use this to optimize your Compose UI.*

- **"Refactor the `Greeting` class to follow the Model-View-ViewModel (MVVM) pattern."**
  *Use this to improve your code's architecture.*

## 4. Code Style and Conventions

- **Follow existing patterns:** Please adhere to the existing coding style, naming conventions, and architectural patterns found in the project.
- **Package Name:** The root package name is `com.aidenreed.nexus`.
- **Kotlin & Compose:** Write idiomatic Kotlin code and follow Compose best practices.

## 5. Using Tools

### 5.1. GitHub Integration

Gemini can interact with GitHub repositories. You can ask it to perform actions like creating issues, searching for code, and more.

*   **"Create a new issue in the `cmp-nexus` repository titled 'Add user profile screen' with the description 'Implement the user profile screen as per the design mockups.'"**
    *Use this to create new issues in the project.*

*   **"Search for `Greeting` in the `aidenreed/cmp-nexus` repository."**
    *Use this to find code within the repository.*

*   **"List the open pull requests for `aidenreed/cmp-nexus`."**
    *Use this to get a list of open PRs.*

### 5.2. Fetching Library Documentation (Context7)

Gemini can fetch documentation for various libraries using Context7.

*   **"Get the documentation for `Ktor` on the topic of 'routing'."**
    *Use this to get documentation for a library. Gemini will first resolve the library name to a specific ID and then fetch the docs.*

*   **"Find docs for `kotlinx.serialization`."**
    *A simpler way to ask for documentation.*