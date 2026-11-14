**Severity:** Major **Priority:** P3
**Linked:** test case TC-041, TC-024; F-110, GUI-45
**Reporter:** Дегтяр Дмитро; **Date:** 13.11.2026; **Reviewer:** Виженко Андрій
### Description
За F-110 (SRS 1.1) допустимий діапазон Age — 0–120. Сайт відхиляє 120 і 121 з повідомленням про діапазон 0–95, кнопка Save стає неактивною. Значення 96–119 не перевірялися. Severity Major: значення з діапазону вимоги неможливо зберегти, а повідомлення містить неправильний діапазон. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_3, Password Passw0rd!3.
3. Натиснути «Profile» у верхній панелі.
4. У поле «Age» ввести 120.
5. Переглянути повідомлення під полем «Age» і стан кнопки «Save».
### Actual result
Поле «Age» підсвічено червоним; під ним повідомлення «Age must be in the range from 0 to 95»; кнопка «Save» неактивна. Для значення 121 (TC-024) повідомлення те саме.
### Expected result
Для Age 120 повідомлення немає, кнопка «Save» активна; після натискання з’являється «The profile has been saved successful» (F-110). Для Age 121 — повідомлення про діапазон 0–120.
### Environment
demo https://buggy.justtestit.org/, 13.11.2026; Chrome 157.0.8103.78; Windows 11; обліковий запис T3_dmitry_3 (роль: користувач)
### Attachments
BUG-D-01-1.png — Age 120 з повідомленням про діапазон 0–95; BUG-D-01-2.png — Age 121 з тим самим повідомленням
