#!/bin/sh
# Створює issues зі звітів BUG-E-01…03. Потрібні gh CLI і gh auth login; запускати з кореня репозиторію.
# Знімки з attachments/ додайте до issue вручну (перетягнути у коментар).
gh issue create --title "BUG-E-01: Навігацію рейтингу вирівняно праворуч замість центру (GUI-60)" --body-file docs/sprint3/issues/BUG-E-01.md --label "status:new,sprint:3,severity:minor,priority:P3"
gh issue create --title "BUG-E-02: Кнопка » дозволяє відкрити порожню page 6 of 5 (F-140)" --body-file docs/sprint3/issues/BUG-E-02.md --label "status:new,sprint:3,severity:normal,priority:P2"
gh issue create --title "BUG-E-03: У коментарях моделі Diablo не відображаються автори (F-80)" --body-file docs/sprint3/issues/BUG-E-03.md --label "status:new,sprint:3,severity:minor,priority:P2"

# Дефекти Дегтяра Дмитра
gh issue create --title "BUG-D-01: Профіль: Age 120 відхиляється, максимум 95 замість 120 (F-110)" --body-file docs/sprint3/issues/BUG-D-01.md --label "status:new,sprint:3,severity:major,priority:P3"
gh issue create --title "BUG-D-02: Профіль: Phone 050123456 без +380 приймається і зберігається (F-110)" --body-file docs/sprint3/issues/BUG-D-02.md --label "status:new,sprint:3,severity:normal,priority:P3"
gh issue create --title "BUG-D-03: Зміна пароля: пароль із літер і цифр відхиляється, сайт вимагає символ (F-30)" --body-file docs/sprint3/issues/BUG-D-03.md --label "status:new,sprint:3,severity:normal,priority:P3"
gh issue create --title "BUG-D-04: Зміна пароля: повідомлення про помилку містить назву внутрішнього класу InvalidPasswordException" --body-file docs/sprint3/issues/BUG-D-04.md --label "status:new,sprint:3,severity:minor,priority:P3"

# Дефекти Вікторії Черкасової
gh issue create --title "BUG-V-01: Реєстрація: пароль із 64 символів відхиляється з повідомленням «password is too long» (F-30)" --body-file docs/sprint3/issues/BUG-V-01.md --label "status:new,sprint:3,severity:major,priority:P3"
gh issue create --title "BUG-V-02: Вхід: порожні поля Login і Password показують нативну підказку браузера замість виділення полів і повідомлення (GUI-40)" --body-file docs/sprint3/issues/BUG-V-02.md --label "status:new,sprint:3,severity:minor,priority:P3"
