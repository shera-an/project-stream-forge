package io.hammerhall.streamforge.domain.store;

/** Ценовой уровень бренда: бюджетный, средний, премиум. В данных — {@code budget}, {@code mid}, {@code premium}. */
public enum BrandTier {
    BUDGET("budget"),
    MID("mid"),
    PREMIUM("premium");

    private final String label;

    BrandTier(String label) {
        this.label = label;
    }

    /** Как уровень записан в данных. */
    public String label() {
        return label;
    }

    /** Уровень по записи в данных: {@code premium} → {@link #PREMIUM}. */
    public static BrandTier of(String label) {
        for (BrandTier value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого ценового уровня: " + label);
    }
}
