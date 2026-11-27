**Severity:** Major **Priority:** P3
**Linked:** test case TC-018; F-90, BL-50
**Reporter:** Дегтяр Дмитро; **Date:** 26.11.2026; **Reviewer:** очікує review
### Description
F-90 (SRS 1.1) забороняє приймати голос із порожнім полем «Comment»; BL-50 вимагає коментар від 1 до 200 символів. Демо зараховує голос із порожнім коментарем і навіть позначає поле як необов'язкове («optional»). Severity Major: порушено обов'язкове правило голосування. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_2, Password Passw0rd!2.
3. Натиснути зображення блоку «Overall Rating».
4. У таблиці знайти рядок Bugatti / Chiron (за потреби натискати «»») і натиснути «View more».
5. Записати значення лічильника «Votes» (N).
6. Поле «Your Comment (optional)» залишити порожнім; натиснути «Vote!».
7. Переглянути блок «Votes».
### Actual result
Показано «Thank you for your vote!», форма зникла; лічильник «Votes» збільшився на 1 (у прогоні: 462 → 463).
### Expected result
За F-90 і BL-50: голос не зараховано; лічильник дорівнює N; показано повідомлення про помилку (BL-50: «коментар порожній»).
### Environment
demo https://buggy.justtestit.org/, 26.11.2026; Chrome 157.0.8103.78; Windows 11 [підтвердити: як у ENV-03]; обліковий запис T3_dmitry_2 (роль: користувач)
### Attachments
BUG-D-06-1.png — форма з порожнім коментарем (TC-018/Screenshot_56); BUG-D-06-2.png — «Thank you for your vote!», Votes 463 (TC-018/Screenshot_1)
