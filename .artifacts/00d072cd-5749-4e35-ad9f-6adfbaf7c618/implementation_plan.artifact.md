# Home and Profile Redesign

Redesign the Discover screen to focus on a new AI search/conversation interface and move genre/country preferences to the Profile section.

## User Review Required

> [!IMPORTANT]
> The AI search component will be a UI placeholder for now. Tapping it will navigate to a "Coming Soon" screen or a placeholder state as per instructions.

## Proposed Changes

### [Core]

#### [NEW] [UserPreferencesRepository](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/data/UserPreferencesRepository.kt)
Create a repository to manage user preferences for genres and country.

### [Presentation]

#### [MODIFY] [Screen](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/Screen.kt)
Add a new route for the AI Chat screen.

#### [MODIFY] [MovieMatchNavGraph](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/MovieMatchNavGraph.kt)
Update the navigation graph to include the AI Chat screen.

#### [MODIFY] [HomeScreen](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/HomeScreen.kt)
- Remove genre chips.
- Add `AISearchBar` component at the top.
- Add navigation to AI Chat screen.

#### [NEW] [ChatScreen](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/chat/ChatScreen.kt)
Create a placeholder screen for the AI conversation.

#### [NEW] [ProfileViewModel](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/profile/ProfileViewModel.kt)
Manage the state of user preferences.

#### [MODIFY] [ProfileScreen](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/profile/ProfileScreen.kt)
Implement the UI for selecting preferred genres and country.

## Verification Plan

### Automated Tests
- N/A (UI only change for now).

### Manual Verification
1.  **Home Screen**:
    *   Verify genre chips are gone.
    *   Verify the AI search bar is prominent at the top.
    *   Verify tapping the search bar navigates to the placeholder Chat screen.
2.  **Profile Screen**:
    *   Verify "Favorite Genres" section allows selecting/deselecting multiple genres.
    *   Verify "Country" section allows selecting a country.
3.  **Navigation**:
    *   Verify bottom navigation still works.
    *   Verify back navigation from Chat screen works.
