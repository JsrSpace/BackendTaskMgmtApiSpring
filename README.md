# Task Management API
Backend для приложения управления задачами — REST API на Spring Boot с аутентификацией по JWT, реализующий регистрацию/вход пользователей и полный CRUD по задачам, привязанным к конкретному пользователю.

## Технологический стек
- Java 21
- Spring Boot 4.1.0 (Spring Web MVC, Spring Data JPA, Spring Security)
- PostgreSQL
- JWT (jjwt 0.12.5) — выдача и валидация токенов
- BCrypt — хеширование паролей
- Lombok — сокращение шаблонного кода в сущностях
- JUnit 5 + Mockito — модульное тестирование

## Архитектура
Проект построен по классической многослойной архитектуре:

```
Controller → Service → Repository → Entity
```

Разделение DTO на `*CreateDto`/`*RequestDto` и `*ResponseDto` сделано осознанно — чтобы не отдавать наружу пароли и внутренние поля сущностей и не завязывать контракт API на структуру базы данных.

## Аутентификация
Аутентификация построена на JWT и не использует сессии:

1. Пользователь отправляет `POST /auth/login` с email и паролем.
2. `AuthController` проверяет пароль через `PasswordEncoder` (BCrypt) и при успехе выдаёт подписанный JWT через `JwtService`.
3. На каждый последующий запрос клиент передаёт токен в заголовке `Authorization: Bearer <token>`.
4. `JwtAuthenticationFilter` перехватывает запрос, извлекает email из токена и помещает аутентификацию в `SecurityContextHolder`.
5. `SecurityConfig` разрешает анонимный доступ только к `/auth/**`, все остальные эндпоинты требуют валидный токен.

## Эндпоинты API

| Метод  | Путь          | Описание                          | Доступ            |
|--------|---------------|------------------------------------|-------------------|
| POST   | `/auth/login` | Вход, получение JWT-токена         | Открытый          |
| GET    | `/users`      | Список пользователей               | Требует JWT       |
| POST   | `/users`      | Регистрация пользователя           | Требует JWT       |
| GET    | `/tasks`      | Список всех задач                  | Требует JWT       |
| GET    | `/tasks/{id}` | Получить задачу по id              | Требует JWT       |
| POST   | `/tasks`      | Создать задачу                     | Требует JWT       |
| PUT    | `/tasks/{id}` | Обновить задачу                    | Требует JWT       |
| DELETE | `/tasks/{id}` | Удалить задачу                     | Требует JWT       |

## Модель данных

**User** — `id`, `username`, `email` (уникальный), `password` (хранится в виде BCrypt-хеша).

**Task** — `id`, `title`, `description`, `status` (`TaskStatus`: `TODO` / `IN_PROGRESS` / `DONE`), связь `@ManyToOne` с `User` через `user_id`.

## Запуск проекта

1. Создать базу данных PostgreSQL:
   ```sql
   CREATE DATABASE "task-management";
   ```
2. Указать свои данные подключения в `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/task-management
   spring.datasource.username=postgres
   spring.datasource.password=ваш_пароль
   ```
3. Запустить приложение:
   ```bash
   ./mvnw spring-boot:run
   ```

Hibernate (`spring.jpa.hibernate.ddl-auto=update`) автоматически создаст таблицы `users` и `tasks` при первом запуске.

## Тестирование

```bash
./mvnw test
```

Покрытие включает модульный тест `UserService` (с моками `UserRepository` и `PasswordEncoder` через Mockito) и проверку поднятия контекста Spring Boot.

## Планы по развитию

- Привязка задач к конкретному авторизованному пользователю на уровне сервисов (сейчас доступ к `/tasks` не ограничен владельцем задачи)
- Подключение `@Valid` и Bean Validation на входящие DTO
- Вынос секретного ключа JWT и пароля от БД в переменные окружения
