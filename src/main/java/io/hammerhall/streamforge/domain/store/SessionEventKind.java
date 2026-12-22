package io.hammerhall.streamforge.domain.store;

/**
 * Событие сессии: {@link #VIEW} — открыли карточку товара, {@link #SEARCH} — искали по сайту, {@link #ADD_TO_CART} —
 * положили в корзину, {@link #REMOVE_FROM_CART} — убрали из корзины, {@link #CHECKOUT} — оформили, {@link #PAYMENT} —
 * попытка оплаты.
 */
public enum SessionEventKind {
    VIEW("view"),
    SEARCH("search"),
    ADD_TO_CART("add_to_cart"),
    REMOVE_FROM_CART("remove_from_cart"),
    CHECKOUT("checkout"),
    PAYMENT("payment");

    private final String label;

    SessionEventKind(String label) {
        this.label = label;
    }

    /** Как событие записано в данных. */
    public String label() {
        return label;
    }

    /** Событие по записи в данных: {@code add_to_cart} → {@link #ADD_TO_CART}. */
    public static SessionEventKind of(String label) {
        for (SessionEventKind value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого события сессии: " + label);
    }
}
