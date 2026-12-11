# Регресійні дефекти v2 — «АвтоРейт», модуль `autorate`

Новий регресійний дефект, знайдений при прогоні v2 (10.12.2026). Формат — як у спринті 3.
Еталон: SRS 1.1 від 28.10.2026. Доказ: `docs/sprint5/surefire-v1/`, `docs/sprint5/surefire-v2/`.

## BUG-M-09: [регресія v2] VoteValidator.containsStopWord не ігнорує регістр (BL-80)

**Severity:** Major **Priority:** P3
**Status:** New
**Linked:** тести `VoteValidatorTest#stopWordsRejectedIgnoringCaseAndPunctuation` (набори [1], [3], [4]) і `VoteValidatorTest#customStopWords`; вимога BL-80
**Reporter:** Виженко Андрій; **Date:** 2026-12-10; **Reviewer:** Московський Євгеній (Керівник), дата — після затвердження

### Description
Правило BL-80 (SRS 1.1): коментар відхиляється з повідомленням «недопустиме слово», якщо містить окреме слово зі стоп-списку, «порівняння без урахування регістру». У версії 1.0.0 це працювало; у версії 2.0.0 стоп-слово, написане повністю або частково великими літерами, більше не розпізнається, і коментар приймається. Це регресія: розробники змінювали `VoteValidator` для виправлення BUG-M-03 і BUG-M-04, а у `containsStopWord` дефекту не було.
Severity Major: фільтр стоп-слів можна обійти зміною регістру, що підриває довіру до коментарів (головна цінність продукту). Priority P3: дефект не блокує виконання інших кейсів.

### Steps to reproduce
1. Взяти модуль `code/modules/autorate/v2` (версія 2.0.0).
2. Виконати `new VoteValidator().validate("u1", "m1", 3, "Це справжній SPAM у коментарі!", List.of())`.
3. Інші вхідні дані, що дають той самий результат: `"Переходьте на сайт Casino, вигравайте!"`, `"Найкраще КАЗИНО онлайн"`; для власного стоп-списку `new VoteValidator(Set.of("реклама", "фейк"))` — коментар `"Суцільна РЕКЛАМА!"`.
4. Або запустити `mvn clean test -Dtest=VoteValidatorTest` і переглянути звіт.

### Actual result
`validate` повертає порожній перелік `[]`; повідомлення «недопустиме слово» немає, голос приймається. У звіті Surefire v2: `Tests run: 22, Failures: 4` — падають `stopWordsRejectedIgnoringCaseAndPunctuation(String)[1]`, `[3]`, `[4]` і `customStopWords` з повідомленням «Очікується повідомлення «недопустиме слово», отримано: []».

### Expected result
`validate` повертає перелік, що містить «недопустиме слово» (BL-80; Javadoc `containsStopWord`: «регістр не враховується»).

### Результат того самого тесту на v1
Passed. Звіт Surefire v1 (06.12.2026): `VoteValidatorTest — Tests run: 22, Failures: 2` (падали лише `sameUserDifferentModelAccepted` і `validRatingAccepted[5]`; тести стоп-слів проходили).

### Ймовірна причина (за аналізом коду)
У v2 `containsStopWord` розбиває коментар на токени без приведення до нижнього регістру, а стоп-слова у конструкторі приводяться до нижнього регістру (`toLowerCase(Locale.ROOT)`), тому токен `SPAM` не збігається зі `spam`. Тест із маленькими літерами (`scam.`) проходить.

### Environment
Модуль `autorate-module` 2.0.0, Maven Surefire; прогін 2026-12-10; виконавець Виженко Андрій; Windows 11.

### Attachments
`docs/sprint5/surefire-v1/ua.kpi.tzyapz.autorate.VoteValidatorTest.txt` (v1, Passed для цих тестів);
`docs/sprint5/surefire-v2/ua.kpi.tzyapz.autorate.VoteValidatorTest.txt` (v2, 4 падіння).

---

# Додаток: тексти коментарів для трекера

Дата прогону v2 — 2026-12-10; виконавець — Виженко Андрій; докази — `docs/sprint5/surefire-v2/`. Статус змінюється після публікації коментаря; Closed/Reopened затверджує Керівник.

| Дефект | Новий статус | Коментар |
|--------|--------------|----------|
| BUG-M-01 (BL-10) | Verified → Closed (verified) | 2026-12-10, Виженко Андрій: `RatingAggregatorTest#weightedAverageRoundedHalfUp` на v2 — Passed (4.75 → 4.8). У v1 — Failed. |
| BUG-M-02 (BL-20) | **Reopened** | 2026-12-10, Виженко Андрій: `LeadReviewTest#modelWithFourVotesExcluded` на v2 — Failed, фактичний результат той самий, що на v1: модель із 4 голосами потрапляє у Top-N (очікується виключення, поріг ≥5). Код v2: `MIN_VOTES = 3`, фільтр `votes > MIN_VOTES`. |
| BUG-M-03 (BL-30) | Verified → Closed (verified) | 2026-12-10, Виженко Андрій: `VoteValidatorTest#sameUserDifferentModelAccepted` на v2 — Passed. У v1 — Failed. |
| BUG-M-04 (BL-40) | Verified → Closed (verified) | 2026-12-10, Виженко Андрій: `VoteValidatorTest#validRatingAccepted[5]` на v2 — Passed (оцінка 5 приймається). У v1 — Failed. |
| BUG-M-05 (BL-50) | **Reopened** | 2026-12-10, Виженко Андрій: `LeadReviewTest#emptyCommentRejected` на v2 — Failed у всіх трьох наборах (null, "", "   "), результат той самий, що на v1: порожній коментар не відхиляється. SRS 1.1 BL-50 вимагає відхиляти. |
| BUG-M-06 (BL-60) | **Reopened** | 2026-12-10, Виженко Андрій: `ModelSearchTest#blankQueryReturnsEmpty` на v2 — Failed у трьох наборах; порожній запит повертає 2 моделі замість порожнього списку, як на v1. |
| BUG-M-07 (BL-65) | Open (не верифіковано) | Тести `fuzzySearchLevenshteinOne` і `shortQueryRequiresExactPrefix` мають `@Disabled`; нечіткого пошуку в коді v2 немає. Вимога потребує підтвердження замовником. |
| BUG-M-08 (BL-70) | Verified → Closed (verified) | 2026-12-10, Виженко Андрій: `LeadReviewTest#sortByRatingDescending` на v2 — Passed. У v1 — Failed. |
| BUG-M-09 (BL-80) | New (регресія v2) | Див. звіт вище. |
