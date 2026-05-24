<p align="center">
  <img src="screenshots/home.png" width="200"/>
  <img src="screenshots/flashcards.png" width="200"/>
  <img src="screenshots/library.png" width="200"/>
</p>

<h1 align="center">Lexiora</h1>

<p align="center">
  <b>Современное офлайн-приложение для изучения иностранных слов</b><br>
  Kotlin • Jetpack Compose • Material 3 • Room • Hilt • MVVM
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android"/>
  <img src="https://img.shields.io/badge/Language-Kotlin-purple?style=flat-square&logo=kotlin"/>
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-blue?style=flat-square"/>
  <img src="https://img.shields.io/badge/Min%20SDK-26-orange?style=flat-square"/>
  <img src="https://img.shields.io/badge/Architecture-MVVM-red?style=flat-square"/>
</p>

---

## 📖 О проекте

**Lexiora** — это мобильное Android-приложение для эффективного запоминания иностранных слов, построенное на научно-обоснованном алгоритме интервального повторения SM-2 (SuperMemo 2). Приложение сочетает подход карточек Anki с мотивационной системой в стиле Duolingo.

### Ключевые принципы:
- **Полностью офлайн** — все данные хранятся локально, не требует интернета
- **Научный подход** — алгоритм SM-2 автоматически определяет оптимальное время повторения
- **Минималистичный дизайн** — Material 3 с акцентным цветом `#7C5CFF`
- **Мотивация** — стрик-система, ежедневные цели, визуальный прогресс

---

## 📱 Скриншоты

<p align="center">
  <img src="screenshots/home.png" width="180" alt="Главный экран"/>
  &nbsp;&nbsp;
  <img src="screenshots/flashcards.png" width="180" alt="Карточки"/>
  &nbsp;&nbsp;
  <img src="screenshots/library.png" width="180" alt="Библиотека"/>
</p>

<p align="center">
  <img src="screenshots/stats_overview.png" width="180" alt="Статистика"/>
  &nbsp;&nbsp;
  <img src="screenshots/stats_activity.png" width="180" alt="Активность"/>
</p>

<p align="center">
  <i>Тёмная тема • Плавные анимации • Премиум UI</i>
</p>

---

## ✨ Функциональность

### 🏠 Главный экран
- Персонализированное приветствие (доброе утро/день/вечер)
- Бейдж стрика с анимацией огня 🔥
- Совет дня для мотивации
- Список слов, готовых к повторению
- Быстрая навигация к другим разделам

### 🃏 Карточки (Flashcards)
- 3D анимация переворота карточки
- Свайп вправо — знаю, свайп влево — не знаю
- Выбор коллекции или повторение всех слов
- Сводка сессии с конфетти-анимацией

### 🧠 Квиз (Quiz)
- Тесты с 4 вариантами ответа
- Визуальная обратная связь (зелёный/красный)
- Подсчёт очков и процент правильных ответов
- Случайная генерация вопросов

### 📚 Библиотека (Library)
- Сетка коллекций с эмодзи и прогрессом
- 5 готовых коллекций с 50 словами
- Создание/удаление коллекций
- Добавление/редактирование слов
- Индикатор уровня владения каждым словом

### 📊 Статистика (Statistics)
- Общие показатели: всего слов, изучено, освоено
- Точность ответов и текущий стрик
- Круговой прогресс мастерства
- Гистограмма недельной активности
- Тепловая карта месяца (heatmap)
- Разбивка ответов (правильные/неправильные)

### ⚙️ Настройки (Settings)
- Выбор темы: светлая / тёмная / системная
- Настройка ежедневной цели (кол-во слов)
- Напоминания с выбором времени
- Сброс прогресса с подтверждением

---

## 🏗️ Архитектура

Проект построен по принципам **Clean Architecture** с разделением на 3 слоя:

```
┌─────────────────────────────────────────┐
│             UI Layer                     │
│  Screens (Compose) ← ViewModels (State) │
├─────────────────────────────────────────┤
│           Domain Layer                   │
│  Repository Interfaces • UseCases        │
├─────────────────────────────────────────┤
│            Data Layer                    │
│  Room DB • DataStore • Implementations   │
└─────────────────────────────────────────┘
```

### Паттерны:
- **MVVM** — ViewModel хранит UI-состояние в `StateFlow`
- **Repository** — абстракция доступа к данным
- **Dependency Injection** — Hilt автоматически предоставляет зависимости
- **Reactive Streams** — Kotlin Flow для реактивного обновления UI

---

## 🛠️ Стек технологий

| Категория | Технология | Назначение |
|-----------|-----------|------------|
| Язык | Kotlin 1.9 | Основной язык разработки |
| UI Framework | Jetpack Compose | Декларативный UI |
| Дизайн-система | Material 3 | Компоненты, темы, типографика |
| БД | Room 2.6 | Локальная SQLite база данных |
| Настройки | DataStore | Хранение пользовательских предпочтений |
| DI | Hilt (Dagger) 2.50 | Внедрение зависимостей |
| Навигация | Navigation Compose 2.7 | Маршрутизация между экранами |
| Фоновые задачи | WorkManager 2.9 | Ежедневные напоминания |
| Асинхронность | Kotlin Coroutines + Flow | Реактивные потоки данных |
| Сборка | Gradle 8.5 + KSP | Система сборки |

