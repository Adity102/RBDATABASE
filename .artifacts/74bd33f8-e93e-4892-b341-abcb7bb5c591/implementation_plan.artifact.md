# Implementation Plan - Rename 'Student' to 'User'

I will rename all "Student" related classes, files, and variables to "User", while strictly maintaining the teacher's coding style and your project requirements.

## Proposed Changes

### [Component] Data Layer

#### [MODIFY] [User.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/data/Student.kt) (Renamed from Student.kt)
- Rename class `Student` to `User`.
- Change table name to `user_table`.

#### [MODIFY] [UserDao.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/data/StudentDao.kt) (Renamed from StudentDao.kt)
- Rename `StudentDao` to `UserDao`.
- Update all method names: `insertStudent` -> `insertUser`, `getAllStudents` -> `getAllUsers`, etc.

#### [MODIFY] [UserDatabase.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/data/StudentDatabase.kt) (Renamed from StudentDatabase.kt)
- Rename `StudentDatabase` to `UserDatabase`.
- Update database name to `user_database`.

#### [MODIFY] [UserRepository.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/data/StudentRepository.kt) (Renamed from StudentRepository.kt)
- Rename `StudentRepository` to `UserRepository`.
- Update internal method calls to use the new `UserDao` methods.

### [Component] UI & Logic Layer

#### [MODIFY] [UserAdapter.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/ui/StudentAdapter.kt) (Renamed from StudentAdapter.kt)
- Rename `StudentAdapter` to `UserAdapter`.
- Rename `studentList` to `userList`.

#### [MODIFY] [UserViewModel.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/ui/StudentViewModel.kt) (Renamed from StudentViewModel.kt)
- Rename `StudentViewModel` to `UserViewModel`.
- Rename `students` StateFlow to `users`.

### [Component] Main Activity

#### [MODIFY] [MainActivity.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/MainActivity.kt)
- Update all references from `Student` to `User`.
- Update UI text from "Add New Student" back to "Add New User".

## Verification Plan

### Automated Tests
- Build project via `gradlew :app:assembleDebug`.

### Manual Verification
- Verify app functionality (CRUD, Search, Sort) with the renamed classes.
