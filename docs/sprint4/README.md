# Досьє якості v4 — Спринт 4 «Автоматизація: JUnit 5 і Selenium WebDriver»

Продукт «АвтоРейт», модуль `autorate-module` v1.0.0, demo https://buggy.justtestit.org. Еталон — SRS 1.1 від 28.10.2026.
Команда (4 особи): Керівник тестування — Андрій, Тест-аналітик — Євгеній, Інженер з тестування — Вікторія, Скрам-майстер — Дмитро.
Стан на 06.12.2026.

## Зміст

| Файл / папка | Що містить |
|--------------|------------|
| `README.md` | як зібрати, запустити, де звіти, хто що написав |
| `docs/coverage-plan.md` | план покриття вимог (BL-10…BL-80) |
| `docs/traceability-matrix.md` | матриця «BL → тест → дефект → рецензент» |
| `docs/surefire.md` | протокол запуску (Surefire) |
| `docs/surefire-reports/` | текстові звіти Maven (докази виконання тестів) |
| `docs/bug-reports-module.md` | реєстр дефектів модуля v1 (BUG-M-01…08) |
| `docs/ui-scenarios.md` | UI-сценарії: кроки, очікування, локатори |
| `docs/task-board.md` | таблиця розподілу задач, standup |
| `docs/review_sprint4.md` | рецензія 28.11 (історична) |
| `docs/review-ModelSearchTest.md` | статична рецензія `ModelSearchTest` |
| `docs/reviewAndriy.md` | офіційна рецензія керівника (Андрія) на тести Євгенія та UI |
| `docs/review-draft-2026-12-04.md` | чернетка повторної рецензії СМ |
| `docs/retro-sprint4.md`, `docs/demo-script.md`, `docs/blitz-prep.md`, `docs/team-action-list.md` | ретро, демо, бліц, список дій |
| `selenium-ide/` | `.side` та `export/` (сценарій та експорт) |
| `src/test/java/ua/kpi/tzyapz/autorate/` | юніт-тести JUnit 5 |
| `src/test/java/ua/kpi/tzyapz/autorate/ui/` | UI-тести (WebDriver, тег `ui`) |

## Як зібрати і запустити

Вимоги: JDK 17, Maven 3.9, Google Chrome (для UI).

```bash
mvn clean test                       # юніт-тести (UI з тегом "ui" виключені)
mvn test -DexcludedGroups=none       # юніт + UI (Chrome, headless)
mvn test -Dtest=ModelSearchTest      # один клас
mvn test -Dtest=VoteValidatorTest#validRatingAccepted   # один метод
```

Звіти Surefire — `target/surefire-reports/` (`*.txt`, `TEST-*.xml`).

## Статистика (за кодом і `surefire.md`, 04.12.2026)

| Клас | Автор | Методів | Запусків | Очікувані «червоні» |
|------|-------|---------|----------|---------------------|
| `LeadReviewTest` | Андрій | 3 | 5 | 5 (D2, D5×3, D8) |
| `RatingAggregatorTest` | Євгеній | 10 | 13 | 1 (D1) |
| `VoteValidatorTest` | Вікторія | 11 | 22 | 2 (D3, D4) |
| `ModelSearchTest` | Дмитро | 10 | 14 (2 skipped) | 3 (D6) |
| **Разом юніт** | | **34** | **54** | **11** |
| UI: `LoginUiTest`, `LoginNegativeTest`, `VoteUiTest`, `ProfileUiTest` | Андрій, Вікторія | 6 | 6 | за `surefire.md` 4 skipped (немає акаунтів на demo) |

Норматив (4 особи): юніт-тестів ≥16 — 34 ✔; UI-сценаріїв ≥6 — 6 (2 проходять, 4 @Disabled через відсутність акаунтів на demo — потребує динамічної реєстрації у Спринті 5) ✘; дефектів ≥4 із 6 закладених — знайдено 6 з 6 (D1–D4, D6, D8) ✔; ≥3 юніт-тести на особу ✔ (Андрій 3, Євгеній 10, Вікторія 11, Дмитро 10);

## Дефекти

| Bug ID | Заголовок | Вимога | Severity | Тип |
|--------|-----------|--------|----------|-----|
| BUG-M-01 | `average` округлює вниз замість HALF_UP | BL-10 | Major | закладений (D1) |
| BUG-M-02 | `topN` пропускає моделі з 4 голосами | BL-20 | Major | закладений (D2) |
| BUG-M-03 | `validate` перевіряє лише userId, а не пару | BL-30 | Major | закладений (D3) |
| BUG-M-04 | `validate` відхиляє валідну оцінку 5 | BL-40 | Major | закладений (D4) |
| BUG-M-05 | `validate` не відхиляє порожній/null коментар | BL-50 | Major | розбіжність із SRS 1.1 (D5) |
| BUG-M-06 | `search` повертає весь каталог для порожнього запиту | BL-60 | Normal | закладений (D6) |
| BUG-M-07 | немає нечіткого пошуку (Левенштейн ≤ 1) | BL-65 | Minor | зміна вимог, на підтвердженні (D7) |
| BUG-M-08 | `sortByRating` сортує за зростанням | BL-70 | Major | закладений (D8) |

Повні звіти — `docs/bug-reports-module.md`.

## Покриття «BL → тести»

| BL | Правило | Тести | Дефект |
|----|---------|-------|--------|
| BL-10 | Зважене середнє, HALF_UP, межі rating/reputation | `RatingAggregatorTest`: 6 методів | D1 |
| BL-20 | Top-N, поріг ≥5 голосів | `RatingAggregatorTest`: 4; `LeadReviewTest`: 1 | D2 |
| BL-30 | Один голос на пару (user, model) | `VoteValidatorTest`: 2 | D3 |
| BL-40 | Оцінка 1..5 | `VoteValidatorTest`: 2 | D4 |
| BL-50 | Коментар 1..200 | `VoteValidatorTest`: 2; `LeadReviewTest`: 1 (3 запуски) | D5 |
| BL-60 | Пошук за префіксом | `ModelSearchTest`: 5 | D6 |
| BL-65 | Нечіткий пошук | `ModelSearchTest`: 2 `@Disabled` | D7 |
| BL-70 | Сортування за рейтингом | `ModelSearchTest`: 3; `LeadReviewTest`: 1 | D8 |
| BL-80 | Стоп-список | `VoteValidatorTest`: 5 | — |

Не покрито: GUI-90, P-10, P-20, S-10, S-20, U-10, GUI-70 — поза обсягом спринта 4.
