# Лабораторна робота № 5

Потрібні JDK 17+ (рекомендовано 21), Maven 3.9+ і Git.
В IntelliJ IDEA відкрийте папку з pom.xml, виберіть JDK 21 та дочекайтеся Maven Sync.

~~~powershell
mvn.cmd clean test
mvn.cmd "-Dtest=VectorsTest" test
mvn.cmd "-Dtest=UtilsTest" test
mvn.cmd "-Dtest=AllTestsSuite" test
~~~

Фінал: 46 тестів, VectorsTest — 23, UtilsTest — 23. Suite — 46.
Baseline: 29 тестів. Додано 17 виконань, MethodSource та assertAll.

~~~powershell
git switch --detach baseline
mvn.cmd clean test
git switch main
git log --oneline
git diff baseline..main -- src/main/java
~~~

Мутація для скриншота: у src/main/java/sample/Vectors.java замініть тільки
return Arrays.equals(a, b); на return true;.
Запустіть mvn.cmd "-Dtest=VectorsTest" test.
Очікується 4 падіння із 23 виконань. Поверніть правильний рядок.
Виконайте mvn.cmd clean test і git diff --check. Мутацію не комітьте.

AI_LOG.md містить дозволений методичкою ручний аудит. Сесії Gemini не виконувалися.
.gemini/agents містить три конфігурації за зразком методички для самостійного відтворення.
verification містить фактичні журнали JUnit Console, Suite, мутації та Maven.
Звичайний Maven test не дублює тести через Suite. Набір запускається окремо.

## Перевірка в середовищі підготовки

Maven 3.9.11 успішно виконав 46 тестів і Suite (журнали 12 та 13).
У встановленій Java немає ct.sym, тому тільки для локальної перевірки застосовано
-Dmaven.compiler.release= -Dmaven.compiler.source=17 -Dmaven.compiler.target=17.
У pom.xml залишено release 17 для повного JDK. Журнал 11 фіксує початкову помилку
неповної локальної Java. На власному ПК використовуйте повний JDK 21.
