**Severity:** Normal **Priority:** P3
**Linked:** test case TC-026; F-30, F-110
**Reporter:** Дегтяр Дмитро; **Date:** 13.11.2026; **Reviewer:** очікує повторного review (повернуто 2026-11-24)
### Description
F-30 (SRS 1.1) задає складність пароля: 8–64 символи, щонайменше одна цифра і одна літера; вимоги до спеціального символу немає. Новий пароль NewPass123 (10 символів, літери й цифри) відхиляється. При реєстрації (TC-007) пароль password123 без спеціального символу прийнято, тож правила форм реєстрації й зміни пароля не збігаються. Severity Normal: пароль можна змінити, додавши символ, але правило відрізняється від вимоги. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_pwd, Password Passw0rd!1.
3. Натиснути «Profile» у верхній панелі.
4. У блоці «Change Password» у поле «Current Password» ввести Passw0rd!1.
5. У поле «New Password» ввести NewPass123.
6. У поле «Confirm Password» ввести NewPass123.
7. Натиснути кнопку «Save».
### Actual result
Під блоком «Basic» червоне повідомлення «InvalidPasswordException: Password did not conform with policy: Password must have symbol characters»; повідомлення про успішне збереження немає.
### Expected result
Пароль змінено; відображається «The profile has been saved successful» (F-30: NewPass123 відповідає правилу 8–64 символи, цифра і літера).
### Environment
demo https://buggy.justtestit.org/, 13.11.2026; Chrome 157.0.8103.78; Windows 11; обліковий запис T3_dmitry_pwd (роль: користувач)
### Attachments
BUG-D-03-1.png — повідомлення після Save
