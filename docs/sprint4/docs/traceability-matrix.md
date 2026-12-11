# Матриця простежуваності «BL → тест → дефект» — Спринт 4

Модуль `autorate-module` v1.0.0. Еталон — SRS 1.1.
Кожен рядок: вимога BL → тест-клас → тест-метод → дефект коду → Issue → рецензент.

## Юніт-тести

| BL | Правило (скорочено) | Тест-клас | Тест-метод | Дефект v1 | Issue | Автор | Рецензент | Дата | PR |
|----|---------------------|-----------|------------|-----------|-------|-------|-----------|------|----|
| BL-10 | Зважене середнє | `RatingAggregatorTest` | `weightedAverage` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-10 | Порожній список → 0.0 | `RatingAggregatorTest` | `emptyVotesReturnsZero` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-10 | Один голос | `RatingAggregatorTest` | `singleVoteReturnsItsRating` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-10 | Округлення HALF_UP | `RatingAggregatorTest` | `weightedAverageRoundedHalfUp` | **D1** | `BUG-M-01` | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-10 | rating поза 1..5 | `RatingAggregatorTest` | `invalidRatingThrows` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-10 | reputation поза 1..3 | `RatingAggregatorTest` | `invalidReputationThrows` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-20 | n ≤ 0 | `RatingAggregatorTest` | `nonPositiveNReturnsEmpty` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-20 | Модель із 4 голосами | `LeadReviewTest` | `modelWithFourVotesExcluded` | **D2** | `BUG-M-02` | Виженко Андрій | Дегтяр Дмитро: очікує повторної рецензії |  |  |
| BL-20 | Модель із 5 голосами | `RatingAggregatorTest` | `modelWithFiveVotesIncluded` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-20 | Рівні рейтинги | `RatingAggregatorTest` | `equalRatingsSortedByFullNameIgnoringCase` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-20 | Top-N за спаданням рейтингу | `RatingAggregatorTest` | `topNOrdersByRatingDescending` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії | | |
| BL-20 | Top-N не більше n моделей | `RatingAggregatorTest` | `topNReturnsAtMostNBestModels` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії | | |
| BL-20 | models = null | `RatingAggregatorTest` | `nullModelsThrows` | — | — | Московський Євгеній | Дегтяр Дмитро: очікує рецензії |  |  |
| BL-30 | Повторний голос | `VoteValidatorTest` | `duplicateVoteSameUserSameModelRejected` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-30 | Той самий user, інша модель | `VoteValidatorTest` | `sameUserDifferentModelAccepted` | **D3** | `BUG-M-03` | Черкасова Вікторія | Дегтяр Дмитро | 28.11.2026 |  |
| BL-40 | rating 0, 6, -1 | `VoteValidatorTest` | `ratingOutOfBoundsRejected` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-40 | rating 1..5 | `VoteValidatorTest` | `validRatingAccepted` | **D4** | `BUG-M-04` | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-50 | Порожній/null/пробільний коментар | `LeadReviewTest` | `emptyCommentRejected` | **D5** | `BUG-M-05` | Виженко Андрій | Дегтяр Дмитро: очікує повторної рецензії |  |  |
| BL-50 | 200 символів | `VoteValidatorTest` | `commentLengthBoundaries` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-50 | 201 символ | `VoteValidatorTest` | `commentLengthBoundaries` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-50 | 1 символ | `VoteValidatorTest` | `singleCharCommentAccepted` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-60 | Префікс марки | `ModelSearchTest` | `searchByMakePrefixIgnoringCase` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-60 | Префікс моделі | `ModelSearchTest` | `searchByModelPrefix` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-60 | Порожній запит | `ModelSearchTest` | `blankQueryReturnsEmpty` | **D6** | `BUG-M-06` | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-60 | Порядок вхідного списку | `ModelSearchTest` | `resultOrderMatchesInputOrder` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-60 | models = null | `ModelSearchTest` | `searchNullModelsThrows` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-65 | Левенштейн ≤1 | `ModelSearchTest` | `fuzzySearchLevenshteinOne` | **D7** | `BUG-M-07` | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-65 | Короткий запит | `ModelSearchTest` | `shortQueryRequiresExactPrefix` | **D7** | `BUG-M-07` | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-70 | Сортування за спаданням | `LeadReviewTest` | `sortByRatingDescending` | **D8** | `BUG-M-08` | Виженко Андрій | Дегтяр Дмитро: очікує повторної рецензії |  |  |
| BL-70 | Рівні рейтинги | `ModelSearchTest` | `equalRatingsSortedByFullName` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-70 | Вхідний список не змінюється | `ModelSearchTest` | `inputListNotMutated` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-70 | models = null | `ModelSearchTest` | `sortByRatingNullModelsThrows` | — | — | Дегтяр Дмитро | Московський Євгеній: очікує погодження |  |  |
| BL-80 | Стоп-слова | `VoteValidatorTest` | `stopWordsRejectedIgnoringCaseAndPunctuation` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-80 | «spammer» — не стоп-слово | `VoteValidatorTest` | `stopWordAsSubstringNotRejected` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-80 | Власний стоп-список | `VoteValidatorTest` | `customStopWords` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-80 | existingVotes = null | `VoteValidatorTest` | `nullExistingVotesThrows` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |
| BL-80 | Емодзі | `VoteValidatorTest` | `emojiCommentDoesNotThrow` | — | — | Черкасова Вікторія | Виженко Андрій | 27.11.2026 |  |

