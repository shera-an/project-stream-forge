package io.hammerhall.streamforge.domain.store;

/**
 * Вид склада — ступень сети: {@link #HUB} — федеральный хаб (один), {@link #DC} — распределительный центр округа,
 * {@link #WAREHOUSE} — городской склад, {@link #PICKUP_POINT} — пункт выдачи.
 */
public enum WarehouseKind {
    HUB("hub"),
    DC("dc"),
    WAREHOUSE("warehouse"),
    PICKUP_POINT("pickup_point");

    private final String label;

    WarehouseKind(String label) {
        this.label = label;
    }

    /** Как вид записан в данных. */
    public String label() {
        return label;
    }

    /** Вид по записи в данных: {@code pickup_point} → {@link #PICKUP_POINT}. */
    public static WarehouseKind of(String label) {
        for (WarehouseKind value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида склада: " + label);
    }
}
