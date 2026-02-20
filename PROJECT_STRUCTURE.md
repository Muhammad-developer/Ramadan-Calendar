# 📂 Структура проекта

## Дерево файлов

```
RamadanCalendar/
├── app/
│   ├── build.gradle.kts                    ✅ Обновлен (добавлены зависимости)
│   └── src/
│       └── main/
│           ├── assets/
│           │   └── ramadan_schedule.json    🆕 JSON с расписанием 30 дней
│           │
│           ├── java/com/example/ramadan_calendar/
│           │   ├── MainActivity.kt          ✅ Обновлен (использует MainScreen)
│           │   │
│           │   ├── data/                    🆕 Слой данных
│           │   │   ├── models/
│           │   │   │   ├── City.kt          🆕 Модель города
│           │   │   │   ├── RamadanDay.kt    🆕 Модель дня
│           │   │   │   └── RamadanSchedule.kt 🆕 Модель расписания
│           │   │   └── repository/
│           │   │       └── RamadanRepository.kt 🆕 Загрузка данных
│           │   │
│           │   ├── ui/                      🆕 Слой UI
│           │   │   ├── components/
│           │   │   │   ├── MainScreen.kt    🆕 Главный экран
│           │   │   │   ├── CitySelector.kt  🆕 Селектор города
│           │   │   │   ├── TimeCard.kt      🆕 Карточки Сухур/Ифтар
│           │   │   │   └── CountdownTimer.kt 🆕 Таймер обратного отсчета
│           │   │   ├── viewmodel/
│           │   │   │   └── RamadanViewModel.kt 🆕 Логика приложения
│           │   │   └── theme/
│           │   │       ├── Color.kt         ✅ Обновлен (Ramadan цвета)
│           │   │       ├── Theme.kt         ⚪ Базовый
│           │   │       └── Type.kt          ⚪ Базовый
│           │   │
│           │   └── utils/                   🆕 Утилиты
│           │       ├── TimeUtils.kt         🆕 Работа с временем
│           │       └── PreferencesManager.kt 🆕 Сохранение настроек
│           │
│           └── res/
│               └── values/
│                   └── strings.xml          ✅ Обновлен (название "Рамазон")
│
├── README.md                                🆕 Документация проекта
├── QUICK_START.md                          🆕 Быстрый старт
└── PROJECT_STRUCTURE.md                    🆕 Этот файл

Обозначения:
🆕 - Новый файл
✅ - Обновленный файл
⚪ - Базовый файл (не изменялся)
```

## 📊 Статистика проекта

### Созданные файлы: **15**

**Data Layer (5 файлов):**
- `ramadan_schedule.json` - JSON с данными 30 дней Рамадана
- `City.kt` - Модель города с offset
- `RamadanDay.kt` - Модель дня с временами
- `RamadanSchedule.kt` - Общая структура расписания
- `RamadanRepository.kt` - Загрузка и обработка данных

**UI Layer (5 файлов):**
- `MainScreen.kt` - Главный экран с градиентом
- `CitySelector.kt` - Dropdown для выбора города
- `TimeCard.kt` - Карточки Сухур и Ифтар
- `CountdownTimer.kt` - Обратный отсчет до Ифтара
- `RamadanViewModel.kt` - StateFlow + Coroutines

**Utils (2 файла):**
- `TimeUtils.kt` - Функции для работы с временем
- `PreferencesManager.kt` - SharedPreferences

**Documentation (3 файла):**
- `README.md` - Полная документация
- `QUICK_START.md` - Инструкция по запуску
- `PROJECT_STRUCTURE.md` - Структура проекта

## 🔧 Технологии

| Категория | Технология | Файлы |
|-----------|-----------|-------|
| **Language** | Kotlin | Все .kt файлы |
| **UI** | Jetpack Compose | MainScreen, Components |
| **Architecture** | MVVM | ViewModel + Repository |
| **State** | StateFlow | RamadanViewModel |
| **Async** | Coroutines | Countdown, загрузка данных |
| **Data** | Gson | JSON парсинг |
| **Storage** | SharedPreferences | PreferencesManager |
| **Build** | Gradle KTS | build.gradle.kts |

## 📱 Компоненты UI

```
MainScreen
├── CitySelector (dropdown с городами)
├── Текст: "Рамазон - X рўз"
├── Текст: Дата и день недели
├── CountdownTimer (обратный отсчет)
└── Row
    ├── SuhurCard (оранжевая карточка)
    └── IftarCard (фиолетовая карточка)
```

## 🔄 Поток данных

```
JSON File
    ↓
RamadanRepository.loadSchedule()
    ↓
RamadanViewModel
    ↓ (StateFlow)
MainScreen
    ↓ (Compose)
UI Components
```

## 🎯 Ключевые функции

### TimeUtils.kt
- `applyOffset()` - Применяет offset к времени
- `getTimeUntil()` - Вычисляет время до Ифтара
- `formatMillisToTime()` - Форматирует в HH:MM:SS
- `getCurrentRamadanDay()` - Определяет текущий день

### RamadanRepository.kt
- `loadSchedule()` - Загружает JSON
- `getCities()` - Возвращает список городов
- `getDayForCity()` - Возвращает день с offset
- `getCurrentDayForCity()` - Текущий день для города

### RamadanViewModel.kt
- `loadInitialData()` - Инициализация
- `selectCity()` - Смена города
- `startCountdown()` - Запуск таймера
- `uiState: StateFlow<RamadanUiState>` - Состояние UI

## 📦 Зависимости

```kotlin
// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

// JSON parsing
implementation("com.google.code.gson:gson:2.10.1")

// Icons
implementation("androidx.compose.material:material-icons-extended:1.6.0")
```

## 🎨 Цветовая схема

```kotlin
// Градиент фона
Color(0xFF6A1B9A) // Фиолетовый темный
Color(0xFF8E24AA) // Фиолетовый средний
Color(0xFFAB47BC) // Фиолетовый светлый

// Карточки
Color(0xFFFF8A65) // Оранжевый (Сухур)
Color(0xFFAB47BC) // Фиолетовый (Ифтар)
```

## 🚀 Команды сборки

```bash
# Сборка Debug
./gradlew assembleDebug

# Сборка Release
./gradlew assembleRelease

# Установка на устройство
./gradlew installDebug

# Полная сборка
./gradlew build

# Очистка
./gradlew clean
```

## 📐 Размеры

- **Линий кода**: ~1000+
- **Файлов Kotlin**: 12
- **Компонентов UI**: 4
- **Data моделей**: 3
- **Utils классов**: 2
- **Городов**: 18
- **Дней Рамадана**: 30

---

**Проект полностью готов к использованию!** 🎉
