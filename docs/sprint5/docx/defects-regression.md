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

## BUG-D-08: Demo-сайт — клієнтська валідація форми голосування не блокує стоп-слово «casino» (BL-80)

**Severity:** Major | **Priority:** P3  
**Status:** New (оформлено 12.12.2026)  
**Linked:** ручний тест-кейс `TC-020`; вимоги `BL-80`, `F-90`  
**Reporter:** Дегтяр Дмитро (Тест-аналітик); **Date:** 2026-12-12; **Reviewer:** Московський Євгеній (Керівник тестування)

### Description
Згідно з вимогою BL-80 (SRS 1.1), коментар зі словом зі стоп-списку («casino», «spam» тощо) має відхилятися з попередженням «недопустиме слово». Під час повторного прогону TC-020 на demo-стенді у спринті 5 виявлено, що клієнтська форма голосування пропускає коментар зі словом «casino» та відправляє запит на сервер, де він падає з помилкою HTTP 500.

### Steps to reproduce
1. Відкрити вебзастосунок `https://buggy.justtestit.org` та авторизуватися під валідним обліковим записом.
2. Перейти на сторінку будь-якої моделі автомобіля (наприклад, через меню `Overall Rating`).
3. У поле коментаря форми голосування ввести текст `Перевірка стоп-слова casino` та натиснути кнопку **«Vote!»**.

### Actual result
Клієнтська валідація не відхиляє коментар; браузер надсилає запит `POST /models/{id}/vote`, який повертає серверну помилку `HTTP 500 Internal Server Error` замість повідомлення про порушення правил модерації.

### Expected result
Система блокує збереження голосу та виводить зрозуміле повідомлення про наявність недопустимого слова в коментарі (`BL-80`, `F-90`).

### Environment
Вебзастосунок «АвтоРейт» (`https://buggy.justtestit.org`), Google Chrome, Windows 11; виконавець Дегтяр Дмитро, 12.12.2026.

---

## BUG-D-09: Demo-сайт — сервер блокує вхід після автоматичної реєстрації нових тестових користувачів (TimeoutException)

**Severity:** Major | **Priority:** P3  
**Status:** New (виявлено під час UI-регресії v2, 15.12.2026)  
**Linked:** UI-автотести `LoginUiTest#successfulLoginShowsGreeting`, `ProfileUiTest#ageAboveMaxRejected`, `ProfileUiTest#phoneWithoutPrefixRejected`, `VoteUiTest#successfulVoteIncrementsCounter`, `VoteUiTest#emptyCommentVoteRejected` (`AT-58…AT-62`); вимоги `F-10`, `F-40`, `GUI-30`  
**Reporter:** Виженко Андрій (Інженер з тестування); **Date:** 2026-12-15; **Reviewer:** Московський Євгеній (Керівник тестування)

### Description
Під час повного прогону UI-тестів WebDriver (`mvn test -DexcludedGroups=none`) після зняття `@Disabled` усі 5 сценаріїв, які створюють нового користувача через `DemoUser.register()` і виконують вхід у систему, падають із `TimeoutException` на кроці очікування кнопки `Logout` (15 с). Статичні акаунти спринта 3 були видалені постачальником demo-стенду, а автоматична реєстрація нових акаунтів через Selenium не завершується активною сесією.

### Steps to reproduce
1. Перейти в папку `docs/sprint5` та виконати `mvn clean test -DexcludedGroups=none`.
2. Спостерігати виконання `LoginUiTest`, `ProfileUiTest` та `VoteUiTest` у браузері Google Chrome (headless).

### Actual result
Усі 5 тестів (`AT-58…AT-62`) завершуються з помилкою `org.openqa.selenium.TimeoutException: Expected condition failed: waiting for visibility of element located by By.xpath: //button[contains(text(),'Logout')]`.

### Expected result
Після успішної реєстрації нового користувача вхід у систему відкриває авторизовану сесію з відображенням привітання `Hi, <Ім'я>` та кнопки `Logout` (`F-40`, `GUI-30`).

### Environment
Вебзастосунок `https://buggy.justtestit.org`, Selenium WebDriver 4.21.0, Google Chrome 159, Windows 11; виконавець Виженко Андрій, 15.12.2026.

---

## BUG-D-10: Demo-сайт — колізія статичного логіна `T3_user_reg01` у спільній базі тестового середовища (UsernameExistsException)

