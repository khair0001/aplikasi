# SciStep - Aplikasi AR Pembelajaran Fisika

Aplikasi Android modern untuk pembelajaran Fisika menggunakan teknologi Augmented Reality (AR) dengan desain futuristik dan Material Design 3.

## Overview

**SciStep** adalah aplikasi edukatif yang dirancang untuk memberikan pengalaman belajar Fisika yang interaktif dan modern melalui fitur AR. Aplikasi ini menampilkan:

- **Splash Screen** modern dengan animasi menarik
- **Menu Utama** yang responsif dan futuristik
- **Material Design 3** untuk UI yang konsisten
- **Gradient background** berwarna biru dan ungu neon
- **ViewBinding** untuk akses view yang aman
- **Android 12+ Splash Screen API** untuk pengalaman yang smooth

## Spesifikasi

- **Minimum SDK**: 26 (Android 8.0)
- **Target SDK**: 36 (Android 15)
- **Language**: Kotlin
- **Build System**: Gradle
- **Design**: Material Design 3
- **Architecture**: MVVM (siap untuk ekspansi)

## Struktur Project

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/mobile/ar/
│   │   │   ├── ui/
│   │   │   │   ├── splashscreen/
│   │   │   │   │   └── SplashScreenActivity.kt      # Splash screen dengan animasi
│   │   │   │   └── menu/
│   │   │   │       └── MainActivity.kt               # Menu utama
│   │   │   └── utils/
│   │   │       └── UiUtils.kt                        # Utility functions
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_splash_screen.xml        # Layout splash screen
│   │   │   │   └── activity_main.xml                 # Layout menu utama
│   │   │   ├── drawable/
│   │   │   │   ├── gradient_background.xml           # Gradient biru-ungu
│   │   │   │   ├── menu_gradient_background.xml      # Gradient ungu-biru
│   │   │   │   ├── glow_circle.xml                   # Glow effect lingkaran
│   │   │   │   ├── button_glow_background.xml        # Glow effect button
│   │   │   │   ├── ic_ar_icon.xml                    # Icon AR
│   │   │   │   └── [mipmap files]                    # App icons
│   │   │   ├── anim/
│   │   │   │   ├── logo_animation.xml                # Animasi logo (scale + fade)
│   │   │   │   ├── text_animation.xml                # Animasi text (fade in)
│   │   │   │   └── button_animation.xml              # Animasi button
│   │   │   ├── values/
│   │   │   │   ├── colors.xml                        # Material Design 3 colors
│   │   │   │   ├── strings.xml                       # String resources
│   │   │   │   └── themes.xml                        # Light theme
│   │   │   ├── values-night/
│   │   │   │   └── themes.xml                        # Dark theme
│   │   │   └── navigation/
│   │   │       └── nav_graph.xml                     # Navigation graph
│   │   └── AndroidManifest.xml                       # App manifest
│   └── androidTest/
│       └── [Test files]
├── build.gradle.kts                                   # App-level build config
└── proguard-rules.pro                                # ProGuard rules

gradle/
├── libs.versions.toml                                # Centralized dependencies
└── wrapper/

