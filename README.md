# Swiggy Clone — Android (native)

A private learning app: a food / quick-commerce super-app in the style of Swiggy. Designs live in
Figma file `zD85CjKkYeqCJF1qk85tdU`.

Kotlin · Jetpack Compose + Material 3 · Clean Architecture + MVVM · StateFlow · Coroutines/Flow ·
type-safe Navigation Compose · Hilt · Retrofit + OkHttp · Kotlin Serialization · Room · DataStore ·
Coil · Paging 3 · WorkManager · FCM · Crashlytics · JUnit/MockK/Turbine · Compose UI Test ·
Macrobenchmark + Baseline Profiles.

Status:
- **Done:** project setup, generic core infrastructure (network, security, datastore, config…), and the
  design system (`core/designsystem`: Figma tokens, Figtree, 50 icons, components, catalog).
- **Placeholder:** every feature is placeholder files only; `feature/home/ui` has a static `HomeScreen`
  built from design-system components so the app launches into something.

See [How to add a feature](#how-to-add-a-feature) to build one.

## Layout

```
app/                    MainActivity, MainApplication, App, navigation/ · dev / staging / prod flavors
benchmarks/             Macrobenchmark + Baseline Profile generation (com.android.test)
build-logic/convention/ AndroidApplicationPlugin, AndroidLibraryPlugin, AndroidComposePlugin,
                        AndroidFeaturePlugin (api / data / ui), AndroidHiltPlugin, AndroidTestPlugin
                        + AndroidRoomPlugin, AndroidFirebasePlugin, JvmLibraryPlugin   (ids `swiggy.*`)
core/
  common  model  designsystem  ui  network  database  datastore  database-testing  testing
  analytics  logging  monitoring  security  config  navigation  sync
feature/<name>/
  api/   <Name>FeatureApi.kt · domain/{model, repository, usecase}
  data/  remote/{<Name>Api, <Name>Dto} · local/{<Name>Dao, <Name>Entity} · mapper/ · repository/ · di/
  ui/    screen/ · components/ · viewmodel/ · state/ · di/   (+ navigation/ once the feature has routes)
```

Features: auth, home, search, location, restaurant, cart, checkout, payment, tracking, orders,
support, instamart, dineout, scenes, one (Swiggy One membership), bolt, train, gifting, events,
offers, notifications, profile.

## Module rules

- `feature:x:ui` and `feature:x:data` depend on `feature:x:api`, never on each other.
- Features never depend on other features' `data` or `ui`; cross-feature calls go through `api`.
- `app` wires every `ui` + `data` module and owns the NavHost.
- `core:model` is pure Kotlin (no Android).

## How to add a feature

Build a feature in this order: **entry point → domain → state → screen → API → tests**.
Each step only depends on the ones before it, so the app compiles after every step. Before the
API exists, you can run the screen with a fake repository.

The examples below use a `Restaurants` list (in this repo it would live in `feature/restaurant`);
swap in your feature's name. `feature/home` shows the route + navigation + screen wiring.

```
feature/restaurant/
  api/   ← steps 1-2: route + domain (what other modules can see)
  ui/    ← steps 3-4: state, ViewModel, screen, navigation
  data/  ← step 5: DTOs, Retrofit, mapper, repository implementation, DI
```

The module folders and `settings.gradle.kts` entries already exist for every feature, and `app`
already depends on each feature's `ui` and `data`. You usually don't touch Gradle. If the app needs
the route class, add `implementation(projects.feature.restaurant.api)` to `app/build.gradle.kts`.

### 1. Entry point: the route

`feature/restaurant/api/.../RestaurantsFeatureApi.kt`

```kotlin
@Serializable data object RestaurantsRoute                  // a screen with no arguments
@Serializable data class RestaurantDetailRoute(val id: String)
```

Routes are type-safe Navigation Compose destinations. They live in `api` so other features can
navigate to them without depending on your `ui` module.

Register the screens in `feature/restaurant/ui/.../navigation/RestaurantsNavigation.kt`:

```kotlin
fun NavGraphBuilder.restaurantsGraph(navController: NavController) {
    composable<RestaurantsRoute> { RestaurantsScreen(onOpen = { navController.navigate(RestaurantDetailRoute(it)) }) }
    composable<RestaurantDetailRoute> { RestaurantDetailScreen(onBack = navController::popBackStack) }
}
```

Then call it in `app/.../navigation/AppNavHost.kt`, inside `NavHost { … }`, by adding
`restaurantsGraph(navController)`.

To read the route's arguments in a ViewModel, use `savedStateHandle.toRoute<RestaurantDetailRoute>().id`
.

### 2. Domain: model, repository interface, use cases

All in `feature/restaurant/api/.../domain/`. Plain Kotlin only: no Retrofit, Room or Android types.

- **`model/Restaurant.kt`:** what the screens need, named the way the design names it.
- **`repository/RestaurantsRepository.kt`:** an interface. Functions that can fail return `AppResult<T>`.
  ```kotlin
  interface RestaurantsRepository {
      suspend fun getRestaurants(sort: RestaurantSort): AppResult<List<Restaurant>>
  }
  ```
- **`usecase/GetRestaurantsUseCase.kt`:** one class per action, with
  `operator fun invoke` and an `@Inject constructor`. Put local rules here (validation
  checks) and return `AppResult.Failure(AppError.rule(...))` without calling the API.

### 3. State: UiState, events, ViewModel

`feature/restaurant/ui/.../state/RestaurantsUiState.kt`

```kotlin
data class RestaurantsUiState(
    val loading: Boolean = true,
    val restaurants: List<Restaurant> = emptyList(),
    val error: String? = null,
)
sealed interface RestaurantsEvent { data class OpenRestaurant(val id: String) : RestaurantsEvent }
```

- **UiState:** one immutable data class holding everything the screen draws. Derived values
  (`canSubmit`, `isEmpty`) are getters on it, not extra fields.
- **Events:** one-off actions such as navigating or showing a toast. They go through a `Channel`,
  never through the state.
- **Copy:** user-facing strings go in one `<Name>Copy` object. Map an `AppError` to a message
  there.

`feature/restaurant/ui/.../viewmodel/RestaurantsViewModel.kt`

```kotlin
@HiltViewModel
class RestaurantsViewModel @Inject constructor(private val getRestaurants: GetRestaurantsUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(RestaurantsUiState())
    val uiState: StateFlow<RestaurantsUiState> = _uiState.asStateFlow()

    init { load() }

    fun load() = viewModelScope.launch {
        _uiState.update { it.copy(loading = true, error = null) }
        when (val result = getRestaurants(RestaurantSort.Relevance)) {
            is AppResult.Success -> _uiState.update { it.copy(loading = false, restaurants = result.data) }
            is AppResult.Failure -> _uiState.update { it.copy(loading = false, error = result.error.message) }
        }
    }
}
```

ViewModels call use cases only, never the repository or the API.

### 4. Screen and components

`feature/restaurant/ui/.../screen/RestaurantsScreen.kt`. Split it in two:

```kotlin
@Composable
fun RestaurantsScreen(onOpen: (String) -> Unit, viewModel: RestaurantsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    RestaurantsContent(state, onRetry = viewModel::load, onOpen = onOpen)
}

@Composable
internal fun RestaurantsContent(state: RestaurantsUiState, onRetry: () -> Unit, onOpen: (String) -> Unit) { … }
```

- **`RestaurantsScreen`** connects to the ViewModel and handles navigation.
- **`RestaurantsContent`** only draws state, so it works in `@Preview` and UI tests without Hilt.
- **Building blocks:** use `core/designsystem` only: `AppTopAppBar`, `AppRestaurantCard`,
  `AppFoodItemCard`, `AppChip`, `AppEmptyState`, `AppRestaurantCardSkeleton`, `AppButton`… Colours, fonts, radii and shadows come from
  `AppTheme.colors` / `AppTheme.typography` / `AppTheme.spacing` / `AppShape`. Never write a hex colour
  or a font in a feature.
- **Components:** pieces specific to this feature go in `ui/.../components/`.
- **Test tags:** every interactive or asserted element gets a `testTag`, for example
  `"restaurants_card_<id>"`.
- **Checking against the design:** open the catalog to see what the design system has:
  `adb shell am start -n com.swiggyclone.app.dev.debug/com.swiggyclone.catalog.CatalogActivity`.

### 5. API: endpoint, DTO, Retrofit, mapper, repository, DI

1. **Endpoint path:** add it to `core/network/.../config/ApiEndpoints.kt`. It's the only place
   paths live, relative and with no restauranting slash:
   ```kotlin
   object Restaurants { const val LIST = API + "v1/restaurants" }
   ```
2. **DTOs:** `feature/restaurant/data/.../remote/RestaurantsDto.kt` holds `@Serializable` classes that match
   the JSON exactly. Optional fields get defaults; the Json config ignores unknown keys.
3. **Retrofit interface:** `feature/restaurant/data/.../remote/RestaurantsApi.kt`.
   ```kotlin
   interface RestaurantsApi {
       @GET(ApiEndpoints.Restaurants.LIST)
       suspend fun getRestaurants(@Query("tab") tab: String): RestaurantsResponseDto
   }
   ```
4. **Mapper:** `feature/restaurant/data/.../mapper/RestaurantsMapper.kt`, with functions like
   `RestaurantDto.toDomain(): Restaurant`. DTOs never leave the `data` module.
5. **Repository:** `feature/restaurant/data/.../repository/RestaurantsRepositoryImpl.kt`. Wrap every call in
   `safeApiCall`, which never throws: it turns HTTP, offline and timeout failures into errors with
   the right message.
   ```kotlin
   class RestaurantsRepositoryImpl @Inject constructor(
       private val api: RestaurantsApi,
       private val errorMapper: ErrorMapper,
   ) : RestaurantsRepository {
       override suspend fun getRestaurants(sort: RestaurantSort) =
           safeApiCall(errorMapper) { api.getRestaurants(tab.key) }
               .toAppResult()
               .map { response -> response.items.map { it.toDomain() } }
   }
   ```
6. **DI module:** `feature/restaurant/data/.../di/RestaurantsDataModule.kt`.
   ```kotlin
   @Module @InstallIn(SingletonComponent::class)
   abstract class RestaurantsDataModule {
       @Binds abstract fun restaurantsRepository(impl: RestaurantsRepositoryImpl): RestaurantsRepository
       companion object {
           @Provides @Singleton
           fun restaurantsApi(client: ApiClient): RestaurantsApi = client.create(RestaurantsApi::class.java)
       }
   }
   ```

You don't write any of the following yourself; `core/network` handles them:
- the base URL
- headers (request id, device, app version, platform)
- the Bearer token and token refresh on 401
- signing out a deactivated user
- logging (debug builds only)

Local cache: a Room `Dao` and `Entity` go in `data/local/`, and the repository chooses between
cache and network. Skip this until the feature needs offline support.

### 6. Tests

| What | Where | How (copy from) |
|---|---|---|
| Use case rules | `api/src/test` | plain JUnit |
| Repository and API contract | `data/src/test` | MockWebServer and a real Retrofit (see `core/network` `TokenAuthenticatorTest`) |
| ViewModel | `ui/src/test` | MockK, Turbine, `MainDispatcherRule` |
| Screen | `ui/src/androidTest` | Compose UI test on `RestaurantsContent`, using the test tags |

### Checklist

- [ ] Route in `api/RestaurantsFeatureApi.kt`, `restaurantsGraph()` in `ui/navigation`, called from `AppNavHost`
- [ ] Domain model, repository interface and use cases in `api/domain`
- [ ] `UiState` and events in `ui/state`; `@HiltViewModel` in `ui/viewmodel`
- [ ] Screen split into `RestaurantsScreen` and `RestaurantsContent`; design-system components only; test tags
- [ ] Path in `ApiEndpoints`; DTO, Retrofit interface, mapper and `RepositoryImpl` in `data`; Hilt
      module binding the repository
- [ ] Tests for the use case, repository, ViewModel and screen
- [ ] `./gradlew :app:assembleDevDebug` and the module's `testDebugUnitTest` pass
- [ ] Checked on the emulator against the Figma screen

## Setup

- JDK 17+, Android SDK platform 37 (compileSdk 37, targetSdk 36, minSdk 26).
- Firebase: drop `app/google-services.json` in to enable the Google Services + Crashlytics plugins
  (the build works without it).
- `./gradlew :app:assembleDevDebug`

Kotlin packages are `com.swiggyclone.*`; the application id is `com.swiggyclone.app` (flavours add
`.dev` / `.staging`, debug adds `.debug`). Override API URLs in `local.properties` with
`swiggy.devApiUrl` / `swiggy.stagingApiUrl`; the prod URL is an `.example` placeholder.
