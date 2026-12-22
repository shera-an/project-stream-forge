package io.hammerhall.streamforge.domain.store;

/** Способ получения заказа: курьер, пункт выдачи, почта. В данных — {@code courier}, {@code pickup}, {@code post}. */
public enum DeliveryMethod {
    COURIER("courier"),
    PICKUP("pickup"),
    POST("post");

    private final String label;

    DeliveryMethod(String label) {
        this.label = label;
    }

    /** Как способ записан в данных. */
    public String label() {
        return label;
    }

    /** Способ по записи в данных: {@code pickup} → {@link #PICKUP}. */
    public static DeliveryMethod of(String label) {
        for (DeliveryMethod value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого способа получения: " + label);
    }
}