---

## 🧮 Алгоритм SM-2

Приложение использует алгоритм **SuperMemo 2** для определения оптимального момента повторения:

```
EF' = EF + (0.1 − (5 − q) × (0.08 + (5 − q) × 0.02))

Где:
  EF — фактор лёгкости (≥ 1.3)
  q  — оценка ответа (0–5)

Интервалы:
  Повторение 1: через 1 день
  Повторение 2: через 6 дней
  Повторение n: interval × EF
```

### Уровни владения словом:

| Уровень | Повторения | Цвет |
|---------|-----------|------|
| 🆕 New | 0 | Серый |
| 📖 Learning | 1–2 | Оранжевый |
| 💡 Familiar | 3–5 | Синий |
| ⚡ Proficient | 6–9 | Зелёный |
| 🏆 Mastered | 10+ | Фиолетовый |

---

## 📁 Структура проекта

```
app/src/main/java/com/lexiora/app/
│
├── LexioraApp.kt                 # Application + WorkManager config
├── MainActivity.kt               # Entry point + theme setup
│
├── data/
│   ├── datastore/
│   │   └── PreferencesManager.kt # DataStore preferences
│   ├── local/
│   │   ├── LexioraDatabase.kt    # Room database
│   │   ├── dao/                   # Data Access Objects (3)
│   │   └── entity/                # Entities: Word, Collection, StudySession
│   └── repository/                # Repository implementations (3)
│
├── domain/
│   ├── repository/                # Repository interfaces (3)
│   └── usecase/
│       └── SpacedRepetitionUseCase.kt  # SM-2 algorithm
│
├── di/
│   ├── AppModule.kt              # Binds repositories
│   └── DatabaseModule.kt         # Provides Room + DAOs
│
├── ui/
│   ├── theme/                     # Color, Typography, Theme
│   ├── components/                # Reusable composables (8)
│   ├── navigation/                # Screen routes + NavGraph
│   └── screens/                   # 6 feature screens (9 files)
│
├── viewmodel/                     # 6 ViewModels
├── worker/                        # ReminderWorker
└── util/
    └── DemoData.kt               # 50 demo words in 5 collections
```

---

## 🗄️ База данных

### Схема (Room — SQLite)

**words** — слова для изучения
| Поле | Тип | Описание |
|------|-----|----------|
| id | Long (PK) | Уникальный идентификатор |
| word | String | Слово на иностранном языке |
| translation | String | Перевод |
| transcription | String | Транскрипция |
| example | String | Пример использования |
| collectionId | Long (FK) | Привязка к коллекции |
| easinessFactor | Float | Фактор лёгкости (SM-2) |
| repetitions | Int | Количество повторений |
| intervalDays | Int | Текущий интервал |
| nextReviewDate | Long | Дата следующего повторения |
| createdAt | Long | Дата создания |

**collections** — коллекции слов
| Поле | Тип | Описание |
|------|-----|----------|
| id | Long (PK) | Уникальный идентификатор |
| title | String | Название |
| description | String | Описание |
| emoji | String | Иконка-эмодзи |
| language | String | Язык |
| createdAt | Long | Дата создания |

**study_sessions** — история занятий
| Поле | Тип | Описание |
|------|-----|----------|
| id | Long (PK) | Уникальный идентификатор |
| date | Long | Дата сессии |
| wordsStudied | Int | Количество слов |
| correctAnswers | Int | Правильных ответов |
| wrongAnswers | Int | Неправильных ответов |
| sessionType | String | Тип: flashcard / quiz |

---

## 🎨 Дизайн

- **Тема**: Минималистичная тёмная/светлая с акцентом `#7C5CFF`
- **Типографика**: Inter (системный шрифт Material 3)
- **Компоненты**: Скруглённые карточки (16dp), мягкие тени
- **Анимации**: 3D-переворот карточек, конфетти, пульсация стрика, плавные переходы
- **Edge-to-edge**: Полноэкранный дизайн с системными жестами

---

## 🚀 Сборка и запуск

### Требования:
- Android Studio Hedgehog (2023.1.1) или новее
- JDK 17
- Android SDK 34

### Шаги:

```bash
# 1. Клонировать репозиторий
git clone <repository-url>

# 2. Открыть в Android Studio
# File → Open → выбрать папку Lexiora

# 3. Синхронизировать Gradle
# (автоматически при открытии)

# 4. Запустить
# Run → app (эмулятор или устройство с API 26+)

# Или собрать APK из командной строки:
./gradlew assembleDebug
```

APK файл: `app/build/outputs/apk/debug/app-debug.apk`

---

## 📋 Демо-контент

Приложение содержит 5 готовых коллекций с 50 словами:

| Коллекция | Язык | Слов | Описание |
|-----------|------|------|----------|
| ✈️ Travel | English | 10 | Лексика для путешествий |
| 💼 Business English | English | 10 | Деловой английский |
| ☀️ Daily Words | English | 10 | Повседневные слова |
| 💻 Technology | English | 10 | IT-терминология |
| 🇩🇪 German Basics | German | 10 | Основы немецкого |

---

## 👨‍💻 Автор

Курсовая работа по мобильной разработке

---

<p align="center">
  <b>Lexiora</b> — учи слова умнее, а не больше 🧠✨
</p>
