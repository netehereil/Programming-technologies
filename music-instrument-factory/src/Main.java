import factory.GuitarFactory;
import factory.PianoFactory;
import factory.ViolinFactory;
import ui.ConsoleUI;
import editor.MusicEditor;

public class Main {
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();
        ui.start();
        System.out.println("🎼 ===== ПРИЛОЖЕНИЕ ДЛЯ СОЗДАНИЯ И РЕДАКТИРОВАНИЯ МУЗЫКАЛЬНЫХ КОМПОЗИЦИЙ =====\n");
        
        // Создание фабрик
        GuitarFactory guitarFactory = new GuitarFactory();
        PianoFactory pianoFactory = new PianoFactory();
        ViolinFactory violinFactory = new ViolinFactory();
        
        // Создание редактора
        MusicEditor editor = new MusicEditor();
        editor.setCompositionName("Symphony No. 1 in C Major");
        editor.setComposer("Ludwig van Beethoven");
        editor.setKey("C Major");
        editor.setTempo(120);
        
        System.out.println("=== СОЗДАНИЕ ИНСТРУМЕНТОВ С ПОМОЩЬЮ ФАБРИЧНОГО МЕТОДА ===\n");
        
        // Создание гитары через фабричный метод (базовый)
        System.out.println("1. Создание гитары:");
        var guitar = guitarFactory.createInstrument("Classical Guitar", "Standard E", 6);
        System.out.println("   " + guitar.getInfo());
        guitar.tune();
        guitar.play();
        editor.addInstrument(guitar);
        System.out.println();
        
        // Создание гитары с дополнительными параметрами
        var electricGuitar = guitarFactory.createInstrumentWithDetails(
            "Fender Stratocaster", "Drop D", 6, 22, "Electric"
        );
        System.out.println("2. Создание электрогитары с деталями:");
        System.out.println("   " + electricGuitar.getInfo());
        electricGuitar.tune();
        electricGuitar.play();
        editor.addInstrument(electricGuitar);
        System.out.println();
        
        // Создание фортепиано
        System.out.println("3. Создание фортепиано:");
        var piano = pianoFactory.createInstrument("Grand Piano", "A440", 88);
        System.out.println("   " + piano.getInfo());
        piano.tune();
        piano.play();
        editor.addInstrument(piano);
        System.out.println();
        
        // Создание фортепиано с деталями
        var digitalPiano = pianoFactory.createInstrumentWithDetails(
            "Roland Digital", "A440", 88, 3, "Digital"
        );
        System.out.println("4. Создание цифрового пианино с деталями:");
        System.out.println("   " + digitalPiano.getInfo());
        digitalPiano.tune();
        digitalPiano.play();
        editor.addInstrument(digitalPiano);
        System.out.println();
        
        // Создание скрипки
        System.out.println("5. Создание скрипки:");
        var violin = violinFactory.createInstrument("Stradivarius Violin", "G-D-A-E", 4);
        System.out.println("   " + violin.getInfo());
        violin.tune();
        violin.play();
        editor.addInstrument(violin);
        System.out.println();
        
        // Использование дополнительных методов фабрик
        System.out.println("6. Использование дополнительных методов фабрик:");
        var acousticGuitar = guitarFactory.createAcousticGuitar(
            "Martin Acoustic", "Standard E", 6, 20
        );
        System.out.println("   " + acousticGuitar.getInfo());
        editor.addInstrument(acousticGuitar);
        
        System.out.println("\n=== РАБОТА С КОМПОЗИЦИЕЙ ===\n");
        
        // Показываем все инструменты
        editor.showAllInstruments();
        
        // Настраиваем все инструменты
        editor.tuneAllInstruments();
        
        // Редактируем инструмент
        System.out.println("\n=== РЕДАКТИРОВАНИЕ ИНСТРУМЕНТА ===");
        editor.editInstrument("Classical Guitar", "Classical Guitar (Nylon)", "EADGBE", null);
        
        // Удаляем инструмент
        System.out.println("\n=== УДАЛЕНИЕ ИНСТРУМЕНТА ===");
        boolean removed = editor.removeInstrument("Fender Stratocaster");
        System.out.println(removed ? "✅ Инструмент удален" : "❌ Инструмент не найден");
        
        // Исполняем композицию
        System.out.println("\n=== ИСПОЛНЕНИЕ КОМПОЗИЦИИ ===");
        editor.playComposition();
        
        // Демонстрация использования фабричного метода для создания без редактора
        System.out.println("\n=== ДЕМОНСТРАЦИЯ ПРЯМОГО ИСПОЛЬЗОВАНИЯ ФАБРИКИ ===");
        guitarFactory.createAndUseInstrument("Demo Guitar", "Open G", 6);
        pianoFactory.createAndUseInstrument("Demo Piano", "A=442", 88);
        violinFactory.createAndUseInstrument("Demo Violin", "G-D-A-E", 4);
        
        System.out.println("\n✅ Программа завершена успешно!");
    }
}