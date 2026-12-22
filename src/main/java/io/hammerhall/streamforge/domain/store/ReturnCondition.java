package io.hammerhall.streamforge.domain.store;

/** Состояние возвращённого товара: новый, вскрыт, был в деле, повреждён. */
public enum ReturnCondition {
    NEW("new"),
    OPENED("opened"),
    USED("used"),
    DAMAGED("damaged");

    private final String label;

    ReturnCondition(String label) {
        this.label = label;
    }

    /** Как состояние записано в данных. */
    public String label() {
        return label;
    }

    /** Состояние по записи в данных: {@code opened} → {@link #OPENED}. */
    public static ReturnCondition of(String label) {
        for (ReturnCondition value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого состояния товара: " + label);
    }
}
