# Implementation Plan - Letter Avatars & Modern Sort UI

Redesign the application to use Letter Avatars (Gmail style) instead of images and implement a more impressive sorting UI using a Material 3 Bottom Sheet.

## Proposed Changes

### UI Components & Styling

#### [MODIFY] [item_user.xml](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/res/layout/item_user.xml)
- Replace `ivAvatar` with a circular `TextView` (or a `FrameLayout` containing a `TextView`) to display the user's initial letter.
- Remove the dependency on Picasso.

#### [MODIFY] [activity_main.xml](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/res/layout/activity_main.xml)
- Replace the `Spinner` with a `MaterialButton` or `ImageButton` for sorting to provide a more modern look.
- Style the header area to be even cleaner.

#### [NEW] [dialog_sort.xml](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/res/layout/dialog_sort.xml)
- A layout for the Bottom Sheet sorting options.

---

### Logic Layer

#### [MODIFY] [UserAdapter.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/ui/UserAdapter.kt)
- Remove Picasso image loading logic.
- Implement logic to extract the first letter of the user's name.
- Add logic to assign a background color to the avatar based on the user's name (consistency).

#### [MODIFY] [MainActivity.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/MainActivity.kt)
- Remove Spinner logic.
- Implement a `BottomSheetDialog` that opens when the sort button is clicked.
- Handle sort selection from the Bottom Sheet.

#### [MODIFY] [User.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/data/User.kt)
- Remove the `avatarUrl` field as it's no longer needed.

#### [MODIFY] [AppDatabase.kt](file:///C:/Users/lab no 505-13/AndroidStudioProjects/Adity_052/app/src/main/java/com/example/adity_05/data/AppDatabase.kt)
- Update initial data population to remove avatar URLs.
- Increment database version to 4.

## Verification Plan

### Manual Verification
- Verify that each user shows a circular icon with their initial letter.
- Ensure avatar colors are consistent for the same user.
- Test the new Sort button and Bottom Sheet dialog.
- Confirm CRUD operations still work correctly with the simplified `User` entity.
