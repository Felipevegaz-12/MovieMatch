# Walkthrough - Connecting Home Prompt Box to AI Recommendation Screen

I have connected the existing prompt box on the main screen (`AISearchBar`) to `AiRecommendationScreen` via navigation, automatically triggering Gemini recommendations.

## Files Modified

1. **`app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/Screen.kt`**:
   - Updated `Screen.Chat` route definition to `"chat?prompt={prompt}"`.
   - Added helper `createRoute(prompt: String)` that encodes the prompt using `Uri.encode(prompt)`.

2. **`app/src/main/java/com/softserveacademy/moviematch/presentation/navigation/MovieMatchNavGraph.kt`**:
   - Added `navArgument("prompt")` to the `Screen.Chat.route` composable destination.
   - Passed extracted prompt argument to `AiRecommendationScreen(prompt = prompt, viewModel = viewModel)`.

3. **`app/src/main/java/com/softserveacademy/moviematch/presentation/home/components/AISearchBar.kt`**:
   - Preserved exact visual styling and layout (rounded surface, `AutoAwesome` icon, `Search` icon).
   - Added interactive `TextField` with `ImeAction.Search` and click action on Search icon to submit prompt via `onSearchSubmitted(prompt: String)`.

4. **`app/src/main/java/com/softserveacademy/moviematch/presentation/home/HomeScreen.kt`**:
   - Passed user search prompt from `AISearchBar` to `onChatClick(prompt: String)`.

5. **`app/src/main/java/com/softserveacademy/moviematch/presentation/recommendation/AiRecommendationViewModel.kt`**:
   - Updated `getRecommendation(prompt: String? = null)` to set the query in `AiRecommendationUiState` and trigger the recommendation UseCase.

6. **`app/src/main/java/com/softserveacademy/moviematch/presentation/recommendation/AiRecommendationScreen.kt`**:
   - Added `prompt: String = ""` parameter.
   - Added `LaunchedEffect(prompt)` to automatically launch AI recommendation request when navigated to with a prompt.
   - Added check `if (prompt.isNotBlank() && uiState.response.isBlank() && !uiState.isLoading)` to prevent duplicate network calls during recomposition.
   - Displays user prompt, loading indicator, Gemini response, and error banner.

7. **`app/src/main/java/com/softserveacademy/moviematch/MainActivity.kt`**:
   - Updated `setContent` to launch `MainScreen()`, showing the full app navigation.

8. **`app/src/main/java/com/softserveacademy/moviematch/MovieMatchApp.kt`**:
   - Combined app dependencies for TMDB, Room, UserPreferences, and Koog AI agent.

---

## How the Prompt Travels

1. User enters text in `AISearchBar` on `HomeScreen` (e.g. *"I want a science fiction movie similar to Interstellar."*).
2. User taps the Search icon or presses **Search** on the keyboard -> `onSearchSubmitted(prompt)` is called.
3. `HomeScreen` delegates to `onChatClick(prompt)`.
4. `MovieMatchNavGraph` executes `navController.navigate(Screen.Chat.createRoute(prompt))`. `createRoute` encodes the prompt safely via `Uri.encode(prompt)`.
5. NavController navigates to `Screen.Chat` destination and decodes `prompt` argument.
6. `AiRecommendationScreen` receives `prompt`.
7. `LaunchedEffect(prompt)` calls `viewModel.getRecommendation(prompt)`.
8. `AiRecommendationViewModel` executes `GetMovieRecommendationUseCase` -> `MovieAgentRepositoryImpl` -> `MovieAgent` -> **Koog** -> **Gemini API**.
9. Gemini response is delivered back to `AiRecommendationUiState` and displayed in `AiRecommendationScreen`.

---

## Preventing Duplicate Requests

- `LaunchedEffect(prompt)` in `AiRecommendationScreen` checks `uiState.response.isBlank() && !uiState.isLoading`.
- Once the request starts, `uiState.isLoading` becomes `true`. Once completed, `uiState.response` is populated.
- Recompositions or state changes while on `AiRecommendationScreen` do not re-trigger `getRecommendation()`.

---

## Verification Results

- **Gradle Build**: `:app:assembleDebug` completed successfully.
- **Unit Tests**: `:app:testDebugUnitTest` passed (`2 passed, 0 failed`).
