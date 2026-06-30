package instrument;

public class Violin extends MusicalInstrument {
    private int numberOfStrings;
    private String bowType;
    
    public Violin(String name, String tuning, int numberOfStrings, String bowType) {
        super(name, tuning, numberOfStrings);
        this.numberOfStrings = numberOfStrings;
        this.bowType = bowType;
    }
    
    @Override
    public void play() {
        System.out.println("🎻 Играет скрипка \"" + name + "\": смычок касается струн в строе " + tuning);
        System.out.println("   Партия: Allegro moderato...");
    }
    
    @Override
    public void tune() {
        System.out.println("🔧 Настройка скрипки \"" + name + "\" в строй " + tuning);
        System.out.println("   Настройка струн: G-D-A-E");
    }
    
    @Override
    public String getInfo() {
        return String.format(
            "Скрипка '%s' | Строй: %s | Струн: %d | Тип смычка: %s",
            name, tuning, numberOfStrings, bowType
        );
    }
    
    // Дополнительные методы для скрипки
    public void applyBowTechnique(String technique) {
        System.out.println("🎻 Скрипка \"" + name + "\" использует технику смычка: " + technique);
    }
    
    // Геттеры и сеттеры
    public int getNumberOfStrings() { return numberOfStrings; }
    public void setNumberOfStrings(int numberOfStrings) { this.numberOfStrings = numberOfStrings; }
    public String getBowType() { return bowType; }
    public void setBowType(String bowType) { this.bowType = bowType; }
}