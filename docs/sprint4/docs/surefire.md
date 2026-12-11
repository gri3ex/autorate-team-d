# Протокол запуску (Surefire) — Спринт 4

- **Дата:** 10.12.2026
- **Команда (юніт):** `mvn clean test`
- **Команда (UI):** `mvn test -DexcludedGroups=none`

## 1. Юніт-тести (логіка)

| Клас | Автор | Tests run | Failures | Skipped | Причина падінь |
|------|-------|-----------|----------|---------|----------------|
| `LeadReviewTest` | Андрій (КТ) | 5 | 5 | 0 | Дефекти D2, D5, D8 |
| `RatingAggregatorTest` | Євгеній (ТА) | 15 | 1 | 0 | Дефект D1 |
| `VoteValidatorTest` | Вікторія (ІТ) | 22 | 2 | 0 | Дефекти D3, D4 |
| `ModelSearchTest` | Дмитро (СМ) | 14 | 3 | 2 | Дефект D6 (x3), D7 (Skipped) |
| **Разом юніт** | | **56** | **11** | **2** | |

## 2. UI-тести (браузер)

| Клас | Автор | Tests run | Errors | Skipped | Причина |
|------|-------|-----------|--------|---------|---------|
| `LoginUiTest` | Андрій (КТ) | 1 | 0 | 1 | `@Disabled`: demo-сайт блокує реєстрацію |
| `LoginNegativeTest` | Вікторія (ІТ) | 1 | 0 | 0 | Пройшов успішно |
| `VoteUiTest` | Вікторія (ІТ) | 2 | 0 | 2 | `@Disabled`: demo-сайт блокує реєстрацію + дефекти |
| `ProfileUiTest` | Вікторія (ІТ) | 2 | 0 | 2 | `@Disabled`: demo-сайт блокує реєстрацію + дефекти |
| **Разом UI** | | **6** | **0** | **5** | |

## 3. Червоні тести (Failed) і звіти про дефекти

Прогін 10.12.2026, модуль v1.0.0: 56 юніт-запусків, 11 failures, 2 skipped.

| Тест-клас | Тест-метод (запуски) | Дефект | Звіт |
|-----------|----------------------|--------|------|
| `RatingAggregatorTest` | `weightedAverageRoundedHalfUp` (1) | D1, BL-10 | BUG-M-01 |
| `LeadReviewTest` | `modelWithFourVotesExcluded` (1) | D2, BL-20 | BUG-M-02 |
| `VoteValidatorTest` | `sameUserDifferentModelAccepted` (1) | D3, BL-30 | BUG-M-03 |
| `VoteValidatorTest` | `validRatingAccepted[5]` (1 із 5) | D4, BL-40 | BUG-M-04 |
| `LeadReviewTest` | `emptyCommentRejected` ([1] null, [2] "", [3] "   ") (3) | D5, BL-50 | BUG-M-05 |
| `ModelSearchTest` | `blankQueryReturnsEmpty` ([1] null, [2] "", [3] "   ") (3) | D6, BL-60 | BUG-M-06 |
| `LeadReviewTest` | `sortByRatingDescending` (1) | D8, BL-70 | BUG-M-08 |

Skipped (2): `ModelSearchTest.fuzzySearchLevenshteinOne`, `shortQueryRequiresExactPrefix` — `@Disabled` до підтвердження BL-65 замовником (BUG-M-07).