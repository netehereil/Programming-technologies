package factory;

import instrument.Guitar;
import instrument.MusicalInstrument;

public class GuitarFactory extends InstrumentFactory {
    @Override
    public MusicalInstrument createInstrument(String name, String tuning, int number) {
        // Стандартная гитара с 6 струнами
        return new Guitar(name, tuning, number, 24, "Dreadnought");
    }
    
    @Override
    public MusicalInstrument createInstrumentWithDetails(String name, String tuning, int number, Object... details) {
        int numberOfFrets = (details.length > 0 && details[0] instanceof Integer) ? (Integer) details[0] : 24;
        String bodyType = (details.length > 1 && details[1] instanceof String) ? (String) details[1] : "Dreadnought";
        return new Guitar(name, tuning, number, numberOfFrets, bodyType);
    }
    
    // Дополнительный метод для создания электрогитары
    public Guitar createElectricGuitar(String name, String tuning, int strings, int frets) {
        return new Guitar(name, tuning, strings, frets, "Electric");
    }
    
    // Дополнительный метод для создания акустической гитары
    public Guitar createAcousticGuitar(String name, String tuning, int strings, int frets) {
        return new Guitar(name, tuning, strings, frets, "Acoustic");
    }
}