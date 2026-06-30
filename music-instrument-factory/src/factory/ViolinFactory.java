package factory;

import instrument.Violin;
import instrument.MusicalInstrument;

public class ViolinFactory extends InstrumentFactory {
    @Override
    public MusicalInstrument createInstrument(String name, String tuning, int number) {
        // Стандартная скрипка с 4 струнами
        return new Violin(name, tuning, number, "Bois d'harmonie");
    }
    
    @Override
    public MusicalInstrument createInstrumentWithDetails(String name, String tuning, int number, Object... details) {
        String bowType = (details.length > 0 && details[0] instanceof String) ? (String) details[0] : "Bois d'harmonie";
        return new Violin(name, tuning, number, bowType);
    }
}