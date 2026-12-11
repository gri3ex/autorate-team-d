# Реєстр дефектів модуля `autorate-module` v1.0.0 — Спринт 4

Еталон — SRS 1.1 від 28.10.2026. Дублюються в GitHub Issues з мітками `bug`, `module`, `sprint:4`, `status:new`.
Рецензенти: Виженко Андрій, Дегтяр Дмитро.

---

## BUG-M-01: `RatingAggregator.average` округлює вниз замість HALF_UP (BL-10)

- **Серйозність (Severity):** Major **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=RatingAggregatorTest#weightedAverageRoundedHalfUp`
- **Пов'язані вимога та тест:** BL-10 (SRS 1.1) / `RatingAggregatorTest.weightedAverageRoundedHalfUp`
- **Автор:** Московський Євгеній; **Дата:** 04.12.2026; **Рецензент:** Виженко Андрій; **Статус:** New

### Опис
За вимогою **BL-10** (SRS 1.1) результат округлюється до 0,1 за правилом HALF_UP. У коді `RatingAggregator.average` використовується `RoundingMode.DOWN`.

### Кроки відтворення
1. Створити `RatingAggregator aggregator = new RatingAggregator();`.
2. Викликати `aggregator.average(votes)`, де `votes` — чотири голоси `new Vote("u1", "m1", rating, reputation, "Good car")` із парами (оцінка, репутація): (5,1), (5,1), (5,1), (4,1).
3. Те саме виконує тест `RatingAggregatorTest.weightedAverageRoundedHalfUp`: `mvn test -Dtest=RatingAggregatorTest#weightedAverageRoundedHalfUp`.

### Фактичний результат
`expected: <4.8> but was: <4.7>`.

### Очікуваний результат
4.8.

---

## BUG-M-02: `RatingAggregator.topN` пропускає моделі з 4 голосами (BL-20)

- **Серйозність (Severity):** Major **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=LeadReviewTest#modelWithFourVotesExcluded`
- **Пов'язані вимога та тест:** BL-20, F-130 (SRS 1.1) / `LeadReviewTest.modelWithFourVotesExcluded`
- **Автор:** Виженко Андрій (Керівник); **Дата:** 27.11.2026; **Рецензент:** Дегтяр Дмитро; **Статус:** New

### Опис
За вимогою **BL-20** модель отримує ранг лише за наявності **≥5 голосів**. У коді `RatingAggregator` константа `MIN_VOTES = 3` і фільтр `votes > MIN_VOTES`, тому модель із 4 голосами помилково потрапляє до Top-N.

### Кроки відтворення
1. Створити `RatingAggregator aggregator = new RatingAggregator();`.
2. Викликати `aggregator.topN(List.of(new CarModel("A", "B", 4.5, 4)), 10)` — одна модель із 4 голосами, n = 10.
3. Те саме виконує тест `LeadReviewTest.modelWithFourVotesExcluded`: `mvn test -Dtest=LeadReviewTest#modelWithFourVotesExcluded`.

### Фактичний результат
Повертається список із 1 моделі (модель із 4 голосами).

### Очікуваний результат
Порожній список (модель із 4 голосами не має рангу).

---

## BUG-M-03: `VoteValidator.validate` відхиляє голос користувача за іншу модель, якщо він уже голосував за будь-яку модель (BL-30)

- **Серйозність (Severity):** Major **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=VoteValidatorTest#sameUserDifferentModelAccepted`
- **Пов'язані вимога та тест:** BL-30 (SRS 1.1) / `VoteValidatorTest.sameUserDifferentModelAccepted`
- **Автор:** Вікторія Черкасова; **Дата:** 26.11.2026; **Рецензент:** Виженко Андрій; **Статус:** New

### Опис
За вимогою **BL-30** голос відхиляється лише тоді, коли серед `existingVotes` вже є запис із тією самою парою `(userId, modelId)`. У коді перевірка виконується лише за `vote.userId().equals(userId)` без порівняння `modelId`.

### Кроки відтворення
1. Створити `VoteValidator validator = new VoteValidator();`.
2. Підготувати `existingVotes = List.of(new Vote("u1", "m1", 5, 1, "Перший голос за модель m1"))`.
3. Викликати `validator.validate("u1", "m2", 4, "Голос за іншу модель m2", existingVotes)` — той самий користувач, інша модель.
4. Те саме виконує тест `VoteValidatorTest.sameUserDifferentModelAccepted`: `mvn test -Dtest=VoteValidatorTest#sameUserDifferentModelAccepted`.

### Фактичний результат
Метод повертає `["повторний голос"]`, відхиляючи голос за нову модель.

### Очікуваний результат
Порожній перелік `[]` (голос приймається).

---

## BUG-M-04: `VoteValidator.validate` відхиляє валідну верхню граничну оцінку `rating = 5` (BL-40)

- **Серйозність (Severity):** Major **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=VoteValidatorTest#validRatingAccepted`
- **Пов'язані вимога та тест:** BL-40 (SRS 1.1) / `VoteValidatorTest.validRatingAccepted`
- **Автор:** Вікторія Черкасова; **Дата:** 26.11.2026; **Рецензент:** Виженко Андрій; **Статус:** New

