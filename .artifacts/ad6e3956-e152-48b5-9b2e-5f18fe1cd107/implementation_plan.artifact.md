# MovieMatch Implementation Plan

Implement a modern movie discovery app with a Tinder-style swipe interaction using Jetpack Compose and MVVM.

## User Review Required

> [!IMPORTANT]
> The implementation uses **Mock Data** only, as requested. No real networking or API integration is included in this phase.
> The swipe interaction will be implemented using Compose's `Modifier.anchoredDraggable` or custom touch handling with animations.

## Proposed Changes

### [Core / Dependencies]

#### [MODIFY] [libs.versions.toml](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/gradle/libs.versions.toml)
Add dependencies for Navigation, Lifecycle ViewModel, and Coil (for image loading if allowed, or I'll use placeholders).

#### [MODIFY] [app/build.gradle.kts](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/build.gradle.kts)
Include the new dependencies.

---

### [Domain Layer]

#### [NEW] [Movie.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/domain/model/Movie.kt)
Define the `Movie` data class with fields: id, title, year, genre, rating, description, posterUrl, backdropUrl, director, cast, and streaming availability.

#### [NEW] [Genre.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/domain/model/Genre.kt)
Enum or data class for movie genres.

---

### [Data Layer (Mock)]

#### [NEW] [MovieRepository.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/data/MovieRepository.kt)
A simple repository providing hardcoded mock movie data.

---

### [Navigation]

#### [NEW] [Screen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/Screen.kt)
Sealed class defining app routes (Discover, Details, Saved, Profile).

#### [NEW] [MovieMatchNavGraph.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/MovieMatchNavGraph.kt)
Composable to handle app navigation.

---

### [Presentation Layer - Common]

#### [NEW] [BottomNavigationBar.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/common/BottomNavigationBar.kt)
Shared bottom navigation component.

---

### [Presentation Layer - Home / Discover]

#### [NEW] [HomeUiState.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/HomeUiState.kt)
Data class for the Home screen state.

#### [NEW] [HomeViewModel.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/HomeViewModel.kt)
ViewModel to manage movie list, swiping logic, and filtering.

#### [NEW] [HomeScreen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/HomeScreen.kt)
The main discovery screen with swipeable cards and genre chips.

#### [NEW] [SwipeableMovieCard.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/components/SwipeableMovieCard.kt)
Component for the individual swipeable card.

---

### [Presentation Layer - Movie Details]

#### [NEW] [MovieDetailsUiState.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/details/MovieDetailsUiState.kt)
#### [NEW] [MovieDetailsViewModel.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/details/MovieDetailsViewModel.kt)
#### [NEW] [MovieDetailsScreen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/details/MovieDetailsScreen.kt)
Implementation of the detailed movie view, including "Where to watch" section.

---

### [Presentation Layer - Saved Movies]

#### [NEW] [SavedMoviesUiState.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/saved/SavedMoviesUiState.kt)
#### [NEW] [SavedMoviesViewModel.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/saved/SavedMoviesViewModel.kt)
#### [NEW] [SavedMoviesScreen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/saved/SavedMoviesScreen.kt)
Grid layout of liked movies.

---

### [Presentation Layer - Profile]

#### [NEW] [ProfileScreen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/profile/ProfileScreen.kt)
Simple profile/settings screen.

---

### [MainActivity]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/MainActivity.kt)
Initialize the Navigation Graph and set the content.

## Verification Plan

### Automated Tests
- Build the project to ensure no compilation errors.

### Manual Verification
- Deploy to an emulator/device.
- Verify swiping interaction (left/right) on the Home screen.
- Verify genre filtering updates the cards.
- Verify navigation to Details screen and back.
- Verify Liked movies appear in the Saved screen.
- Verify Profile screen layout.
