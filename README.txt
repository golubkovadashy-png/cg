КАК ЗАПУСТИТЬ

1. Откройте папку CG_Task1_Objects в IntelliJ IDEA.
2. Укажите любой установленный JDK, например JDK 17 или JDK 21.
3. Откройте файл:
   src/ru/vsu/cs/kg26/g62/golubkova_d_m/salfetka/Fortochka.java
4. Запустите метод main().

СТРУКТУРА

DrawPanel.java     — собирает сцену и задаёт порядок рисования.
DrawingUtils.java  — содержит непосредственные команды Graphics2D.
elements/Sun.java  — объект солнца.
elements/Cloud.java — объект облака.
elements/Mountain.java — объект горы.
elements/House.java — объект дома.
elements/Pine.java — объект сосны.
elements/Sky.java — объект неба.
elements/Lake.java — объект озера.
elements/Ground.java — объект берега.
elements/SunReflection.java — отражение солнца.

Идея такая же, как показывал преподаватель:
объект хранит свои параметры, а метод draw() передаёт их в DrawingUtils.
