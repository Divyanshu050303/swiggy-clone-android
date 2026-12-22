# core/designsystem

Swiggy Clone design system for Compose. A port of the Figma file `zD85CjKkYeqCJF1qk85tdU`:
variables (Primitives, Color Light/Dark, Spacing, Radius), the 15 Figtree text styles, the 5
`Elevation/…` effect styles, the 50 icons on page "13 · Icons & imagery" and the components on page
"20 · Components". Figma is the source of truth; every token and component names its Figma node.

## Tokens

| Package | What | Naming |
|---|---|---|
| `color/AppPalette` | Primitives: `Orange`, `Neutral`, `Green`, `Red`, `Yellow`, `Blue`, `Teal`, `Pink`, `Dark`, `Night`, `Lime` scales; `GradientColors`, `ShadowColors` | `orange/500` → `AppPalette.Orange.c500`, `dark/bg` → `AppPalette.Dark.bg` |
| `color/AppColorScheme` | The 60 semantic tokens, `LightAppColors` / `DarkAppColors` (Figma Light / Dark modes) | `bg/default` → `AppTheme.colors.bgDefault`, `food/add-strong` → `foodAddStrong` |
| `color/LightColors`, `DarkColors` | Material 3 schemes derived from the semantic tokens | — |
| `color/AppColors` | Static light-only facade for non-Compose code | `AppColors.Brand` |
| `typography/AppTextStyles` | `displayLarge headlineLarge headlineMedium titleLarge titleMedium titleSmall bodyLarge bodyMedium bodySmall labelLarge labelMedium caption overline offerLarge offerSmall`, Figtree; `String.casedFor(style)` applies the Figma UPPER case | `Title/Large` → `AppTheme.typography.titleLarge` |
| `spacing/AppSpacing` | `space0 … space48` + 16 dp `gutter` | `space/16` → `AppTheme.spacing.space16` |
| `shapes/AppRadius`, `AppShape` | `xs 4, sm 8, md 12, lg 16, xl 20, xxl 24, full 999` | `radius/2xl` → `AppRadius.xxl` |
| `elevation/AppShadows` | `card raised sheet floating brand`; apply with `Modifier.appShadow(AppShadows.card, AppShape.md)` | `Elevation/Card` → `AppShadows.card` |
| `gradient/AppGradients` | `header` (night/600 → night/800), `imagePlaceholder`, `cardScrim`, `tileScrim`, `dineoutDeal`; `Modifier.headerBackground()` | — |
| `icon/AppIcons` | 50 vector drawables `res/drawable/core_designsystem_ic_*` (24 dp, tint at use) | `Icon/chevron-down` → `AppIcons.ChevronDown` |

`AppTheme(darkTheme = isSystemInDarkTheme()) { … }` provides `AppTheme.colors`,
`AppTheme.typography` and `AppTheme.spacing` plus the Material 3 theme. Dark mode follows the Figma
Dark mode of the Color collection.

Font: Figtree (SIL OFL 1.1, `FIGTREE_OFL.txt`), static Regular / Medium / SemiBold / Bold / ExtraBold
in `res/font/core_designsystem_figtree_*.ttf`.

### Rules

- **No hex colours or font definitions outside `core/designsystem`.** Use `AppTheme.colors`,
  `AppTheme.typography`, `AppTheme.spacing`, `AppShape`.
- If something is missing, add it to the Figma file first, then here with the Figma name.
- Every interactive or asserted element gets a test tag. Components take a `testTag` parameter and
  tag their sub-parts as `<testTag>.<part>` (`.add`, `.increment`, `.close`…).

## Components (`components/`)

`AppButton` (Primary / Secondary / Tertiary / Destructive × Large / Small × enabled / loading),
`AppAddButton` (Add / Added / SoldOut), `AppQuantityStepper`, `AppVegMark`, `AppRatingBadge`,
`AppVegToggle`, `AppSelectionControl`, `AppChip`, `AppTag`, `AppOneBadge`, `AppSegmentedToggle`,
`AppSearchBar`, `AppTextField`, `AppLocationHeader`, `AppSectionHeader`, `AppCuisineCircle`
(incl. selected), `AppServiceTab`, `AppTopAppBar`, `AppRestaurantCard`, `AppRestaurantTile`,
`AppDishCard`, `AppFoodItemCard`, `AppOfferCard`, `AppServiceTile`, `AppCartBar`, `AppBottomNav`,
`AppListRow`, `AppBillRow`, `AppOptionRow`, `AppPaymentMethodRow`, `AppTrackingStep`,
`AppTrackingStatusCard`, `AppSnackbar`, `AppDialog`, `AppBottomSheet`, `AppSkeleton` /
`AppRestaurantCardSkeleton`, `AppEmptyState`, `AppSpinner` / `AppLoader`.

Not ported yet (later-phase Figma components): Product card, Category tile / rail item, Date / Time
slot / Guest chips, Guest stepper, Event poster card, Dineout cards and bottom nav, Instamart cart bar,
Free delivery progress, Switch, Settings toggle row, Benefit row, Plan card, Station row, PNR input,
Ticket tier row, Notification row, Coupon card.

## Catalog

`catalog/DesignSystemCatalog` shows every token group and every component, with a Light / Dark switch
in its header. Each section is tagged `catalog.<name>`. Dev builds expose it through a launcher-less
activity (`app/src/dev`, so staging and prod APKs don't include it):

```
./gradlew :app:installDevDebug
adb shell am start -n com.swiggyclone.app.dev.debug/com.swiggyclone.catalog.CatalogActivity
```

Each component file also has a `@Preview`.
