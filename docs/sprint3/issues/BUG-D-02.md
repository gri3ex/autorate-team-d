**Severity:** Normal **Priority:** P3
**Linked:** test case TC-025; F-110
**Reporter:** Дегтяр Дмитро; **Date:** 13.11.2026; **Reviewer:** Виженко Андрій, 2026-11-24
### Description
F-110 (SRS 1.1) вимагає формат телефону +380 і 9 цифр. Значення 050123456 (без +380, 9 цифр) не відхиляється. Severity Normal: невалідні дані потрапляють у профіль, але інші функції працюють. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_3, Password Passw0rd!3.
3. Натиснути «Profile» у верхній панелі.
4. У поле «Phone» ввести 050123456.
5. Натиснути кнопку «Save».
### Actual result
Над формою зелене повідомлення «The profile has been saved successful»; у полі «Phone» залишилося значення 050123456; повідомлення про помилку формату немає.
### Expected result
Профіль не збережено; біля поля «Phone» повідомлення про невірний формат (F-110: +380 і 9 цифр); значення 050123456 не залишається у збереженому профілі.
### Environment
demo https://buggy.justtestit.org/, 13.11.2026; Chrome 157.0.8103.78 ; Windows 11; обліковий запис T3_dmitry_3 (роль: користувач)
### Attachments
BUG-D-02-1.png — повідомлення про успішне збереження і Phone 050123456
