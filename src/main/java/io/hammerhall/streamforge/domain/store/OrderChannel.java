package io.hammerhall.streamforge.domain.store;

/** Канал заказа: сайт, приложение, телефон. В данных — {@code web}, {@code app}, {@code phone}. */
public enum OrderChannel {
    WEB("web"),
    APP("app"),
    PHONE("phone");

    private final String label;

    OrderChannel(String label) {
        this.label = label;
    }

    /** Как канал записан в данных. */
    public String label() {
        return label;
    }

    /** Канал по записи в данных: {@code web} → {@link #WEB}. */
    public static OrderChannel of(String label) {
        for (OrderChannel value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого канала заказа: " + label);
    }
}
