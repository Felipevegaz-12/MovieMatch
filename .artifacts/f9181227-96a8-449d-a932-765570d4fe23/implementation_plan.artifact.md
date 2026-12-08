# Implementation Plan - Connect Home Search Bar to AI Recommendation Screen

Connect the prompt/search input box on the HomeScreen to `AiRecommendationScreen` via navigation, automatically triggering Gemini recommendations.

## User Review Required

> [!IMPORTANT]
> The prompt box on the main screen (`AISearchBar`) will allow entering a search prompt. Submitting the prompt navigates to `AiRecommendationScreen` passing the prompt safely encoded as a navigation argument.

## Proposed Changes

### [Navigation & Main Entry]

#### [MODIFY] [Screen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/Screen.kt)
- Update `Screen.Chat` to support optional `prompt` route parameter: `"chat?prompt={prompt}"` and helper `createRoute(prompt: String = "")` using `Uri.encode`.

#### [MODIFY] [MovieMatchNavGraph.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/MovieMatchNavGraph.kt)
- Configure `Screen.Chat.route` in `NavHost` with `navArgument("prompt")`.
- Pass `prompt` to `AiRecommendationScreen`.

#### [MODIFY] [MainActivity.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/MainActivity.kt)
- Render `MainScreen()` to display the full navigation host.

---

### [Home Screen & Search Bar]

#### [MODIFY] [AISearchBar.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/components/AISearchBar.kt)
- Preserve existing styling and layout while supporting text entry and submission (`ImeAction.Search` / Search icon click).
- Callback `onSearchSubmitted(prompt: String)`.

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/home/HomeScreen.kt)
- Pass prompt from `AISearchBar` to `onChatClick(prompt: String)`.

---

### [Recommendation Screen & ViewModel]

#### [MODIFY] [AiRecommendationViewModel.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/recommendation/AiRecommendationViewModel.kt)
- Allow `getRecommendation(prompt: String? = null)` to set query and launch recommendation task.

#### [MODIFY] [AiRecommendationScreen.kt](file:///C:/Users/Felipe/Desktop/Portafolio/MovieMatch/app/src/main/java/com/softserveacademy/moviematch/presentation/recommendation/AiRecommendationScreen.kt)
- Accept `prompt: String` argument.
- Automatically trigger recommendation using `LaunchedEffect(prompt)` while preventing duplicate requests.
- Display original user prompt, loading state, AI response, and error banner.

## Verification Plan

### Automated Tests & Build
- Compile project with `gradle_build(":app:assembleDebug")`.
- Run unit tests with `gradle_build(":app:testDebugUnitTest")`.

### Manual Verification
1. Launch app -> HomeScreen displays.
2. Enter prompt in `AISearchBar`: *"I want a science fiction movie similar to Interstellar."*
3. Tap Search icon or press Search on soft keyboard.
4. App navigates to `AiRecommendationScreen`.
5. `AiRecommendationScreen` displays the prompt, loading spinner, and then Gemini recommendation response.
