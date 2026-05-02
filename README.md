# 🎓 Student Management System

## 📌 Overview

**Student Management System** — это веб-приложение на базе Spring Boot, предназначенное для управления студентами и учебными группами.

Проект реализует базовый CRUD-функционал с использованием:

* Spring MVC
* Spring Data JPA
* Thymeleaf
* MySQL

---

## 🚀 Features

### 👥 Students

* ➕ Создание студента
* ✏️ Редактирование данных
* ❌ Удаление
* 📋 Просмотр списка всех студентов
* 🔗 Привязка к группе

### 🏫 Groups

* ➕ Создание группы
* ✏️ Редактирование
* ❌ Удаление
* 📋 Просмотр всех групп

---

## 🧱 Tech Stack

| Technology      | Description         |
| --------------- | ------------------- |
| Java 21         | Основной язык       |
| Spring Boot 4   | Backend framework   |
| Spring MVC      | Web слой            |
| Spring Data JPA | Работа с БД         |
| Thymeleaf       | Server-side шаблоны |
| MySQL           | База данных         |
| Lombok          | Упрощение кода      |
| Maven           | Сборка проекта      |

---

## 🗂️ Project Structure

```id="struct1"
src/main/java/com/stt/studenttesttask
│
├── controller     # Контроллеры (web слой)
├── service        # Бизнес-логика
├── repository     # Работа с БД
├── entity         # Сущности (JPA)
```

---

## 🧩 Database Model

### 📘 Student

* id
* firstName
* lastName
* surName
* numberGroup (ManyToOne)

### 📗 Group

* id
* name (номер группы)
* nameFaculty (факультет)

---

## 🔗 Relationships

```id="relation1"
Student → ManyToOne → Group
```

Один студент принадлежит одной группе,
но в группе может быть несколько студентов.

---

## ⚙️ Setup & Run

### 1. Клонировать проект

```bash id="cmd1"
git clone <your-repo-url>
cd StudentTestTask
```

---

### 2. Настроить базу данных (application.properties)

```properties id="props1"
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3. Запуск приложения

```bash id="cmd2"
mvn spring-boot:run
```

---

### 4. Открыть в браузере

```id="url1"
http://localhost:8080/
```

---

## 🖥️ UI Pages

| URL                    | Description       |
| ---------------------- | ----------------- |
| `/`                    | Главная страница  |
| `/student/all`         | Все студенты      |
| `/student/create-page` | Создание студента |
| `/group/all`           | Все группы        |
| `/group/create-page`   | Создание группы   |

---

## 📸 Screens

* Главная страница с навигацией
* Таблицы студентов и групп
* Формы создания и редактирования

---

## 🧠 Notes

* Используется Thymeleaf для рендеринга HTML
* Связь между студентом и группой реализована через `@ManyToOne`
* ID группы используется только на уровне БД, пользователь выбирает группу по имени

---

## 🔮 Possible Improvements

* 🔍 Поиск студентов (по группе и фамилии)
* 🎨 Подключение Bootstrap
* 🔐 Авторизация (Spring Security)
* 🌐 REST API + frontend (React / Angular)
* 📄 Pagination

---

## 👨‍💻 Author

**Nikita Stakovskiy**
Java Developer