### Опис
За вимогою **BL-40** оцінка `rating` — ціле число від 1 до 5 включно. У коді перевірку меж записано як `rating < 1 || rating >= 5` замість `rating < 1 || rating > 5`, тому оцінка 5 відхиляється.

### Кроки відтворення
1. Запустити `mvn test -Dtest=VoteValidatorTest#validRatingAccepted`.

### Фактичний результат
Для `rating = 5` метод повертає `["оцінка поза межами 1..5"]`.

### Очікуваний результат
Порожній перелік `[]` (голос приймається).

---

## BUG-M-05: `VoteValidator.validate` не відхиляє порожній/null коментар (BL-50)

- **Серйозність (Severity):** Major **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=LeadReviewTest#emptyCommentRejected`
- **Пов'язані вимога та тест:** BL-50 (SRS 1.1) / `LeadReviewTest.emptyCommentRejected`
- **Автор:** Виженко Андрій (Керівник); **Дата:** 27.11.2026; **Рецензент:** Дегтяр Дмитро; **Статус:** New

### Опис
За вимогою **BL-50** коментар — від 1 до 200 символів. Порожній, null або з пробілів відхиляється. Код перевіряє лише `length() > 200`, але не перевіряє наявність тексту.

### Кроки відтворення
1. Запустити `mvn test -Dtest=LeadReviewTest#emptyCommentRejected`.

### Фактичний результат
Повертається порожній список `[]`.

### Очікуваний результат
Повертається список `["коментар порожній"]`.

---

## BUG-M-06: `ModelSearch.search` повертає весь каталог для null, порожнього та пробільного запиту замість порожнього результату (BL-60)

- **Серйозність (Severity):** Normal **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=ModelSearchTest#blankQueryReturnsEmpty`
- **Пов'язані вимога та тест:** BL-60 (SRS 1.1) / `ModelSearchTest.blankQueryReturnsEmpty`
- **Автор:** Дегтяр Дмитро; **Дата:** 28.11.2026; **Рецензент:** Виженко Андрій; **Статус:** New

### Опис
За вимогою **BL-60** порожній або пробільний запит дає порожній результат. У методі `ModelSearch.search` для `query == null || query.isBlank()` повертається `new ArrayList<>(models)`, тобто весь каталог.

### Кроки відтворення
1. Створити `ModelSearch search = new ModelSearch();` і каталог `List.of(new CarModel("Lamborghini", "Diablo", 4.6, 12), new CarModel("Ferrari", "F40", 4.2, 8))`.
2. Викликати `search.search(query, catalog)` для кожного `query`: `null`, `""`, `"   "`.
3. Те саме виконує тест `ModelSearchTest.blankQueryReturnsEmpty` (3 набори): `mvn test -Dtest=ModelSearchTest#blankQueryReturnsEmpty`.

### Фактичний результат
Для трьох запитів метод повертає список із 2 моделей (весь каталог).

### Очікуваний результат
Для трьох запитів метод повертає порожній список (`size() == 0`).

---

## BUG-M-07: `ModelSearch` не реалізує нечіткий пошук із відстанню Левенштейна ≤ 1 (BL-65) — потребує підтвердження

- **Серйозність (Severity):** Minor **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0 (тест `@Disabled`)
- **Пов'язані вимога та тест:** BL-65 (SRS 1.1) / `ModelSearchTest.fuzzySearchLevenshteinOne`
- **Автор:** Дегтяр Дмитро; **Дата:** 28.11.2026; **Рецензент:** Московський Євгеній; **Статус:** New (на підтвердження)

### Опис
BL-65 додано в SRS 1.1. Модуль v1 написано за SRS 1.0, тому нечіткого пошуку немає, лише точний префікс.

### Кроки відтворення
1. Тимчасово прибрати `@Disabled` з `fuzzySearchLevenshteinOne` і запустити тест.

### Фактичний результат
Метод повертає порожній список (запит «lamborgini» не є префіксом).

### Очікуваний результат
За вимогою **BL-65** метод повертає список із однією моделлю Lamborghini Diablo.

---

## BUG-M-08: `ModelSearch.sortByRating` сортує за зростанням замість спадання (BL-70)

- **Серйозність (Severity):** Major **Пріоритет (Priority):** P3
- **Середовище:** `autorate-module` v1.0.0, команда запуску: `mvn test -Dtest=LeadReviewTest#sortByRatingDescending`
- **Пов'язані вимога та тест:** BL-70 (SRS 1.1) / `LeadReviewTest.sortByRatingDescending`
- **Автор:** Виженко Андрій (Керівник); **Дата:** 27.11.2026; **Рецензент:** Дегтяр Дмитро; **Статус:** New

### Опис
За вимогою **BL-70** моделі мають сортуватися за рейтингом за спаданням. У коді відсутній виклик `.reversed()`.

### Кроки відтворення
1. Запустити `mvn test -Dtest=LeadReviewTest#sortByRatingDescending`.

### Фактичний результат
Сортування за зростанням (3.0, 4.0, 4.5, 5.0).

### Очікуваний результат
Сортування за спаданням (5.0, 4.5, 4.0, 3.0).