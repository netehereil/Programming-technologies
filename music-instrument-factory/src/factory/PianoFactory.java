package factory;

import instrument.Piano;
import instrument.MusicalInstrument;

public class PianoFactory extends InstrumentFactory {
    @Override
    public MusicalInstrument createInstrument(String name, String tuning, int number) {
        // Стандартное фортепиано с 88 клавишами
        return new Piano(name, tuning, number, 3, "Grand");
    }
    
    @Override
    public MusicalInstrument createInstrumentWithDetails(String name, String tuning, int number, Object... details) {
        int numberOfPedals = (details.length > 0 && details[0] instanceof Integer) ? (Integer) details[0] : 3;
        String pianoType = (details.length > 1 && details[1] instanceof String) ? (String) details[1] : "Grand";
        return new Piano(name, tuning, number, numberOfPedals, pianoType);
    }
    
    // Дополнительный метод для создания цифрового пианино
    public Piano createDigitalPiano(String name, String tuning, int keys) {
        return new Piano(name, tuning, keys, 3, "Digital");
    }
}