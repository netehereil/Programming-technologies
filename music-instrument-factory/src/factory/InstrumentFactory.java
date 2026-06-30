package factory;

import instrument.MusicalInstrument;

/**
 * Абстрактный класс фабрики с фабричным методом
 */
public abstract class InstrumentFactory {
    /**
     * Фабричный метод для создания инструмента
     */
    public abstract MusicalInstrument createInstrument(String name, String tuning, int number);
    
    /**
     * Дополнительный метод для создания инструмента с дополнительными параметрами
     */
    public abstract MusicalInstrument createInstrumentWithDetails(String name, String tuning, int number, Object... details);
    
    /**
     * Метод для демонстрации создания и использования инструмента
     */
    public void createAndUseInstrument(String name, String tuning, int number) {
        MusicalInstrument instrument = createInstrument(name, tuning, number);
        System.out.println("\n=== Создан инструмент ===");
        System.out.println(instrument.getInfo());
        instrument.tune();
        instrument.play();
    }
}