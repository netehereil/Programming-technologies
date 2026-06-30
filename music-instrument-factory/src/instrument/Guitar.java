package instrument;

public class Guitar extends MusicalInstrument {
    private int numberOfFrets;
    private String bodyType;
    
    public Guitar(String name, String tuning, int numberOfStrings, int numberOfFrets, String bodyType) {
        super(name, tuning, numberOfStrings);
        this.numberOfFrets = numberOfFrets;
        this.bodyType = bodyType;
    }
    
    @Override
    public void play() {
        System.out.println("🎸 Играет гитара \"" + name + "\": струны звучат в строе " + tuning);
        System.out.println("   Аккорды: C-G-Am-F...");
    }
    
    @Override
    public void tune() {
        System.out.println("🔧 Настройка гитары \"" + name + "\" в строй " + tuning);
        System.out.println("   Настройка струн: E-A-D-G-B-E");
    }
    
    @Override
    public String getInfo() {
        return String.format(
            "Гитара '%s' | Строй: %s | Струн: %d | Ладов: %d | Корпус: %s",
            name, tuning, numberOfStringsOrKeys, numberOfFrets, bodyType
        );
    }
    
    // Дополнительные методы для гитары
    public void playChord(String chord) {
        System.out.println("🎵 Гитара \"" + name + "\" играет аккорд: " + chord);
    }
    
    // Геттеры и сеттеры
    public int getNumberOfFrets() { return numberOfFrets; }
    public void setNumberOfFrets(int numberOfFrets) { this.numberOfFrets = numberOfFrets; }
    public String getBodyType() { return bodyType; }
    public void setBodyType(String bodyType) { this.bodyType = bodyType; }
}