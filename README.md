# Android, модуль 3 — практические задания

Три независимых Android-проекта (Kotlin, Jetpack Compose, Material 3). Каждую папку открывайте в Android Studio отдельно: **File → Open**.

| Папка | Задания | Что внутри |
|---|---|---|
| `task-1-2-list-theme` | 1–2 | `LazyColumn` с карточками (`Card` + `Image` + 2 `Text` в `Row`), тема: `Color.kt`, `Type.kt` (шрифт Fira Sans из `res/font`), `Shape.kt`, `Theme.kt` |
| `task-3-6-lifecycle-viewmodel-navigation` | 3–6 | логирование жизненного цикла `MainActivity` (тег `MainActivity`), счётчик на `ViewModel`, `NavHost` Home → Details, адаптивный макет по `WindowWidthSizeClass` |
| `task-7-8-todolist` | 7–8 | TodoList на Clean Architecture (`data` / `domain` / `presentation` + `navigation`), JSON-заглушка в `assets/todos.json`, 3 unit-теста и 3 UI-теста |

## Запуск
- minSdk 24, compileSdk 35, AGP 8.7.3, Kotlin 2.0.21. Android Studio сама скачает Gradle 8.9.
- Задание 3: в Logcat фильтр `tag:MainActivity`, сверните/разверните приложение и поверните экран.
- Задание 8, unit-тесты: `./gradlew test` (или ПКМ по `app/src/test` → Run Tests).
- Задание 8, UI-тесты: нужен эмулятор или устройство, `./gradlew connectedAndroidTest` (или ПКМ по `app/src/androidTest` → Run Tests).