build.gradle.kts                                       # Project-level build config
settings.gradle.kts                                    # Project settings
```

## Dependencies

### Core Dependencies
- **androidx.core:core-ktx** (1.18.0) - Kotlin extensions untuk Android
- **androidx.appcompat:appcompat** (1.7.1) - Backward compatibility
- **androidx.constraintlayout** (2.2.1) - Layout flexibility

### Material Design 3
- **com.google.android.material:material** (1.14.0) - Material components

### Navigation
- **androidx.navigation:navigation-fragment-ktx** (2.8.0)
- **androidx.navigation:navigation-ui-ktx** (2.8.0)

### Android 12+ Features
- **androidx.core:core-splashscreen** (1.0.1) - Modern Splash Screen API

### Lifecycle
- **androidx.lifecycle:lifecycle-viewmodel-ktx** (2.8.1)
- **androidx.fragment:fragment-ktx** (1.8.0)

### Testing
- **junit:junit** (4.13.2)
- **androidx.test.ext:junit** (1.3.0)
- **androidx.test.espresso:espresso-core** (3.7.0)

## Setup & Installation

### Prerequisites
- Android Studio Koala (2024.1.1) atau lebih baru
- Java Development Kit (JDK) 11 atau lebih baru
- Android SDK 36 (API level 36)

### Langkah-langkah Setup

1. **Clone/Open Project di Android Studio**
   ```bash
   # Atau buka folder project langsung di Android Studio
   ```

2. **Sync Gradle Files**
   - Android Studio akan otomatis sync dependencies
   - Atau: `Build > Clean Project` kemudian `Build > Rebuild Project`

3. **Konfigurasi SDK**
   - Pastikan SDK 36 sudah terinstall
   - File > Project Structure > SDK Location (konfigurasi JDK path jika perlu)

4. **Build & Run**
   - Connect device/emulator Android
   - Run > Run 'app' atau tekan Shift+F10
   - Minimum SDK requirement: Android 8.0 (API 26)

## File Penjelasan Detail

### 1. SplashScreenActivity.kt

**Lokasi**: `app/src/main/java/com/mobile/ar/ui/splashscreen/SplashScreenActivity.kt`

**Fungsi**:
- Menampilkan splash screen modern selama 3 detik
- Menjalankan animasi untuk logo, title, dan subtitle
- Navigasi otomatis ke MainActivity setelah splash selesai

**Fitur Penting**:
```kotlin
// Android 12+ SplashScreen API (non-deprecated)
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
    val splashScreen = installSplashScreen()
    splashScreen.setKeepOnScreenCondition { false }
}
```

**Animasi yang digunakan**:
- **Logo**: Scale (0.5x → 1.0x) + Fade In (300ms delay, 1000ms duration)
- **Text**: Fade In (500ms delay, 1200ms duration)
- **Total Duration**: 3000ms (3 detik)

### 2. MainActivity.kt

**Lokasi**: `app/src/main/java/com/mobile/ar/ui/menu/MainActivity.kt`

**Fungsi**:
- Menampilkan menu utama dengan title dan subtitle
- Menyediakan 3 tombol utama:
  - **START**: Navigasi ke AR Camera (untuk pengembangan selanjutnya)
  - **PETUNJUK**: Membuka halaman panduan penggunaan
  - **ABOUT**: Membuka halaman informasi aplikasi
- Menampilkan glow effect pada button saat interaksi

**Fitur Penting**:
- **ViewBinding**: Menggunakan binding untuk akses view yang type-safe
- **Glow Effect**: Animasi smooth pada button saat hover/press
- **Material Button**: Tombol modern dengan ripple effect
- **Responsive Layout**: Menggunakan ConstraintLayout
- **Multiple Button Handlers**: Setiap tombol memiliki handler tersendiri

**Event Handling**:
```kotlin
// Button START
startButton.setOnClickListener { onStartButtonClicked() }

// Button PETUNJUK
guideButton.setOnClickListener { onGuideButtonClicked() }

// Button ABOUT
aboutButton.setOnClickListener { onAboutButtonClicked() }

// Navigation
navigateToActivity(PetunjukActivity::class.java)
navigateToActivity(AboutActivity::class.java)
```

### 3. PetunjukActivity.kt

**Lokasi**: `app/src/main/java/com/mobile/ar/ui/menu/PetunjukActivity.kt`

**Fungsi**:
- Menampilkan panduan lengkap penggunaan aplikasi SciStep
- Menjelaskan cara-cara:
  1. Memulai game
  2. Scan marker AR
  3. Bermain ular tangga
  4. Menggunakan dadu
  5. Penjelasan reward dan punishment

**Fitur**:
- **ScrollView**: Untuk konten yang panjang dan responsif
- **Multiple Sections**: 5 bagian panduan yang terorganisir
- **Back Navigation**: Support back button dengan animasi
- **Material Design**: Gradient background dan section styling
- **ViewBinding**: Type-safe view access

**Content Sections**:
```
1. Cara Memulai Game
   - Tekan tombol START
   - Berikan akses kamera
   - Siapkan marker AR
   - Mulai scan

2. Cara Scan Marker AR
   - Buka kamera AR
   - Arahkan ke marker fisika
   - Tunggu deteksi
   - Game dimulai

3. Cara Bermain Ular Tangga
   - Papan muncul dalam AR
   - Tekan dadu untuk mulai
   - Hindari ular
   - Naiki tangga untuk menang

4. Cara Menggunakan Dadu
   - Tap tombol dadu
   - Dadu berputar dengan animasi
   - Tunggu hasil
   - Karakter bergerak otomatis

