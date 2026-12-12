# Custom Records Mod for Minecraft 26.2 Fabric

Этот мод позволяет создавать свои кастомные пластинки для джукбокса.

## Как собрать .jar

1. Установите Java 25.
2. В папке проекта выполните:
   ```
   ./gradlew build
   ```
3. Готовый файл будет в `build/libs/customrecords-1.0.0.jar`

## Как добавить свою музыку (удобно)

1. Конвертируйте песню в .ogg (mono рекомендуется, stream: true).
2. Поместите файл как `src/main/resources/assets/customrecords/sounds/custom_disc_1.ogg` (или новый id).
3. Добавьте запись в `sounds.json`.
4. Скопируйте паттерн регистрации в `ModSounds.java`, `ModItems.java` и `ModJukeboxSongs.java`.
5. Добавьте переводы в `en_us.json` (и другие языки).
6. Пересоберите мод.

## Требования
- Minecraft 26.2
- Fabric Loader 0.20.1+
- Fabric API
- Java 25
