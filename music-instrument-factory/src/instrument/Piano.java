package instrument;

public class Piano extends MusicalInstrument {
    private int numberOfPedals;
    private String pianoType; // grand, upright, digital
    
    public Piano(String name, String tuning, int numberOfKeys, int numberOfPedals, String pianoType) {
        super(name, tuning, numberOfKeys);
        this.numberOfPedals = numberOfPedals;
        this.pianoType = pianoType;
    }
    
    @Override
    public void play() {
        System.out.println("🎹 Играет фортепиано \"" + name + "\": клавиши звучат в строе " + tuning);
        System.out.println("   Мелодия: до-ре-ми-фа-соль-ля-си...");
    }
    
    @Override
    public void tune() {
        System.out.println("🔧 Настройка фортепиано \"" + name + "\" в строй " + tuning);
        System.out.println("   Настройка всех " + numberOfStringsOrKeys + " клавиш");
    }
    
    @Override
    public String getInfo() {
        return String.format(
            "Фортепиано '%s' | Строй: %s | Клавиш: %d | Педалей: %d | Тип: %s",
            name, tuning, numberOfStringsOrKeys, numberOfPedals, pianoType
        );
    }
    
    // Дополнительные методы для фортепиано
    public void playScale(String scale) {
        System.out.println("🎵 Фортепиано \"" + name + "\" играет гамму: " + scale);
    }
    
    // Геттеры и сеттеры
    public int getNumberOfPedals() { return numberOfPedals; }
    public void setNumberOfPedals(int numberOfPedals) { this.numberOfPedals = numberOfPedals; }
    public String getPianoType() { return pianoType; }
    public void setPianoType(String pianoType) { this.pianoType = pianoType; }
}