5. Reward dan Punishment
   - Naik tangga = +10 poin
   - Menang = 100 poin
   - Kalah = -20 poin
   - Ular = -15 poin dan mundur
```

### 4. AboutActivity.kt

**Lokasi**: `app/src/main/java/com/mobile/ar/ui/menu/AboutActivity.kt`

**Fungsi**:
- Menampilkan informasi lengkap tentang aplikasi SciStep
- Menampilkan:
  1. Nama aplikasi dan deskripsi
  2. Versi aplikasi (1.0.0)
  3. Tim developer/universitas
  4. Teknologi yang digunakan
  5. Informasi build (Min/Target SDK)

**Fitur**:
- **ScrollView**: Untuk konten yang panjang
- **Multiple Info Sections**: 6 bagian informasi terstruktur
- **Back Navigation**: Support back button
- **Section Cards**: Setiap informasi dalam card yang rapi
- **Material Design**: Consistent styling dengan aplikasi

**Information Displayed**:
```
App Name: SciStep - Pembelajaran Fisika AR
Description: Aplikasi edukatif dengan AR technology
Version: 1.0.0
Developer: Tim Pengembang SciStep

Technologies:
- Kotlin (Modern Programming Language)
- ARCore (Google AR Framework)
- CameraX (Modern Camera Library)
- Sceneform (3D AR Library)
- Material Design 3 (UI/UX System)
- Android Jetpack (Development Tools)

Build Info:
- Min SDK: API 26 (Android 8.0)
- Target SDK: API 36 (Android 15)
```

### 5. UiUtils.kt

**Lokasi**: `app/src/main/java/com/mobile/ar/utils/UiUtils.kt`

**Utility Functions**:
```kotlin
// Setup system bar padding
setupSystemBarPadding(view)

// Keyboard management
hideKeyboard(activity)
showKeyboard(activity, view)

// View elevation
setElevation(view, elevation = 8f)
```

### 6. Layout Files

#### activity_splash_screen.xml
- FrameLayout sebagai root (flexible untuk berbagai ukuran)
- LinearLayout untuk center content
- Logo dengan glow effect background
- Title dan subtitle dengan TextView

**View Hierarchy**:
```
FrameLayout (splash_background)
├── View (gradient_background)
└── LinearLayout (center content)
    ├── FrameLayout (logo container)
    │   ├── View (glow_effect)
    │   └── ImageView (logo_icon)
    ├── TextView (title_text)
    └── TextView (subtitle_text)
```

#### activity_main.xml
- FrameLayout sebagai root dengan background
- ConstraintLayout untuk content positioning
- Title, subtitle dengan constraint chains
- Button container dengan glow background dan MaterialButton

**View Hierarchy**:
```
FrameLayout (menu_background)
├── View (gradient_bg)
└── ConstraintLayout
    ├── TextView (main_title)
    ├── TextView (main_subtitle)
    └── FrameLayout (button_container)
        ├── View (button_glow)
        └── MaterialButton (btn_start)
```

### 6. Layout Files

#### activity_splash_screen.xml
- FrameLayout sebagai root (flexible untuk berbagai ukuran)
- LinearLayout untuk center content
- Logo dengan glow effect background
- Title dan subtitle dengan TextView

**View Hierarchy**:
```
FrameLayout (splash_background)
├── View (gradient_background)
└── LinearLayout (center content)
    ├── FrameLayout (logo container)
    │   ├── View (glow_effect)
    │   └── ImageView (logo_icon)
    ├── TextView (title_text)
    └── TextView (subtitle_text)
```

#### activity_main.xml
- FrameLayout sebagai root dengan background
- ConstraintLayout untuk content positioning
- Title, subtitle dengan constraint chains
- Button container dengan glow background dan MaterialButton
- LinearLayout untuk 2 tombol tambahan (PETUNJUK, ABOUT)

**View Hierarchy**:
```
FrameLayout (menu_background)
├── View (gradient_bg)
└── ConstraintLayout
    ├── TextView (main_title)
    ├── TextView (main_subtitle)
    ├── FrameLayout (button_container)
    │   ├── View (button_glow)
    │   └── MaterialButton (btn_start)
    └── LinearLayout (buttons_row)
        ├── MaterialButton (btn_guide)
        └── MaterialButton (btn_about)