## UI-тести

| TC-ID | Що перевіряємо | Тест-клас | Тест-метод | Дефект demo | Issue | Автор | Рецензент | Дата | PR |
|-------|----------------|-----------|------------|-------------|-------|-------|-----------|------|----|
| TC-010 | Успішний вхід: привітання, Profile, Logout, вихід (GUI-10, GUI-30) | `ui/LoginUiTest` | `successfulLoginShowsGreeting` | — | — | Виженко Андрій | Черкасова Вікторія: очікує рецензії (рецензент ≠ автор) |  |  |
| TC-011 | Невірний пароль | `ui/LoginNegativeTest` | `wrongPasswordShowsError` | — | — | Черкасова Вікторія | Дегтяр Дмитро: очікує повторної рецензії |  |  |
| TC-017 | Голосування з Rating+Comment | `ui/VoteUiTest` | `successfulVoteIncrementsCounter` | demo: BUG-D-05 (немає Rating) | — | Черкасова Вікторія | Дегтяр Дмитро: повернуто 28.11.2026; правки внесено 08.12.2026, очікує повторної рецензії |  |  |
| TC-018 | Голосування без коментаря | `ui/VoteUiTest` | `emptyCommentVoteRejected` | demo: BUG-D-06 (голос зараховується) | — | Черкасова Вікторія | Дегтяр Дмитро: повернуто 28.11.2026; правки внесено 08.12.2026, очікує повторної рецензії |  |  |
| TC-024 | Профіль: Age 121 | `ui/ProfileUiTest` | `ageAboveMaxRejected` | demo: BUG-D-01 (повідомлення 0–95) | — | Черкасова Вікторія | Дегтяр Дмитро: повернуто 28.11.2026; правки внесено 08.12.2026, очікує повторної рецензії |  |  |
| TC-025 | Профіль: Phone без +380 | `ui/ProfileUiTest` | `phoneWithoutPrefixRejected` | demo: BUG-D-02 (Phone зберігається) | — | Черкасова Вікторія | Дегтяр Дмитро: повернуто 28.11.2026; правки внесено 08.12.2026, очікує повторної рецензії |  |  |

## Підсумок дефектів

| Дефект | Вимога | Тест-метод | Issue | Severity | Priority | Автор тесту |
|--------|--------|------------|-------|----------|----------|-------------|
| D1 | BL-10 | `weightedAverageRoundedHalfUp` | `BUG-M-01` | Major | P3 | Московський Євгеній |
| D2 | BL-20 | `modelWithFourVotesExcluded` | `BUG-M-02` | Major | P3 | Виженко Андрій |
| D3 | BL-30 | `sameUserDifferentModelAccepted` | `BUG-M-03` | Major | P3 | Черкасова Вікторія |
| D4 | BL-40 | `validRatingAccepted[5]` | `BUG-M-04` | Major | P3 | Черкасова Вікторія |
| D5 | BL-50 | `emptyCommentRejected` | `BUG-M-05` | Major | P3 | Виженко Андрій |
| D6 | BL-60 | `blankQueryReturnsEmpty` | `BUG-M-06` | Normal | P3 | Дегтяр Дмитро |
| D7 | BL-65 | `fuzzySearchLevenshteinOne` | `BUG-M-07` | Minor | P3 | Дегтяр Дмитро |
| D8 | BL-70 | `sortByRatingDescending` | `BUG-M-08` | Major | P3 | Виженко Андрій |

## Примітки

Позначки рецензента ставляться лише після реальної рецензії (запис у `review-*.md` або схвалений PR) особою, яка не є автором класу. Рядок «очікує» означає, що рецензії ще немає; `reviewAndrii.md` як рецензію не враховано (рецензент співпадав з автором `LoginUiTest`, зауваження не закрито).
