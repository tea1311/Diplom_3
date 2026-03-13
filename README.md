# Diplom_3
Проект по автоматизации UI тестирования сервиса Stellar Burgers

В проекте реализованы проверки:
* успешной регистрации пользователя
* отображения ошибки при вводе некорректного пароля
* входа по кнопке «Войти в аккаунт» на главной странице
* входа через кнопку «Личный кабинет»
* входа через кнопку в форме регистрации
* входа через кнопку в форме восстановления пароля
* перехода к разделу «Булки» в конструкторе
* перехода к разделу «Соусы» в конструкторе
* перехода к разделу «Начинки» в конструкторе

## Структура проекта

```
Diplom_3/
├── pom.xml
├── README.md
├── .gitignore
├── src/
│   ├── main/
│   │   └── java/
│   │     └── pages
│   │           ├── BasePage
│   │           ├── ForgotPasswordPage
│   │           ├── HomePage
│   │           ├── LoginPage
│   │           ├── SignUpPage
│   │
│   └── test/
│        └── java/
│           └── api
│           │    ├── UserClient
│           └── base
│           │    ├── BaseTest
│           └── constants
│           │    ├── Urls
│           └── data
│           │    ├── TestData
│           │    ├── TestUser
│           └── tests
│                ├── ConstructorTest
│                ├── LoginTest
│                ├── RegistrationTest
```
## Технологии
* Java 11
* Maven
* JUnit 4
* RestAssured
* Selenium WebDriver
* WebDriverManager
* Lombok
* Allure

## Настройка среды
Клонировать репозиторий:
```bash
git clone https://github.com/tea1311/Diplom_3.git
```
Импортировать проект в IntelliJ IDEA. Убедиться, что установлен JDK 11
Maven подтянет зависимости автоматически при открытии проекта.

## Запуск тестов
Запуск в Google Chrome
```bash
  mvn clean test -Dbrowser=chrome
```
Запуск в Яндекс Браузере
```bash
 mvn clean test -Dbrowser=yandex
```
## Отчет Allure

* Генерация отчета
``` bash 
  mvn allure:report
```
* Открыть отчет
``` bash 
  mvn allure:serve
```
Отчет откроется в браузере