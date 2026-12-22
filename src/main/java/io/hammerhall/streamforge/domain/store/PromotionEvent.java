package io.hammerhall.streamforge.domain.store;

/**
 * Торговое событие, к которому приурочена акция: {@link #ELEVEN_ELEVEN} — 11 ноября, {@link #BLACK_FRIDAY} — «чёрная
 * пятница», {@link #NEW_YEAR} — Новый год, {@link #WINTER_SALE} — зимняя распродажа, {@link #DEFENDER_DAY} — 23
 * февраля, {@link #WOMENS_DAY} — 8 Марта, {@link #MAY_HOLIDAYS} — майские праздники, {@link #SUMMER_SALE} — летняя
 * распродажа, {@link #BACK_TO_SCHOOL} — «снова в школу».
 */
public enum PromotionEvent {
    ELEVEN_ELEVEN("eleven_eleven"),
    BLACK_FRIDAY("black_friday"),
    NEW_YEAR("new_year"),
    WINTER_SALE("winter_sale"),
    DEFENDER_DAY("feb23"),
    WOMENS_DAY("mar8"),
    MAY_HOLIDAYS("may_holidays"),
    SUMMER_SALE("summer_sale"),
    BACK_TO_SCHOOL("back_to_school");

    private final String label;

    PromotionEvent(String label) {
        this.label = label;
    }

    /** Как событие записано в данных. */
    public String label() {
        return label;
    }

    /** Событие по записи в данных: {@code mar8} → {@link #WOMENS_DAY}. */
    public static PromotionEvent of(String label) {
        for (PromotionEvent value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого торгового события: " + label);
    }
}
