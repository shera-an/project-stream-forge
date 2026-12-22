package io.hammerhall.streamforge.domain.store;

/**
 * Механика акции: {@link #PERCENT} — скидка в процентах, {@link #AMOUNT} — скидка в рублях с каждой штуки,
 * {@link #N_PLUS_M} — «купи n, из них m бесплатно», {@link #BUNDLE} — скидка на товары, купленные вместе,
 * {@link #PROMOCODE} — скидка по коду, {@link #GIFT} — подарок без скидки.
 */
public enum PromotionKind {
    PERCENT("percent"),
    AMOUNT("amount"),
    N_PLUS_M("n_plus_m"),
    BUNDLE("bundle"),
    PROMOCODE("promocode"),
    GIFT("gift");

    private final String label;

    PromotionKind(String label) {
        this.label = label;
    }

    /** Как механика записана в данных. */
    public String label() {
        return label;
    }

    /** Механика по записи в данных: {@code n_plus_m} → {@link #N_PLUS_M}. */
    public static PromotionKind of(String label) {
        for (PromotionKind value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такой механики акции: " + label);
    }
}