```

#### activity_petunjuk.xml
- ScrollView untuk konten panjang
- Gradient background dengan FrameLayout
- LinearLayout dengan 5 sections panduan
- Setiap section terdiri dari title dan content

**Section Layout**:
```
ScrollView
└── FrameLayout (gradient_bg)
    └── LinearLayout
        ├── Header (Title + Divider)
        ├── Section 1 (Cara Memulai)
        ├── Section 2 (Scan Marker)
        ├── Section 3 (Bermain Ular Tangga)
        ├── Section 4 (Dadu)
        └── Section 5 (Reward)
```

#### activity_about.xml
- ScrollView untuk konten responsif
- 6 bagian informasi dalam card sections
- Build info di bagian akhir
- Consistent styling dengan halaman lain

**Section Layout**:
```
ScrollView
└── FrameLayout (gradient_bg)
    └── LinearLayout
        ├── Header (Title + Divider)
        ├── Section: App Name
        ├── Section: Description
        ├── Section: Version
        ├── Section: Developer
        ├── Section: Technology
        └── Section: Build Info
```

### 7. Drawable Resources

**Gradient Backgrounds**:
- `gradient_background.xml`: Linear gradient biru → ungu (45°)
- `menu_gradient_background.xml`: Linear gradient ungu → biru (135°)
- `glow_circle.xml`: Radial gradient untuk glow effect
- `button_glow_background.xml`: Gradient untuk button glow

**Icons**:
- `ic_ar_icon.xml`: Vector drawable icon untuk button START

### 6. Animation Resources

**Animation Files** (res/anim/):
- `logo_animation.xml`: Scale 0.5x → 1.0x + Fade In
- `text_animation.xml`: Fade In dengan delay
- `button_animation.xml`: Translate + Fade In untuk smooth entry

### 7. Colors Definition

**colors.xml** - Material Design 3 Color System:

```
Light Theme:
- Primary: #0066FF (Biru)
- Secondary: #8800FF (Ungu)
- Tertiary: #00D9FF (Cyan Neon)
- Background: #FFFFFF
- Surface: #FFFBFE
- Error: #B3261E

Dark Theme:
- Primary: #4D94FF
- Secondary: #BB80FF
- Tertiary: #47F7FF
- Background: #1C1B1F
- Surface: #1C1B1F
- Error: #F2B8B5

Custom Colors:
- neon_blue: #00FFFF
- neon_purple: #FF00FF
- neon_pink: #FF0080
```

### 8. String Resources

```xml
<string name="app_name">SciStep</string>
<string name="app_title">SciStep</string>
<string name="app_subtitle">Belajar Fisika dengan AR</string>
<string name="welcome_title">SciStep</string>
<string name="welcome_subtitle">Belajar Fisika dengan Augmented Reality</string>
<string name="btn_start">START</string>
```

### 9. Theme Configuration

**Light Theme** (values/themes.xml):
- Base: Theme.Material3.Light.NoActionBar
- Light status bar
- Transparent status bar

**Dark Theme** (values-night/themes.xml):
- Base: Theme.Material3.Dark.NoActionBar
- Dark status bar
- Transparent status bar

## ViewBinding Setup

ViewBinding sudah dikonfigurasi di build.gradle.kts:

```kotlin
buildFeatures {
    viewBinding = true
}
```

**Penggunaan di Activity**:
```kotlin
private lateinit var binding: ActivityMainBinding

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding = ActivityMainBinding.inflate(layoutInflater)
    setContentView(binding.root)
}
```

## Navigation Setup

Navigation graph sudah dibuat di `res/navigation/nav_graph.xml` dengan:
- SplashScreenActivity sebagai start destination
- MainActivity sebagai destination untuk menu

**Pengembangan Lanjutan**:
```kotlin
// Untuk navigasi ke fragment atau activity lain:
val navController = findNavController()
navController.navigate(R.id.action_menu_to_ar)
```

## Build Variants

### Debug Build
- Untuk development dan testing
- Optimasi compile time
- Debugging info included

### Release Build
- ProGuard enabled
- O    
       override fun onCreate(savedInstanceState: Bundle?) {
           super.onCreate(savedInstanceState)
           binding = Activity[Feature]Binding.inflate(layoutInflater)
           setContentView(binding.root)
           
           // Setup action bar
           supportActionBar?.apply {
               title = getString(R.string.[feature]_title)
               setDisplayHomeAsUpEnabled(true)
           }
       }
       
       override fun onSupportNavigateUp(): Boolean {
           finish()
           return true
       }
   }
   ```

