# Таблиця розподілу задач — Спринт 4 (оновлено 04.12.2026)

Продукт «АвтоРейт», `autorate-module` v1.0.0, demo https://buggy.justtestit.org. Еталон — SRS 1.1.

| ПІБ | Роль |
|---|---|
| Виженко Андрій | Керівник тестування (КТ) |
| Московський Євгеній | Тест-аналітик (ТА) |
| Черкасова Вікторія | Інженер з тестування (ІТ) |
| Дегтяр Дмитро | Скрам-майстер / рецензент (СМ) |

| # | Задача | Виконавець | Артефакт | Статус | Що блокує / що лишилось |
|---|---|---|---|---|---|
| 1 | План покриття, розподіл тестів | Андрій | `coverage-plan.md`, ця таблиця | in progress | `coverage-plan.md` відсутній в архіві |
| 2 | Репозиторій, `.gitignore`, збірка | Вікторія | `pom.xml`, `.gitignore` | in review | `.gitignore` додано в архів |
| 3 | Матриця BL → тести | Євгеній | `traceability-matrix.md` | in review | позначки рецензентів лише після реальної рецензії; TC-010 |
| 4 | Перелік UI-сценаріїв | Євгеній | `ui-scenarios.md` | in review | лапки виправлено; локатори звірити з DOM; TC-010 |
| 5 | Юніт-тести `RatingAggregator` | Євгеній | `RatingAggregatorTest.java` | in review | потрібне підтвердження прогоном Maven |
| 6 | Юніт-тести `VoteValidator` | Вікторія | `VoteValidatorTest.java` | done | |
| 7 | Юніт-тести `ModelSearch` | Дмитро | `ModelSearchTest.java` | in review | правки за рецензією внесено; погодження Євгенія; реальний прогін |
| 8 | ≥3 юніт-тести КТ | Андрій | `LeadReviewTest.java` | in review | D5 параметризовано; підтвердження СМ |
| 9 | Selenium IDE: `.side` + експорт | Вікторія | `selenium-ide/` | **todo (прострочено)** | не створено |
| 10 | WebDriver-тести ≥6, стабільні | Вікторія, Андрій | `ui/*.java` | in progress | 4 з 6 падають; TC-010 ≠ `loginFormIsDisplayed` |
| 11 | Звіти про дефекти модуля | уся команда | `bug-reports-module.md`, Issues | in review | M-01 додано; Issues і рецензенти |
| 12 | Code review тест-класів | Дмитро | `review-draft-2026-12-04.md` | in review | підтвердження СМ |
| 13 | Перевірка звітів про дефекти | Дмитро | `consistency-check-2026-12-04.md` | in progress | пп. 7–9 |
| 14 | Прогін `mvn clean test` / `-DexcludedGroups=none`, протокол | Андрій | `surefire-summary.md` | in progress | дата й вкладення |
| 15 | README, сценарій демо | Андрій | `README.md`, `demo-script.md` | in progress | `login.side`, «8 дефектів» |
| 16 | Standup, таблиця, бліц, ретро | Дмитро | `task-board.md`, `retro-sprint4.md`, `blitz-prep.md` | in progress | ретро — на занятті |
| 17 | Репетиція демо (10 хв) | усі | — | todo | |

Статуси: todo → in progress → in review → done.

## Standup
| Дата | Андрій | Євгеній | Вікторія | Дмитро |
|---|---|---|---|---|
| 30.11 | | | | Зроблено: `ModelSearchTest`, BUG-M-06/07, рецензія v2, бліц/ретро |
| 04.12 | | | | Зроблено: правки `ModelSearchTest`, перевірка узгодженості, чернетка рецензії. Роблю: реальний прогін, Issues. Блокує: погодження Євгенія, `.side` |
