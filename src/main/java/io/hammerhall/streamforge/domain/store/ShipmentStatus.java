package io.hammerhall.streamforge.domain.store;

/**
 * Статус отгрузки: {@link #PLANNED} — запланирована, {@link #SHIPPED} — передана перевозчику, {@link #IN_TRANSIT} — в
 * пути, {@link #DELIVERED} — вручена, {@link #RETURNED} — вернулась на склад, {@link #LOST} — потеряна.
 */
public enum ShipmentStatus {
    PLANNED("planned"),
    SHIPPED("shipped"),
    IN_TRANSIT("in_transit"),
    DELIVERED("delivered"),
    RETURNED("returned"),
    LOST("lost");

    private final String label;

    ShipmentStatus(String label) {
        this.label = label;
    }

    /** Как статус записан в данных. */
    public String label() {
        return label;
    }

    /** Статус по записи в данных: {@code in_transit} → {@link #IN_TRANSIT}. */
    public static ShipmentStatus of(String label) {
        for (ShipmentStatus value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого статуса отгрузки: " + label);
    }
}
