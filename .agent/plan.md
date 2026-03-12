# Project Plan

Build a production-quality Android launcher named 'AirysDark-Launcher' using Kotlin and Jetpack Compose. The app should have a multi-page desktop with a grid system, an app drawer, and drag-and-drop functionality. It should follow Material 3 design and a modular architecture. Persistent storage for icon placement using Room is required.

## Project Brief

# AirysDark-Launcher Project Brief

## Features
1. **Default Home Integration**: A production-ready `LauncherActivity` that registers as the system-level home screen, ensuring seamless integration with Android's intent filters.
2. **Configurable Desktop Grid**: A multi-page home screen layout featuring a customizable grid (e.g., 4x5) with collision detection and placement rules for app icons.
3. **Dynamic App Drawer**: A Material 3 grid that automatically populates all installed applications using `PackageManager`, providing quick access to the user's library.
4. **Gesture-Based Drag-and-Drop**: An intuitive interaction system allowing users to drag icons from the app drawer to the desktop or reposition them within the grid using Jetpack Compose pointer inputs.
5. **Persistent Layout Management**: A robust storage system that uses Room to save and restore icon positions, page indices, and grid coordinates across device reboots.

## High-Level Tech Stack
- **Kotlin**: The primary language for modern, type-safe Android development.
- **Jetpack Compose (Material 3)**: Used for the entire UI layer, implementing vibrant color schemes, adaptive icons, and a full edge-to-edge display.
- **Room Database**: For persistent storage of desktop configurations and app placements.
- **Coroutines & Flow**: To handle asynchronous app loading and database operations without blocking the main UI thread.
- **KSP (Kotlin Symbol Processing)**: Optimized code generation for the Room database and Moshi JSON processing.
- **Modular Architecture**: Organized into `core`, `ui`, `system`, and `storage` modules to ensure maintainability and a clean separation of concerns.

## Project Structure
com.opennova.launcher

core/
- DesktopController.kt
- GridEngine.kt
- PageManager.kt
- DragController.kt
- IconModel.kt

ui/
- LauncherActivity.kt
- DesktopScreen.kt
- DesktopPage.kt
- AppDrawerScreen.kt
- AppIcon.kt
- DockBar.kt

system/
- AppLoader.kt
- AppInfo.kt
- LauncherIntentResolver.kt

storage/
- LauncherDatabase.kt
- DesktopItemDao.kt
- DesktopItemEntity.kt

## Implementation Steps

### Task_1_Setup_Data_and_System_Layers: Configure Room database for desktop item persistence and implement the AppLoader to retrieve installed applications using PackageManager.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - Room database and DAOs are functional
  - AppLoader successfully fetches and maps installed apps
  - Project builds successfully
- **StartTime:** 2026-03-11 03:19:20 AEDT

### Task_2_App_Drawer_and_Home_Screen: Create the main LauncherActivity with the necessary intent filters to act as a Home screen. Build the App Drawer UI using Jetpack Compose and Material 3.
- **Status:** PENDING
- **Acceptance Criteria:**
  - LauncherActivity registers as a home screen
  - App Drawer displays a grid of installed apps
  - App does not crash on launch

### Task_3_Desktop_Grid_and_Drag_and_Drop: Implement the multi-page desktop grid system with collision detection. Enable drag-and-drop functionality to move icons from the drawer to the desktop and within the grid.
- **Status:** PENDING
- **Acceptance Criteria:**
  - Multi-page desktop is functional
  - Icons can be dragged and dropped into valid grid positions
  - Drag-and-drop interaction is functional and smooth

### Task_4_Persistence_and_UI_Polishing: Ensure desktop configurations are persisted in Room. Apply vibrant Material 3 colors, full edge-to-edge display, and create an adaptive app icon. Perform final verification of stability and requirements.
- **Status:** PENDING
- **Acceptance Criteria:**
  - Desktop layout persists after app restart
  - Full edge-to-edge display implemented
  - Vibrant Material 3 theme applied
  - App does not crash and builds pass
  - Critic agent verifies application stability and requirement alignment

