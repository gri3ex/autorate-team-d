#!/bin/sh
# Потрібні: GitHub CLI (gh) і вхід у репозиторій (gh auth login). Запускати з кореня репозиторію.
for l in severity:blocker severity:critical severity:major severity:normal severity:minor severity:trivial \
         priority:P1 priority:P2 priority:P3 \
         status:new status:open status:rejected status:deferred status:fixed status:verified status:reopened sprint:3; do
  gh label create "$l" --force
done
