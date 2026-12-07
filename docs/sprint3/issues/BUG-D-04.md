**Severity:** Minor **Priority:** P3
**Linked:** test case TC-026; U-20
**Reporter:** Дегтяр Дмитро; **Date:** 13.11.2026; **Reviewer:** очікує повторного review (повернуто 2026-11-24)
### Description
U-20 (SRS 1.1) вимагає текстових повідомлень про помилки на сторінці. Вимога не описує технічних назв, тому спираюся на здоровий глузд: назва виняткового класу з бекенду незрозуміла користувачу і розкриває внутрішні подробиці. Severity Minor: проблема подання повідомлення, не функції. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_pwd, Password Passw0rd!1.
3. Натиснути «Profile» у верхній панелі.
4. У блоці «Change Password» у поле «Current Password» ввести Passw0rd!1.
5. У поле «New Password» ввести NewPass123.
6. У поле «Confirm Password» ввести NewPass123.
7. Натиснути кнопку «Save».
### Actual result
Повідомлення починається з «InvalidPasswordException:» (повний текст: «InvalidPasswordException: Password did not conform with policy: Password must have symbol characters»).
### Expected result
Зрозуміле користувачу повідомлення про вимоги до пароля без назви внутрішнього класу виняткової ситуації (U-20).
### Environment
demo https://buggy.justtestit.org/, 13.11.2026; Chrome 157.0.8103.78; Windows 11; обліковий запис T3_dmitry_pwd (роль: користувач)
### Attachments
BUG-D-04-1.png — повідомлення після Save
