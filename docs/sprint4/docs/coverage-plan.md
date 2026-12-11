# План покриття BL-вимог — Спринт 4 «Автоматизація»

Модуль `autorate-module` v1.0.0. Еталон — SRS 1.1 від 28.10.2026.
Норматив: ≥16 юніт-тестів, ≥6 UI-сценаріїв. Факт: 36 юніт-тестів (методів; 56 запусків), 6 UI-методів (кейси спринта 3).

## Розподіл за ролями

| Роль | Клас тестів | Правила SRS | Запусків | Дефекти |
|------|-------------|-------------|----------|---------|
| Керівник (Андрій) | `LeadReviewTest` | BL-20, BL-50, BL-70 | 5 | D2, D5, D8 |
| Тест-аналітик (Євгеній) | `RatingAggregatorTest` | BL-10, BL-20 | 15 | D1 |
| Інженер (Вікторія) | `VoteValidatorTest` | BL-30, BL-40, BL-50, BL-80 | 22 | D3, D4 |
| Скрам-майстер (Дмитро) | `ModelSearchTest` | BL-60, BL-65, BL-70 | 14 (2 skip) | D6, D7 |

## Матриця «BL → тип перевірки → тест»

### BL-10 — `RatingAggregator.average` (Євгеній)
| Тип | Вхід | Очікування | Тест |
|-----|------|------------|------|
| Нормальний | голоси (оцінка, репутація): (2,1), (4,3) | 3.5 = (2·1 + 4·3) / 4 | `weightedAverage` |
| Межа зліва | порожній список | 0.0 | `emptyVotesReturnsZero` |
| Межа справа | один голос (5) | 5.0 | `singleVoteReturnsItsRating` |
| Округлення | 4.75 | 4.8 (HALF_UP) | `weightedAverageRoundedHalfUp` (**D1**) |
| Заборонений | rating 0, 6 | `IllegalArgumentException` | `invalidRatingThrows` |
| Заборонений | reputation 0, 4 | `IllegalArgumentException` | `invalidReputationThrows` |

### BL-20 — `RatingAggregator.topN` (Євгеній + Андрій)
| Тип | Вхід | Очікування | Тест |
|-----|------|------------|------|
| Межа зліва | n = 0, -1 | порожній список | `nonPositiveNReturnsEmpty` |
| Межа (поріг) | модель із 4 голосами | **не** потрапляє | `modelWithFourVotesExcluded` (**D2**, Андрій) |
| Межа (поріг) | модель із 5 голосами | потрапляє | `modelWithFiveVotesIncluded` |
| Порядок за рейтингом | 3.0, 5.0, 4.0 (по 5 голосів) | 5.0, 4.0, 3.0 | `topNOrdersByRatingDescending` |
| Обмеження n | 4 моделі, n = 2 | дві найкращі (5.0, 4.5) | `topNReturnsAtMostNBestModels` |
| Рівні рейтинги | повні назви | алфавіт | `equalRatingsSortedByFullName...` |
| Заборонений | models = null | `IllegalArgumentException` | `nullModelsThrows` |

### BL-30, BL-40 — `VoteValidator` (Вікторія)
| Тип | Вхід | Очікування | Тест |
|-----|------|------------|------|
| BL-30 (повтор) | та сама модель | «повторний голос» | `duplicateVoteSameUserSameModelRejected` |
| BL-30 (нова) | той самий user, інша модель | прийнято `[]` | `sameUserDifferentModelAccepted` (**D3**) |
| BL-40 (межа) | rating = -1, 0, 6 | «поза межами» | `ratingOutOfBoundsRejected` |
| BL-40 (валідні) | rating = 1..5 | прийнято `[]` | `validRatingAccepted` (**D4** на 5) |

### BL-50 — коментар (Вікторія + Андрій)
| Тип | Вхід | Очікування | Тест |
|-----|------|------------|------|
| Межа зліва (0) | null, "", "   " | «коментар порожній» | `emptyCommentRejected` (**D5**, Андрій) |
| Межа (1) | 1 символ | прийнято | `singleCharCommentAccepted` |
| Межа (200) | 200 символів | прийнято | `commentLengthBoundaries` |
| Межа (201) | 201 символ | «коментар задовгий» | `commentLengthBoundaries` |

### BL-60, BL-65, BL-70 — `ModelSearch` (Дмитро + Андрій)
| Тип | Вхід | Очікування | Тест |
|-----|------|------------|------|
| BL-60 (префікс) | "lam", "LAM", "Lam" | 2 моделі | `searchByMakePrefixIgnoringCase` |
| BL-60 (модель) | "dia" | 1 модель | `searchByModelPrefix` |
| BL-60 (порожній) | null, "", "   " | порожній список | `blankQueryReturnsEmpty` (**D6**) |
| BL-60 (порядок) | "a" | порядок вхідного списку | `resultOrderMatchesInputOrder` |
| BL-65 (нечіткий) | "lamborgini" | знаходить Lamborghini | `fuzzySearchLevenshteinOne` (**D7**, `@Disabled`) |
| BL-70 (спадання) | різні рейтинги | 5.0 → 3.0 | `sortByRatingDescending` (**D8**, Андрій) |
| BL-70 (рівні) | рейтинг 4.0 | алфавіт | `equalRatingsSortedByFullName` |
| BL-70 (незмінність) | вхідний список | не змінюється | `inputListNotMutated` |

### BL-80 — стоп-список (Вікторія)
| Тип | Вхід | Очікування | Тест |
|-----|------|------------|------|
| Нормальний | spam, casino, казино | «недопустиме слово» | `stopWordsRejectedIgnoringCaseAndPunctuation` |
| Межа | «spammer» | не відхиляється | `stopWordAsSubstringNotRejected` |
| Власний | Set("реклама") | працює | `customStopWords` |
| Заборонений | null existingVotes | `IllegalArgumentException` | `nullExistingVotesThrows` |
| Емодзі | "🚗🔥" | без винятку | `emojiCommentDoesNotThrow` |

### UI-сценарії (Selenium WebDriver)
| TC-ID | Що перевіряємо | Тест | Статус |
|-------|----------------|------|--------|
| TC-010 | Відображення форми входу | `LoginUiTest` (Андрій) | Skipped |
| TC-011 | Невірний пароль | `LoginNegativeTest` (Вікторія) | Пройшов |
| TC-017, 018 | Голосування | `VoteUiTest` (Вікторія) | `@Disabled` («demo блокує реєстрацію + дефекти») |
| TC-024, 025 | Валідація профілю | `ProfileUiTest` (Вікторія) | `@Disabled` («demo блокує реєстрацію + дефекти») |

## Що не покрито
- **GUI-90** (індикатор завантаження) — поза обсягом спринта.
- **P-10, P-20** (продуктивність) — навантажувальне тестування на demo заборонено.
- **S-10, S-20** (безпека, час сесії) — поза обсягом.