**Severity:** Minor | **Priority:** P3  
**Status:** Open (оформлено 16.12.2026)  
**Linked:** ручний тест-кейс `TC-002`; вимоги `F-20`, `F-30`  
**Reporter:** Черкасова Вікторія (Скрам-майстер); **Date:** 2026-12-13; **Reviewer:** Московський Євгеній (Керівник тестування)

### Description
Під час повторного виконання реєстрації на спільному demo-стенді (спринт 5) із використанням фіксованого логіна `T3_user_reg01` зі спринта 3 система відхиляє створення облікового запису, оскільки запис із таким іменем зберігся у базі середовища з попереднього етапу тестування.

### Steps to reproduce
1. Відкрити сторінку реєстрації `https://buggy.justtestit.org/register`.
2. Заповнити поле `Login` значенням `T3_user_reg01`, ввести ім'я, прізвище та валідний пароль `User1234` (8 символів) і натиснути **«Register»**.

### Actual result
Реєстрація завершується помилкою `UsernameExistsException: User already exists` (`TC-002_register_T3_user_reg01.png`).

### Expected result
Для перевірки позитивного сценарію реєстрації середовище або тестовий набір має забезпечувати унікальність облікового запису (схема `T3_reg_<ДДММ-N>`), після чого відображається «Registration is successful» (`F-20`, `F-30`).

### Environment
Вебзастосунок «АвтоРейт» (`https://buggy.justtestit.org`), Google Chrome, Windows 11; виконавець Черкасова Вікторія, 13.12.2026.

---

## BUG-D-11: Demo-сайт — реєстрація відхиляє валідний пароль без великої літери всупереч SRS 1.1 (InvalidPasswordException)

**Severity:** Normal | **Priority:** P3  
**Status:** Open (оформлено 16.12.2026)  
**Linked:** ручний тест-кейс `TC-007`; вимоги `F-30`, `F-20`  
**Reporter:** Черкасова Вікторія (Скрам-майстер); **Date:** 2026-12-13; **Reviewer:** Московський Євгеній (Керівник тестування)

### Description
Згідно з вимогою `F-30` (SRS 1.1), пароль користувача має містити від 8 до 64 символів і включати щонайменше одну літеру та одну цифру (обов'язкова наявність великої літери не вимагається). На demo-стенді політика безпеки AWS Cognito відхиляє пароль `password123` через відсутність символу верхнього регістру.

### Steps to reproduce
1. Відкрити сторінку реєстрації `https://buggy.justtestit.org/register`.
2. Ввести унікальний `Login`, заповнити поля `First Name` і `Last Name`.
3. У поля `Password` та `Confirm Password` ввести `password123` і натиснути **«Register»**.

### Actual result
Система блокує реєстрацію з повідомленням `InvalidPasswordException: Password did not conform with policy: Password must have uppercase characters` (`TC-007_pwd_simple_uppercase_error.png`).

### Expected result
Реєстрація з паролем `password123` (11 символів, містить літери та цифри) завершується успішно з повідомленням «Registration is successful» (`F-30`).

### Environment
Вебзастосунок «АвтоРейт» (`https://buggy.justtestit.org`), Google Chrome, Windows 11; виконавець Черкасова Вікторія, 13.12.2026.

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
| BUG-M-07 (BL-65) | **Reopened** | 2026-12-15, Виженко Андрій: знято `@Disabled`; `ModelSearchTest#fuzzySearchLevenshteinOne` на v2 — Failed (очікується 1 модель, отримано 0), `shortQueryRequiresExactPrefix` — Passed. Нечіткого пошуку в коді v2 немає. |
| BUG-M-08 (BL-70) | Verified → Closed (verified) | 2026-12-10, Виженко Андрій: `LeadReviewTest#sortByRatingDescending` на v2 — Passed. У v1 — Failed. |
| BUG-M-09 (BL-80) | New (регресія v2) | Див. звіт вище. |
| BUG-D-08 (BL-80) | New | 2026-12-12, Дегтяр Дмитро: під час прогону TC-020 клієнтська валідація пропустила стоп-слово «casino», сервер повернув HTTP 500. |
| BUG-D-09 (F-40) | New | 2026-12-15, Виженко Андрій: після зняття `@Disabled` 5 UI-тестів WebDriver (`AT-58…AT-62`) впали з `TimeoutException` на кроці очікування кнопки `Logout`. |
