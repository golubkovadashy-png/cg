CG Task 1 — версия по архитектуре преподавателя

Структура:
- MainWindow (JDialog + MainWindow.form)
- DrawPanel
- picture/World
- picture/Drawable
- picture/Updatable
- отдельные классы объектов: Sun, Cloud, Mountain, House, Pine, Boat, SunReflection

Что добавлено:
- облака генерируются коллекцией и двигаются с разной скоростью;
- лес генерируется случайно в правой части берега;
- кораблик плывёт по озеру и слегка покачивается;
- блики солнца слегка меняют длину и положение;
- Timer в DrawPanel обновляет мир каждые 40 мс;
- по клику мыши World.reinitialize() создаёт новый лес и облака.

Запуск:
1. Открыть папку проекта в IntelliJ IDEA.
2. Выбрать JDK 17 или новее.
3. Запустить MainWindow.main().

Примечание:
MainWindow.form привязан к MainWindow.java, но в Java оставлен fallback-интерфейс,
поэтому проект компилируется и без UI Designer instrumentation.
