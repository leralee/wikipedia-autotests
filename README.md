Wikipedia Autotests

Автоматизированные тесты для мобильного и веб-приложения Wikipedia.
Проект реализован с использованием Selenium, Appium, Java, TestNG и паттерна Page Object.

Используемые технологии

Общие:
•   Java 17
•	Maven
•	TestNG
•	Page Object Pattern

Web:
•	Selenium WebDriver
•	ChromeDriver

Mobile:
•	Appium
•	Appium Java Client
•	Android Emulator
•	UiAutomator2


Web и mobile тесты разделены логически, но используют единый стиль и архитектурный подход.


Web-тесты (Selenium)

Реализованные сценарии
1.	Поиск статьи на сайте Wikipedia
2.	Открытие статьи
3.	Проверка заголовка статьи

Запуск web-тестов

Через Maven:

mvn test -Dtest=WebTests

Или запуск класса WebTests из IntelliJ IDEA.


Mobile-тесты (Appium)

Реализованные сценарии
1.	Поиск статьи
2.	Открытие статьи
3.	Прокрутка статьи вниз


Предварительные требования для mobile-тестов

Java

java -version

Минимальная версия — Java 17.


Android SDK и Emulator
•	Установленный Android Studio
•	Запущенный Android Emulator (Android 13 / API 33)


Appium

Установка:

npm install -g appium

Запуск сервера:

appium


⸻

Установка приложения Wikipedia Alpha

adb install app-alpha-universal-release.apk

Используемый пакет:

org.wikipedia.alpha


⸻

Appium Capabilities

options.setPlatformName("Android");
options.setDeviceName("emulator-5554");
options.setAutomationName("UiAutomator2");
options.setAppPackage("org.wikipedia.alpha");
options.setAppActivity("org.wikipedia.main.MainActivity");
options.setNoReset(true);

Параметр noReset=true используется для исключения повторного появления onboarding-экранов и обучающих попапов.

⸻

Архитектура и подход
•	Используется паттерн Page Object
•	Разделение Web и Mobile тестов
•	Общие базовые классы для инициализации драйверов
•	Использование явных ожиданий (WebDriverWait)
•	Минимальное дублирование кода
•	Читаемые и стабильные локаторы
