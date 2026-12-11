# UI-сценарії — Спринт 4

Автор: Московський Євгеній (ТА). Demo: https://buggy.justtestit.org. Еталон: SRS 1.1 і кейси спринта 3 (`docs/sprint3/test-cases.xlsx`). Документ відповідає коду в `src/test/java/ua/kpi/tzyapz/autorate/ui/` станом на 08.12.2026. Це план, не протокол виконання.

Передумови: нова сесія браузера на кожен тест; `DemoUser.register(...)` створює користувача (логін `T4_<мілісекунди>`, ім'я «Іван», пароль `Passw0rd!1`) через `/register`, тому тести не залежать від акаунтів `T3_*` (постачальник demo їх видаляє), а голос за модель подається один раз (F-100). Очікування — лише `WebDriverWait`. Локатори реєстрації, поля коментаря й профілю звіряються в DevTools під час першого запуску.

| TC-ID | Тест-метод | Кроки (за кейсом) | Очікуваний результат (за кейсом) | Дефект demo |
|-------|------------|-------------------|----------------------------------|-------------|
| TC-010 | `LoginUiTest.successfulLoginShowsGreeting` | 1. Головна. 2–3. Ввести логін і пароль. 4. Login. 5. Logout | У верхній панелі Login, Password, кнопки Login і Register (GUI-10); логін текстом, пароль замасковано; «Hi, Іван», Profile, Logout (GUI-30); після виходу знову поля входу | — |
| TC-011 | `LoginNegativeTest.wrongPasswordShowsError` | Існуючий логін + пароль WrongPass9; Login | Вхід не виконано; «Invalid username/password» (U-20); Hi/Profile/Logout немає | — |
| TC-017 | `VoteUiTest.successfulVoteIncrementsCounter` | Вхід; модель Lamborghini Diablo (Overall Rating → Diablo); зафіксувати Votes (N); список Rating (1–5); Rating 5; Comment «Чудовий класичний суперкар»; Vote! | «Thank you for your vote!»; Votes = N+1; у таблиці рядок з автором і текстом (F-90); список Rating має варіанти 1–5 (BL-40, GUI-80) | BUG-D-05 (немає Rating) |
| TC-018 | `VoteUiTest.emptyCommentVoteRejected` | Вхід; модель Bugatti Chiron (Overall Rating, перехід по сторінках `»`); Votes (N); Rating 4; Comment порожній; Vote! | Голос не зараховано: Votes = N, нового рядка немає, є повідомлення про помилку (F-90, BL-50) | BUG-D-06, BUG-D-05 |
| TC-024 | `ProfileUiTest.ageAboveMaxRejected` | Вхід; Profile (URL містить /profile); Age порожній; ввести 121; Save; F5 | Профіль не збережено, «The profile has been saved successful» немає; повідомлення про діапазон 0–120 (F-110); після F5 значення 121 немає | BUG-D-01 (повідомлення про діапазон 0–95) |
| TC-025 | `ProfileUiTest.phoneWithoutPrefixRejected` | Вхід; Profile; Phone порожній; ввести 050123456; Save; F5 | Профіль не збережено, повідомлення про збереження немає; повідомлення про формат (+380 і 9 цифр); після F5 номера немає | BUG-D-02 (Phone зберігається) |

Локатори спільні: верхня панель — `name=login`, `name=password`, `button.btn.btn-success`, `//button[contains(text(),'Logout')]`; привітання — `//*[contains(normalize-space(text()),'Hi,')]`; лічильник — `h4 strong` у блоці Votes; список Rating — `select`; повідомлення — за текстом «Thank you for your vote!» і `div.alert-danger`. Відсутність акаунта чи моделі — проблема передумов, а не підтвердження дефекту.
