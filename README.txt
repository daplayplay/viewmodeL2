ViewModel Fabric Mod (1.21.1)

Как собрать готовый .jar файл:
1. Установите Java 21 (JDK 21) и Gradle (или используйте Gradle Wrapper).
2. Распакуйте этот архив в папку.
3. Откройте терминал в этой папке и выполните:
   gradle build
   (или ./gradlew build, если добавите wrapper из шаблона Fabric).
4. Готовый мод появится в папке build/libs/viewmodel-1.0.0.jar
5. Скопируйте viewmodel-1.0.0.jar и Fabric API в папку .minecraft/mods.
6. В игре нажмите L, чтобы открыть меню настроек (X, Y, Z, Scale, Reset).
