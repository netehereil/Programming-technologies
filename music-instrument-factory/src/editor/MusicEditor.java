package editor;

import instrument.MusicalInstrument;
import factory.InstrumentFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс для редактирования музыкальных композиций
 */
public class MusicEditor {
    private List<MusicalInstrument> instruments;
    private String compositionName;
    private String composer;
    private String key;
    private int tempo;
    
    public MusicEditor() {
        this.instruments = new ArrayList<>();
        this.compositionName = "Untitled";
        this.composer = "Unknown";
        this.key = "C Major";
        this.tempo = 120;
    }
    
    /**
     * Добавление инструмента в композицию
     */
    public void addInstrument(MusicalInstrument instrument) {
        instruments.add(instrument);
        System.out.println("Инструмент добавлен в композицию: " + instrument.getName());
    }
    
    /**
     * Удаление инструмента из композиции
     */
    public boolean removeInstrument(String instrumentName) {
        return instruments.removeIf(instr -> instr.getName().equals(instrumentName));
    }
    
    /**
     * Настройка всех инструментов в композиции
     */
    public void tuneAllInstruments() {
        System.out.println("\n🎵 Настройка всех инструментов для композиции \"" + compositionName + "\"");
        for (MusicalInstrument instrument : instruments) {
            instrument.tune();
        }
    }
    
    /**
     * Исполнение композиции всеми инструментами
     */
    public void playComposition() {
        System.out.println("\n🎶 Исполнение композиции: \"" + compositionName + "\"");
        System.out.println("Композитор: " + composer);
        System.out.println("Тональность: " + key);
        System.out.println("Темп: " + tempo + " BPM");
        System.out.println("Инструментов в композиции: " + instruments.size());
        System.out.println("---");
        
        for (MusicalInstrument instrument : instruments) {
            instrument.play();
            System.out.println();
        }
    }
    
    /**
     * Получение информации обо всех инструментах
     */
    public void showAllInstruments() {
        System.out.println("\n Инструменты в композиции \"" + compositionName + "\":");
        if (instruments.isEmpty()) {
            System.out.println("  Нет инструментов");
        } else {
            for (int i = 0; i < instruments.size(); i++) {
                System.out.println((i + 1) + ". " + instruments.get(i).getInfo());
            }
        }
    }
    
    /**
     * Редактирование параметров инструмента
     */
    public void editInstrument(String oldName, String newName, String newTuning, Integer newNumber) {
        for (MusicalInstrument instrument : instruments) {
            if (instrument.getName().equals(oldName)) {
                if (newName != null && !newName.isEmpty()) {
                    instrument.setName(newName);
                }
                if (newTuning != null && !newTuning.isEmpty()) {
                    instrument.setTuning(newTuning);
                }
                if (newNumber != null && newNumber > 0) {
                    instrument.setNumberOfStringsOrKeys(newNumber);
                }
                System.out.println("Инструмент обновлен: " + instrument.getInfo());
                return;
            }
        }
        System.out.println("Инструмент \"" + oldName + "\" не найден");
    }
    
    // Геттеры и сеттеры
    public String getCompositionName() { return compositionName; }
    public void setCompositionName(String compositionName) { this.compositionName = compositionName; }
    public String getComposer() { return composer; }
    public void setComposer(String composer) { this.composer = composer; }
    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public int getTempo() { return tempo; }
    public void setTempo(int tempo) { this.tempo = tempo; }
    public List<MusicalInstrument> getInstruments() { return instruments; }
}