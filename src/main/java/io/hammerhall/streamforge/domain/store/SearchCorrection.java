package io.hammerhall.streamforge.domain.store;

/**
 * Что исправил поиск в запросе: {@link #NONE} — ничего, {@link #TYPO} — опечатку, {@link #LAYOUT} — раскладку
 * клавиатуры, {@link #TRANSLIT} — транслит.
 */
public enum SearchCorrection {
    NONE("none"),
    TYPO("typo"),
    LAYOUT("layout"),
    TRANSLIT("translit");

    private final String label;

    SearchCorrection(String label) {
        this.label = label;
    }

    /** Как исправление записано в данных. */
    public String label() {
        return label;
    }

    /** Исправление по записи в данных: {@code typo} → {@link #TYPO}. */
    public static SearchCorrection of(String label) {
        for (SearchCorrection value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида исправления: " + label);
    }
}
