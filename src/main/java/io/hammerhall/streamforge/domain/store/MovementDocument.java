package io.hammerhall.streamforge.domain.store;

/**
 * Документ, по которому прошло складское движение: заказ поставщику, заказ покупателя, возврат, переброска между
 * складами, пересчёт.
 */
public enum MovementDocument {
    PURCHASE_ORDER("purchase_order"),
    ORDER("order"),
    RETURN("return"),
    TRANSFER("transfer"),
    INVENTORY("inventory");

    private final String label;

    MovementDocument(String label) {
        this.label = label;
    }

    /** Как документ записан в данных. */
    public String label() {
        return label;
    }

    /** Документ по записи в данных: {@code purchase_order} → {@link #PURCHASE_ORDER}. */
    public static MovementDocument of(String label) {
        for (MovementDocument value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида документа: " + label);
    }
}