2. **Buat layout XML** di `res/layout/activity_[feature].xml`

3. **Tambah string resources** di `values/strings.xml`

4. **Update AndroidManifest.xml**:
   ```xml
   <activity
       android:name=".ui.[package].[Feature]Activity"
       android:exported="false"
       android:screenOrientation="portrait"
       android:theme="@style/Theme.AR"
       android:parentActivityName=".ui.menu.MainActivity" />
   ```

### Integrasi AR Features

Siapkan untuk menambahkan ARCore:
```gradle
implementation 'com.google.ar:core:latest_version'
implementation 'com.google.ar.sceneform:sceneform-ux:latest_version'
```

### Best Practices untuk Pengembangan Lanjutan

1. **Keep Activities Focused**
   - Satu activity untuk satu feature
   - Use fragments untuk modular UI

2. **Consistent Styling**
   - Gunakan theme colors
   - Follow Material Design 3 guidelines

3. **Navigation Consistency**
   - Always support back navigation
   - Use intent extras untuk passing data
   - Animate transitions

4. **Performance**
   - Avoid heavy operations di main thread
   - Use coroutines untuk async tasks
   - Optimize drawable resources

### Extension Ideas

1. **Settings Activity**
   - Language preference
   - Theme toggle
   - Volume controls

2. **Leaderboard Activity**
   - High scores
   - Player statistics
   - Achievement badges

3. **Tutorial Fragment**
   - Interactive tutorial
   - Video demonstrations
   - Quizzes

4. **Feedback/Report Activity**
   - User feedback form
   - Bug reporting
   - Feature requests- Menghindari findViewById
   - Better performance

3. **Material Design 3**
   - Modern color system
   - Consistent typography
   - Responsive layouts

4. **Kotlin Best Practices**
   - Extension functions (UiUtils)
   - Object singleton (UiUtils object)
   - Null safety

5. **Performance**
   - Efficient animations
   - Proper view lifecycle management
   - No memory leaks

6. **Accessibility**
   - content descriptions untuk images
   - Proper color contrast
   - Touch target size compliance

## Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests (Device/Emulator)
```bash
./gradlew connectedAndroidTest
```

Lokasi test files:
- Unit tests: `app/src/test/java/`
- Instrumented tests: `app/src/androidTest/java/`

## Troubleshooting

### Issue: Build Error "Could not find..."
**Solution**: Run `Build > Rebuild Project` atau hapus folder `.gradle` dan sync kembali

### Issue: SplashScreen API not working
**Solution**: Pastikan min SDK minimal 26, dan gunakan `installSplashScreen()` hanya di SDK 32+

### Issue: ViewBinding import error
**Solution**: Ensure `viewBinding = true` di build.gradle.kts dan rebuild project

## Pengembangan Lanjutan

### Menambah Activity/Fragment Baru

1. **Buat file Kotlin**:
   ```kotlin
   package com.mobile.ar.ui.[feature]
   
   class [Feature]Activity : AppCompatActivity() {
       private lateinit var binding: Activity[Feature]Binding
   }
   ```

2. **Buat layout XML** di `res/layout/`

3. **Update Navigation Graph** di `res/navigation/nav_graph.xml`

4. **Update AndroidManifest.xml** jika perlu

### Menambah Fragment

1. Gunakan Fragment instead of Activity
2. Implement dalam Navigation Graph
3. Use FragmentContainerView di parent layout
4. Handle back navigation

### Integrasi AR

Siapkan untuk menambahkan ARCore:
```gradle
implementation 'com.google.ar:core:latest_version'
```

## Resources & References

- [Android Developer Documentation](https://developer.android.com/)
- [Material Design 3 Guidelines](https://m3.material.io/)
- [Jetpack Navigation](https://developer.android.com/guide/navigation)
- [ViewBinding](https://developer.android.com/topic/libraries/view-binding)
- [Splash Screen API](https://developer.android.com/about/versions/12/behavior-changes-12#splash-screen)

## License

This project is part of educational coursework.

## Contact & Support

Untuk pertanyaan atau issues:
1. Check the troubleshooting section
2. Review code comments
3. Check Android logcat untuk error messages

---

**Version**: 1.0  
**Last Updated**: May 2026  
**Target Platform**: Android 8.0 - Android 15
