**Severity:** Normal **Priority:** P3
**Linked:** test case TC-019; BL-50, F-90
**Reporter:** Дегтяр Дмитро; **Date:** 26.11.2026; **Reviewer:** очікує review
### Description
BL-50 (SRS 1.1) обмежує коментар 200 символами; довший відхиляється повідомленням «коментар задовгий». Це правило модуля, і SRS не задає окремого вигляду повідомлення для вебзастосунку; еталоном тут є BL-50, а demo порівнюється з ним за правилами спринта. Демо зараховує коментар із 201 символу. Severity Normal: некоректні дані потрапляють у каталог, інші функції працюють. P3: інші кейси не блокуються.
### Steps to reproduce
1. Відкрити https://buggy.justtestit.org у Chrome (нова сесія, інкогніто).
2. Виконати вхід: Login T3_dmitry_2, Password Passw0rd!2.
3. Натиснути зображення блоку «Overall Rating».
4. У таблиці знайти рядок Alfa Romeo / Mito (за потреби натискати «»») і натиснути «View more».
5. Записати значення лічильника «Votes» (N).
6. У поле «Your Comment (optional)» вставити рядок із 201 символу «a».
7. Натиснути «Vote!».
### Actual result
Показано «Thank you for your vote!»; лічильник «Votes» збільшився на 1 (у прогоні: 739 → 740).
### Expected result
За BL-50: голос не зараховано; лічильник дорівнює N; показано повідомлення про помилку («коментар задовгий»).
### Environment
demo https://buggy.justtestit.org/, 26.11.2026; Chrome 157.0.8103.78; Windows 11 [підтвердити: як у ENV-03]; обліковий запис T3_dmitry_2 (роль: користувач)
### Attachments
BUG-D-07-1.png — поле із введеним рядком (TC-019/Screenshot_2); BUG-D-07-2.png — «Thank you for your vote!», Votes 740 (TC-019/Screenshot_3)
