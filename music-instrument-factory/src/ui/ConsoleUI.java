package ui;

import editor.MusicEditor;
import factory.*;
import instrument.MusicalInstrument;

import java.util.*;

/**
 * Консольный интерфейс для взаимодействия с приложением
 */
public class ConsoleUI {
    private final Scanner scanner;
    private final Map<String, MusicEditor> compositions;
    private MusicEditor currentEditor;
    private final GuitarFactory guitarFactory;
    private final PianoFactory pianoFactory;
    private final ViolinFactory violinFactory;
    
    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.compositions = new HashMap<>();
        this.currentEditor = null;
        this.guitarFactory = new GuitarFactory();
        this.pianoFactory = new PianoFactory();
        this.violinFactory = new ViolinFactory();
    }
    
    /**
     * Запуск пользовательского интерфейса
     */
    public void start() {
        System.out.println("\n🎼 =============================================");
        System.out.println("    МУЗЫКАЛЬНЫЙ РЕДАКТОР КОМПОЗИЦИЙ");
        System.out.println("    Паттерн: Фабричный метод");
        System.out.println("=============================================\n");
        
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = getUserChoice();
            MenuOption option = MenuOption.fromCode(choice);
            
            if (option == null) {
                System.out.println("❌ Неверный выбор. Попробуйте снова.");
                continue;
            }
            
            try {
                switch (option) {
                    case CREATE_COMPOSITION -> createComposition();
                    case SHOW_COMPOSITIONS -> showAllCompositions();
                    case SELECT_COMPOSITION -> selectComposition();
                    case ADD_INSTRUMENT -> addInstrument();
                    case REMOVE_INSTRUMENT -> removeInstrument();
                    case EDIT_INSTRUMENT -> editInstrument();
                    case TUNE_INSTRUMENTS -> tuneInstruments();
                    case PLAY_COMPOSITION -> playComposition();
                    case SHOW_INSTRUMENTS -> showInstruments();
                    case DELETE_COMPOSITION -> deleteComposition();
                    case EXIT -> {
                        running = false;
                        System.out.println("👋 До свидания!");
                    }
                }
            } catch (Exception e) {
                System.out.println("❌ Ошибка: " + e.getMessage());
            }
            
            if (running) {
                System.out.println("\nНажмите Enter для продолжения...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
    
    /**
     * Отображение главного меню
     */
    private void showMainMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        if (currentEditor != null) {
            System.out.println("📁 Текущая композиция: " + currentEditor.getCompositionName());
            System.out.println("   Инструментов: " + currentEditor.getInstruments().size());
        } else {
            System.out.println("📁 Композиция не выбрана");
        }
        System.out.println("\nВыберите действие:");
        
        for (MenuOption option : MenuOption.values()) {
            System.out.printf("  %d. %s%n", option.getCode(), option.getDescription());
        }
        System.out.print("\nВаш выбор: ");
    }
    
    /**
     * Получение выбора пользователя
     */
    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Создание новой композиции
     */
    private void createComposition() {
        System.out.println("\n=== СОЗДАНИЕ НОВОЙ КОМПОЗИЦИИ ===");
        
        System.out.print("Название композиции: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("❌ Название не может быть пустым!");
            return;
        }
        
        if (compositions.containsKey(name)) {
            System.out.println("❌ Композиция с таким названием уже существует!");
            return;
        }
        
        MusicEditor editor = new MusicEditor();
        editor.setCompositionName(name);
        
        System.out.print("Композитор: ");
        String composer = scanner.nextLine().trim();
        if (!composer.isEmpty()) {
            editor.setComposer(composer);
        }
        
        System.out.print("Тональность (по умолчанию C Major): ");
        String key = scanner.nextLine().trim();
        if (!key.isEmpty()) {
            editor.setKey(key);
        }
        
        System.out.print("Темп (по умолчанию 120 BPM): ");
        String tempoInput = scanner.nextLine().trim();
        if (!tempoInput.isEmpty()) {
            try {
                editor.setTempo(Integer.parseInt(tempoInput));
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Неверный формат темпа. Оставлено значение по умолчанию.");
            }
        }
        
        compositions.put(name, editor);
        currentEditor = editor;
        System.out.println("✅ Композиция \"" + name + "\" успешно создана!");
    }
    
    /**
     * Показать все композиции
     */
    private void showAllCompositions() {
        System.out.println("\n=== ВСЕ КОМПОЗИЦИИ ===");
        if (compositions.isEmpty()) {
            System.out.println("Нет созданных композиций.");
            return;
        }
        
        List<String> names = new ArrayList<>(compositions.keySet());
        Collections.sort(names);
        
        for (int i = 0; i < names.size(); i++) {
            MusicEditor editor = compositions.get(names.get(i));
            System.out.printf("%d. %s (композитор: %s, инструментов: %d)%n",
                i + 1, names.get(i), editor.getComposer(), editor.getInstruments().size());
        }
    }
    
    /**
     * Выбор композиции для редактирования
     */
    private void selectComposition() {
        if (compositions.isEmpty()) {
            System.out.println("❌ Нет созданных композиций. Сначала создайте композицию.");
            return;
        }
        
        System.out.println("\n=== ВЫБОР КОМПОЗИЦИИ ===");
        showAllCompositions();
        
        System.out.print("\nВведите название композиции: ");
        String name = scanner.nextLine().trim();
        
        if (compositions.containsKey(name)) {
            currentEditor = compositions.get(name);
            System.out.println("✅ Выбрана композиция: " + name);
        } else {
            System.out.println("❌ Композиция с таким названием не найдена.");
        }
    }
    
    /**
     * Добавление инструмента в текущую композицию
     */
    private void addInstrument() {
        if (currentEditor == null) {
            System.out.println("❌ Сначала выберите композицию!");
            return;
        }
        
        System.out.println("\n=== ДОБАВЛЕНИЕ ИНСТРУМЕНТА ===");
        System.out.println("Выберите тип инструмента:");
        System.out.println("  1. Гитара");
        System.out.println("  2. Фортепиано");
        System.out.println("  3. Скрипка");
        System.out.print("Ваш выбор: ");
        
        int typeChoice = getUserChoice();
        MusicalInstrument instrument = null;
        
        switch (typeChoice) {
            case 1 -> instrument = createGuitar();
            case 2 -> instrument = createPiano();
            case 3 -> instrument = createViolin();
            default -> System.out.println("❌ Неверный выбор типа инструмента.");
        }
        
        if (instrument != null) {
            currentEditor.addInstrument(instrument);
            System.out.println("\n✅ Инструмент успешно добавлен!");
        }
    }
    
    /**
     * Создание гитары через фабрику
     */
    private MusicalInstrument createGuitar() {
        System.out.println("\n--- СОЗДАНИЕ ГИТАРЫ ---");
        
        System.out.print("Название инструмента: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Строй (например, Standard E, Drop D): ");
        String tuning = scanner.nextLine().trim();
        
        System.out.print("Количество струн (по умолчанию 6): ");
        String stringsInput = scanner.nextLine().trim();
        int strings = stringsInput.isEmpty() ? 6 : Integer.parseInt(stringsInput);
        
        System.out.println("Выберите тип гитары:");
        System.out.println("  1. Стандартная");
        System.out.println("  2. Акустическая");
        System.out.println("  3. Электрическая");
        System.out.print("Ваш выбор: ");
        
        int type = getUserChoice();
        int frets = 24;
        String bodyType = "Dreadnought";
        
        switch (type) {
            case 1 -> {
                System.out.print("Количество ладов (по умолчанию 24): ");
                String fretsInput = scanner.nextLine().trim();
                frets = fretsInput.isEmpty() ? 24 : Integer.parseInt(fretsInput);
                bodyType = "Dreadnought";
            }
            case 2 -> {
                bodyType = "Acoustic";
                System.out.print("Количество ладов (по умолчанию 20): ");
                String fretsInput = scanner.nextLine().trim();
                frets = fretsInput.isEmpty() ? 20 : Integer.parseInt(fretsInput);
            }
            case 3 -> {
                bodyType = "Electric";
                System.out.print("Количество ладов (по умолчанию 22): ");
                String fretsInput = scanner.nextLine().trim();
                frets = fretsInput.isEmpty() ? 22 : Integer.parseInt(fretsInput);
            }
            default -> {
                System.out.println("⚠️ Выбран стандартный тип.");
                bodyType = "Dreadnought";
                frets = 24;
            }
        }
        
        return guitarFactory.createInstrumentWithDetails(name, tuning, strings, frets, bodyType);
    }
    
    /**
     * Создание фортепиано через фабрику
     */
    private MusicalInstrument createPiano() {
        System.out.println("\n--- СОЗДАНИЕ ФОРТЕПИАНО ---");
        
        System.out.print("Название инструмента: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Строй (по умолчанию A440): ");
        String tuning = scanner.nextLine().trim();
        if (tuning.isEmpty()) tuning = "A440";
        
        System.out.print("Количество клавиш (по умолчанию 88): ");
        String keysInput = scanner.nextLine().trim();
        int keys = keysInput.isEmpty() ? 88 : Integer.parseInt(keysInput);
        
        System.out.println("Выберите тип фортепиано:");
        System.out.println("  1. Концертное (Grand)");
        System.out.println("  2. Цифровое (Digital)");
        System.out.println("  3. Кабинетное (Upright)");
        System.out.print("Ваш выбор: ");
        
        int type = getUserChoice();
        String pianoType = "Grand";
        int pedals = 3;
        
        switch (type) {
            case 1 -> pianoType = "Grand";
            case 2 -> pianoType = "Digital";
            case 3 -> pianoType = "Upright";
            default -> System.out.println("⚠️ Выбран стандартный тип (Grand).");
        }
        
        System.out.print("Количество педалей (по умолчанию 3): ");
        String pedalsInput = scanner.nextLine().trim();
        if (!pedalsInput.isEmpty()) {
            pedals = Integer.parseInt(pedalsInput);
        }
        
        return pianoFactory.createInstrumentWithDetails(name, tuning, keys, pedals, pianoType);
    }
    
    /**
     * Создание скрипки через фабрику
     */
    private MusicalInstrument createViolin() {
        System.out.println("\n--- СОЗДАНИЕ СКРИПКИ ---");
        
        System.out.print("Название инструмента: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Строй (по умолчанию G-D-A-E): ");
        String tuning = scanner.nextLine().trim();
        if (tuning.isEmpty()) tuning = "G-D-A-E";
        
        System.out.print("Количество струн (по умолчанию 4): ");
        String stringsInput = scanner.nextLine().trim();
        int strings = stringsInput.isEmpty() ? 4 : Integer.parseInt(stringsInput);
        
        System.out.print("Тип смычка (по умолчанию Bois d'harmonie): ");
        String bowType = scanner.nextLine().trim();
        if (bowType.isEmpty()) bowType = "Bois d'harmonie";
        
        return violinFactory.createInstrumentWithDetails(name, tuning, strings, bowType);
    }
    
    /**
     * Удаление инструмента из текущей композиции
     */
    private void removeInstrument() {
        if (currentEditor == null) {
            System.out.println("❌ Сначала выберите композицию!");
            return;
        }
        
        if (currentEditor.getInstruments().isEmpty()) {
            System.out.println("❌ В композиции нет инструментов!");
            return;
        }
        
        System.out.println("\n=== УДАЛЕНИЕ ИНСТРУМЕНТА ===");
        showInstruments();
        
        System.out.print("\nВведите название инструмента для удаления: ");
        String name = scanner.nextLine().trim();
        
        boolean removed = currentEditor.removeInstrument(name);
        if (removed) {
            System.out.println("✅ Инструмент \"" + name + "\" удален!");
        } else {
            System.out.println("❌ Инструмент с таким названием не найден.");
        }
    }
    
    /**
     * Редактирование инструмента
     */
    private void editInstrument() {
        if (currentEditor == null) {
            System.out.println("❌ Сначала выберите композицию!");
            return;
        }
        
        if (currentEditor.getInstruments().isEmpty()) {
            System.out.println("❌ В композиции нет инструментов!");
            return;
        }
        
        System.out.println("\n=== РЕДАКТИРОВАНИЕ ИНСТРУМЕНТА ===");
        showInstruments();
        
        System.out.print("\nВведите текущее название инструмента: ");
        String oldName = scanner.nextLine().trim();
        
        System.out.print("Новое название (оставьте пустым для пропуска): ");
        String newName = scanner.nextLine().trim();
        if (newName.isEmpty()) newName = null;
        
        System.out.print("Новый строй (оставьте пустым для пропуска): ");
        String newTuning = scanner.nextLine().trim();
        if (newTuning.isEmpty()) newTuning = null;
        
        System.out.print("Новое количество струн/клавиш (0 для пропуска): ");
        String numberInput = scanner.nextLine().trim();
        Integer newNumber = null;
        if (!numberInput.isEmpty()) {
            int num = Integer.parseInt(numberInput);
            if (num > 0) newNumber = num;
        }
        
        currentEditor.editInstrument(oldName, newName, newTuning, newNumber);
    }
    
    /**
     * Настройка всех инструментов
     */
    private void tuneInstruments() {
        if (currentEditor == null) {
            System.out.println("❌ Сначала выберите композицию!");
            return;
        }
        
        if (currentEditor.getInstruments().isEmpty()) {
            System.out.println("❌ В композиции нет инструментов для настройки!");
            return;
        }
        
        System.out.println("\n=== НАСТРОЙКА ИНСТРУМЕНТОВ ===");
        currentEditor.tuneAllInstruments();
        System.out.println("✅ Настройка завершена!");
    }
    
    /**
     * Исполнение композиции
     */
    private void playComposition() {
        if (currentEditor == null) {
            System.out.println("❌ Сначала выберите композицию!");
            return;
        }
        
        if (currentEditor.getInstruments().isEmpty()) {
            System.out.println("❌ В композиции нет инструментов для исполнения!");
            return;
        }
        
        System.out.println("\n=== ИСПОЛНЕНИЕ КОМПОЗИЦИИ ===");
        currentEditor.playComposition();
    }
    
    /**
     * Показать все инструменты в текущей композиции
     */
    private void showInstruments() {
        if (currentEditor == null) {
            System.out.println("❌ Сначала выберите композицию!");
            return;
        }
        
        System.out.println("\n=== ИНСТРУМЕНТЫ В КОМПОЗИЦИИ ===");
        currentEditor.showAllInstruments();
    }
    
    /**
     * Удаление композиции
     */
    private void deleteComposition() {
        if (compositions.isEmpty()) {
            System.out.println("❌ Нет созданных композиций.");
            return;
        }
        
        System.out.println("\n=== УДАЛЕНИЕ КОМПОЗИЦИИ ===");
        showAllCompositions();
        
        System.out.print("\nВведите название композиции для удаления: ");
        String name = scanner.nextLine().trim();
        
        if (compositions.containsKey(name)) {
            compositions.remove(name);
            if (currentEditor != null && currentEditor.getCompositionName().equals(name)) {
                currentEditor = null;
            }
            System.out.println("✅ Композиция \"" + name + "\" удалена!");
        } else {
            System.out.println("❌ Композиция с таким названием не найдена.");
        }
    }
}