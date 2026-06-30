package instrument;

/**
 * Абстрактный класс, представляющий музыкальный инструмент
 */
public abstract class MusicalInstrument {
    protected String name;
    protected String tuning;
    protected int numberOfStringsOrKeys;
    
    public MusicalInstrument(String name, String tuning, int numberOfStringsOrKeys) {
        this.name = name;
        this.tuning = tuning;
        this.numberOfStringsOrKeys = numberOfStringsOrKeys;
    }
    
    /**
     * Абстрактный метод для воспроизведения звука
     */
    public abstract void play();
    
    /**
     * Метод для настройки инструмента
     */
    public abstract void tune();
    
    /**
     * Метод для получения информации об инструменте
     */
    public abstract String getInfo();
    
    // Геттеры
    public String getName() { return name; }
    public String getTuning() { return tuning; }
    public int getNumberOfStringsOrKeys() { return numberOfStringsOrKeys; }
    
    // Сеттеры для редактирования
    public void setName(String name) { this.name = name; }
    public void setTuning(String tuning) { this.tuning = tuning; }
    public void setNumberOfStringsOrKeys(int number) { this.numberOfStringsOrKeys = number; }
}