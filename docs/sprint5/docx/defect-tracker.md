# Трекер дефектів — «АвтоРейт» (спринт 5)

Замінює GitHub Issues. Повні звіти: `docs/bug-reports.md` (дефекти сайту, спринт 3), `docs/bug-reports-module.md` (модуль, спринт 4), `docs/sprint5/defects-regression.md` (регресія v2).
Шкали severity/priority — як у спринті 3. Статус змінюється лише після реального повторного виконання кроків; кожна зміна — рядок в історії нижче.

## 1. Дефекти модуля `autorate` (v1 → v2, прогін 10.12.2026, Виженко Андрій)

| ID | Вимога | Severity | Priority | Статус до (v1) | Результат на v2 | Статус після |
|----|--------|----------|----------|----------------|-----------------|--------------|
| BUG-M-01 | BL-10 | Major | P3 | Fixed | тест Passed | Closed (verified) |
| BUG-M-02 | BL-20 | Major | P3 | Fixed | тест Failed, як на v1 | **Reopened** |
| BUG-M-03 | BL-30 | Major | P3 | Fixed | тест Passed | Closed (verified) |
| BUG-M-04 | BL-40 | Major | P3 | Fixed | тест Passed | Closed (verified) |
| BUG-M-05 | BL-50 | Major | P3 | Fixed | 3 набори Failed, як на v1 | **Reopened** |
| BUG-M-06 | BL-60 | Normal | P3 | Fixed | 3 набори Failed, як на v1 | **Reopened** |
| BUG-M-07 | BL-65 | Minor | P3 | Open (зміна вимоги, на підтвердженні) | тести `@Disabled` — не верифіковано | Open |
| BUG-M-08 | BL-70 | Major | P3 | Fixed | тест Passed | Closed (verified) |
| BUG-M-09 | BL-80 | Major | P3 | — | регресія: Passed (v1) → Failed (v2) | **New (регресія v2)** |

## 2. Дефекти demo-сайту (спринт 3)

Повторну перевірку на актуальному demo ще не виконано; статус «після» заповнює автор кейсу.

| ID | Вимога | Severity | Priority | Кейс | Статус (спринт 3) | Перевірка на demo, дата, виконавець | Статус після |
|----|--------|----------|----------|------|-------------------|-------------------------------------|--------------|
| BUG-E-01 | GUI-60 | Minor | P3 | TC-038 | New | | |
| BUG-E-02 | F-140 | Normal | P3 | TC-039 | New | | |
| BUG-E-03 | F-80 | — | P3 | TC-034 | Rejected (відкликано, уточнення вимоги) | | |
| BUG-D-01 | F-110 | Major | P3 | TC-024, 041 | Open | | |
| BUG-D-02 | F-110 | Normal | P3 | TC-025 | Open | | |
| BUG-D-03 | F-30, F-110 | Normal | P3 | TC-026 | Open | | |
| BUG-D-04 | U-20 | Minor | P3 | TC-026 | Open | | |
| BUG-D-05 | F-90, GUI-80 | Major | P3 | TC-017, 018, 019, 021, 043 | Open | | |
| BUG-D-06 | F-90, BL-50 | Major | P3 | TC-018 | Open | | |
| BUG-D-07 | BL-50, F-90 | Normal | P3 | TC-019 | Open | | |
| BUG-V-01 | F-20, F-30 | Major | P3 | TC-008 | Open | | |
| BUG-V-02 | GUI-40 | Minor | P3 | TC-013 | Повернуто автору (не підтверджено SRS) | | |

Правило: дефект відтворюється — лишається Open з коментарем «підтверджено на v2, дата»; не відтворюється — Closed (not reproducible).

## 3. Історія змін статусів

| Дата | Дефект | Зміна | Виконавець | Коментар (фактичний результат) |
|------|--------|-------|------------|--------------------------------|
| 2026-12-10 | BUG-M-01 | Fixed → Closed (verified) | Виженко Андрій | `RatingAggregatorTest#weightedAverageRoundedHalfUp` на v2 — Passed (4.75 → 4.8) |
| 2026-12-10 | BUG-M-02 | Fixed → Reopened | Виженко Андрій | `LeadReviewTest#modelWithFourVotesExcluded` на v2 — Failed; модель із 4 голосами потрапляє у Top-N (`MIN_VOTES = 3`, `votes > MIN_VOTES`) |
| 2026-12-10 | BUG-M-03 | Fixed → Closed (verified) | Виженко Андрій | `VoteValidatorTest#sameUserDifferentModelAccepted` на v2 — Passed |
| 2026-12-10 | BUG-M-04 | Fixed → Closed (verified) | Виженко Андрій | `VoteValidatorTest#validRatingAccepted[5]` на v2 — Passed |
| 2026-12-10 | BUG-M-05 | Fixed → Reopened | Виженко Андрій | `LeadReviewTest#emptyCommentRejected` на v2 — Failed у 3 наборах (null, "", "   "); SRS 1.1 BL-50 вимагає відхиляти |
| 2026-12-10 | BUG-M-06 | Fixed → Reopened | Виженко Андрій | `ModelSearchTest#blankQueryReturnsEmpty` на v2 — Failed у 3 наборах; порожній запит повертає 2 моделі |
| 2026-12-10 | BUG-M-07 | Open (без змін) | Виженко Андрій | Тести BL-65 `@Disabled`; нечіткого пошуку в v2 немає; верифікація неможлива |
| 2026-12-10 | BUG-M-08 | Fixed → Closed (verified) | Виженко Андрій | `LeadReviewTest#sortByRatingDescending` на v2 — Passed |
| 2026-12-10 | BUG-M-09 | — → New (регресія v2) | Виженко Андрій | `VoteValidatorTest#stopWordsRejected…[1],[3],[4]` і `#customStopWords`: Passed (v1) → Failed (v2); див. `defects-regression.md` |

Затвердження змін статусів: Керівник тестування (Московський Євгеній), дата: ______
