**Severity:** Major **Priority:** P3
**Linked:** test case TC-017, TC-018, TC-019, TC-021, TC-043; F-90, GUI-80, BL-40
**Reporter:** Дегтяр Дмитро; **Date:** 26.11.2026; **Reviewer:** очікує review
### Description
F-90 і GUI-80 (SRS 1.1) вимагають, щоб форма голосування містила випадний список «Rating» (1–5), а голос без оцінки не приймався. На сторінках моделей (Lamborghini Diablo, Bugatti Chiron, Alfa Romeo Mito) у блоці «Votes» є лише поле «Your Comment (optional)» і кнопка «Vote!». Оцінку обрати неможливо, тому крок вибору «Rating» у кейсах не виконується. Severity Major: за вимогою рейтинг формується з оцінок, а ввести оцінку не можна. P3: усі кейси виконуються далі, крок вибору оцінки у журналі позначено як неможливий.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_2, Password Passw0rd!2.
3. Натиснути зображення блоку «Overall Rating».
4. У таблиці знайти рядок Bugatti / Chiron (за потреби натискати кнопку «»») і натиснути «View more».
5. Переглянути блок «Votes» під лічильником.
### Actual result
У блоці «Votes»: лічильник, підпис «Your Comment (optional)», багаторядкове поле і зелена кнопка «Vote!». Списку «Rating» немає.
### Expected result
За F-90 і GUI-80: у блоці «Votes» є випадний список «Rating» зі значеннями 1–5, багаторядкове поле «Comment» і кнопка «Vote!».
### Environment
demo https://buggy.justtestit.org/, 26.11.2026; Chrome 157.0.8103.78; Windows 11 [підтвердити: як у ENV-03]; обліковий запис T3_dmitry_2 (роль: користувач)
### Attachments
BUG-D-05-1.png — блок «Votes» без списку «Rating» (знімок TC-018/Screenshot_56)
