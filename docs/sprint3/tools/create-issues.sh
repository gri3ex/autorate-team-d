#!/bin/sh
# Створює issues зі звітів у docs/sprint3/issues/. Потрібні gh CLI і gh auth login; запускати з кореня репозиторію.
# Спочатку: sh docs/sprint3/tools/create-labels.sh
# Знімки з attachments/ додайте до issue вручну (перетягнути у коментар).
# BUG-E-03 не створюється: Status Rejected (передано на уточнення вимоги), див. bug-reports.md.
gh issue create --title "BUG-E-01: Навігацію рейтингу вирівняно праворуч замість центру (GUI-60)" --body-file docs/sprint3/issues/BUG-E-01.md --label "status:new,sprint:3,severity:minor,priority:P3"
gh issue create --title "BUG-E-02: Кнопка » дозволяє відкрити порожню сторінку після останньої (F-140)" --body-file docs/sprint3/issues/BUG-E-02.md --label "status:new,sprint:3,severity:normal,priority:P3"
gh issue create --title "BUG-D-01: Профіль: Age 120 відхиляється, повідомлення вказує діапазон 0–95 замість 0–120 (F-110)" --body-file docs/sprint3/issues/BUG-D-01.md --label "status:new,sprint:3,severity:major,priority:P3"
gh issue create --title "BUG-D-02: Профіль: Phone 050123456 без +380 приймається і зберігається (F-110)" --body-file docs/sprint3/issues/BUG-D-02.md --label "status:new,sprint:3,severity:normal,priority:P3"
gh issue create --title "BUG-D-03: Зміна пароля: пароль із літер і цифр відхиляється, сайт вимагає спеціальний символ (F-30)" --body-file docs/sprint3/issues/BUG-D-03.md --label "status:new,sprint:3,severity:normal,priority:P3"
gh issue create --title "BUG-D-04: Зміна пароля: повідомлення про помилку містить назву внутрішнього класу InvalidPasswordException (U-20)" --body-file docs/sprint3/issues/BUG-D-04.md --label "status:new,sprint:3,severity:minor,priority:P3"
gh issue create --title "BUG-D-05: Форма голосування: немає списку «Rating» (1–5) (F-90, GUI-80)" --body-file docs/sprint3/issues/BUG-D-05.md --label "status:new,sprint:3,severity:major,priority:P3"
gh issue create --title "BUG-D-06: Голосування: голос із порожнім коментарем зараховується (F-90, BL-50)" --body-file docs/sprint3/issues/BUG-D-06.md --label "status:new,sprint:3,severity:major,priority:P3"
gh issue create --title "BUG-D-07: Голосування: коментар із 201 символу зараховується (BL-50)" --body-file docs/sprint3/issues/BUG-D-07.md --label "status:new,sprint:3,severity:normal,priority:P3"
gh issue create --title "BUG-V-01: Реєстрація: пароль із 64 символів відхиляється з повідомленням «password is too long» (F-30)" --body-file docs/sprint3/issues/BUG-V-01.md --label "status:new,sprint:3,severity:major,priority:P3"
gh issue create --title "BUG-V-02: Вхід: порожні поля Login і Password показують нативну підказку браузера замість виділення полів і повідомлення (GUI-40)" --body-file docs/sprint3/issues/BUG-V-02.md --label "status:new,sprint:3,severity:minor,priority:P3"
