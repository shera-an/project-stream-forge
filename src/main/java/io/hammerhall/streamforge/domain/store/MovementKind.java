package io.hammerhall.streamforge.domain.store;

/**
 * Вид складского движения. Знак количества — часть вида: {@link #RECEIPT} — приёмка от поставщика (+); {@link #MOVE} —
 * перемещение внутри склада: минус с прежнего места, плюс на новом; {@link #TRANSFER_OUT} — ушло на другой склад (−);
 * {@link #TRANSFER_IN} — пришло с другого склада (+); {@link #PICK} — отбор из ячейки под заказ (−); {@link #SHIP} —
 * отгрузка прямо из зоны приёмки, мимо ячеек (−); {@link #CUSTOMER_RETURN} — вернулось от покупателя (+);
 * {@link #WRITEOFF} — списание (−); {@link #INVENTORY} — поправка по пересчёту (+ или −).
 */
public enum MovementKind {
    RECEIPT("receipt"),
    MOVE("move"),
    TRANSFER_OUT("transfer_out"),
    TRANSFER_IN("transfer_in"),
    PICK("pick"),
    SHIP("ship"),
    CUSTOMER_RETURN("customer_return"),
    WRITEOFF("writeoff"),
    INVENTORY("inventory");

    private final String label;

    MovementKind(String label) {
        this.label = label;
    }

    /** Как вид записан в данных. */
    public String label() {
        return label;
    }

    /** Вид по записи в данных: {@code transfer_out} → {@link #TRANSFER_OUT}. */
    public static MovementKind of(String label) {
        for (MovementKind value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида движения: " + label);
    }
}
