package ui;

/**
 * Перечисление опций главного меню
 */
public enum MenuOption {
    CREATE_COMPOSITION(1, "Создать новую композицию"),
    SHOW_COMPOSITIONS(2, "Показать все композиции"),
    SELECT_COMPOSITION(3, "Выбрать композицию для редактирования"),
    ADD_INSTRUMENT(4, "Добавить инструмент в композицию"),
    REMOVE_INSTRUMENT(5, "Удалить инструмент из композиции"),
    EDIT_INSTRUMENT(6, "Редактировать инструмент"),
    TUNE_INSTRUMENTS(7, "Настроить все инструменты"),
    PLAY_COMPOSITION(8, "Исполнить композицию"),
    SHOW_INSTRUMENTS(9, "Показать все инструменты"),
    DELETE_COMPOSITION(10, "Удалить композицию"),
    EXIT(0, "Выйти из программы");
    
    private final int code;
    private final String description;
    
    MenuOption(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public int getCode() { return code; }
    public String getDescription() { return description; }
    
    public static MenuOption fromCode(int code) {
        for (MenuOption option : values()) {
            if (option.code == code) {
                return option;
            }
        }
        return null;
    }
}