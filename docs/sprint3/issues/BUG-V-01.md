**Severity:** Major **Priority:** P3
**Linked:** test case TC-008; F-20, F-30
**Reporter:** Вікторія Черкасова; **Date:** 2026-11-14; **Reviewer:** Виженко Андрій, 2026-11-24
### Description
F-30 (SRS 1.1) допускає пароль довжиною 8–64 символи. Пароль із 64 символів, верхня межа діапазону, відхиляється, реєстрація не виконується. Severity Major: допустимий за вимогою пароль неможливо використати, функція реєстрації працює не повністю. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org/register у Chrome (режим Гостя).
2. У поля «Login», «First Name», «Last Name» ввести T3_pwd64, Максим, Граничний.
3. У поле «Password» ввести pass1234pass1234pass1234pass1234pass1234pass1234pass1234pass1234 (64 символи).
4. У поле «Confirm Password» ввести той самий рядок.
5. Натиснути кнопку «Register».
### Actual result
Поля приймають усі 64 символи (зелена ліва межа). Після натискання «Register» під формою червоне повідомлення «password is too long»; реєстрацію відхилено.
### Expected result
Реєстрація проходить успішно; під формою повідомлення «Registration is successful» (F-30: 64 символи допустимі).
### Environment
demo https://buggy.justtestit.org/, 2026-11-14; Google Chrome 157.0.8103.78 (режим Гостя); Windows 11; без входу в обліковий запис
### Attachments
BUG-V-01-1.png — форма з 64-символьним паролем і повідомленням «password is too long»
