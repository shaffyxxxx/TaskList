# Git workflow — пошаговая инструкция

Выполняйте команды из каталога `TaskList-Git-Project` в Debian. Для публикации заранее создайте на GitHub **публичный пустой репозиторий** с именем `TaskList` (не добавляйте при создании README, .gitignore или лицензию).

## 1. Первоначальный коммит в main

```bash
git init
git config user.name "Ваше имя"
git config user.email "почта-из-GitHub"
git add .
git commit -m "Initial commit: create TaskList application"
git branch -M main
```

## 2. Первая ветка — feature/add-task

```bash
git switch -c feature/add-task
```

Откройте `README.md` и замените строку:

`TaskList позволяет добавлять задачи, просматривать список и отмечать задачи выполненными.`

на:

`TaskList позволяет добавлять задачи и просматривать список.`

Затем выполните:

```bash
git add README.md
git commit -m "Document task creation feature"
```

## 3. Вторая ветка — feature/task-status

Вернитесь к исходному `main` и создайте вторую ветку:

```bash
git switch main
git switch -c feature/task-status
```

В `README.md` замените исходную строку:

`TaskList позволяет добавлять задачи, просматривать список и отмечать задачи выполненными.`

на:

`TaskList позволяет просматривать задачи и отмечать их выполненными.`

Сохраните и создайте коммит:

```bash
git add README.md
git commit -m "Document task completion feature"
```

## 4. Слияние первой ветки

```bash
git switch main
git merge --no-ff feature/add-task -m "Merge feature/add-task"
```

## 5. Получение и исправление конфликта

Теперь объедините вторую ветку:

```bash
git merge --no-ff feature/task-status
```

Git сообщит о конфликте в `README.md`. Откройте файл. Между маркерами `<<<<<<<`, `=======` и `>>>>>>>` находятся две версии строки.

Удалите все маркеры и обе конфликтующие версии. Оставьте одну объединённую строку:

`TaskList позволяет добавлять задачи, просматривать список и отмечать задачи выполненными.`

Затем сохраните исправление отдельным коммитом:

```bash
git add README.md
git commit -m "Fix merge conflict in README.md"
```

## 6. Проверка истории и веток

```bash
git branch
git log --oneline --graph --all
git status
```

Должны присутствовать три ветки: `main`, `feature/add-task`, `feature/task-status`. В истории должны быть коммиты двух веток, merge-коммит первой ветки и коммит `Fix merge conflict in README.md`.

## 7. Публикация на GitHub

Замените `ВАШ_ЛОГИН` на свой логин GitHub:

```bash
git remote add origin https://github.com/ВАШ_ЛОГИН/TaskList.git
git push -u origin main
git push -u origin feature/add-task
git push -u origin feature/task-status
```

Если GitHub попросит пароль, используйте авторизацию через браузер или Personal Access Token — обычный пароль от аккаунта для Git по HTTPS не подходит.

## 8. Граф GitHub Network

Откройте репозиторий на GitHub и перейдите:

`Insights` → `Network`

Прямая ссылка обычно имеет вид:

`https://github.com/ВАШ_ЛОГИН/TaskList/network`

Сделайте скриншот графа и сохраните его в корень проекта под именем `git-network.png`. Затем добавьте и отправьте скриншот:

```bash
git add git-network.png
git commit -m "Add GitHub network graph screenshot"
git push
```

Если страница Network не отображает граф сразу, убедитесь, что все три ветки отправлены на GitHub и в них есть история коммитов.

## 9. Что сдавать

- Публичную ссылку `https://github.com/ВАШ_ЛОГИН/TaskList`
- Историю коммитов и три ветки
- Merge-коммиты и коммит исправления конфликта
- `git-conflict.md`
- `git-network.png` или ссылку на Network
