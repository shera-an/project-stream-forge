package io.hammerhall.streamforge.domain.store;

/**
 * Откуда пришёл клиент: {@link #ORGANIC} — сам, {@link #SEARCH} — из поисковика, {@link #ADS} — по рекламе,
 * {@link #SOCIAL} — из соцсетей, {@link #REFERRAL} — по приглашению, {@link #OFFLINE} — не из сети.
 */
public enum AcquisitionChannel {
    ORGANIC("organic"),
    SEARCH("search"),
    ADS("ads"),
    SOCIAL("social"),
    REFERRAL("referral"),
    OFFLINE("offline");

    private final String label;

    AcquisitionChannel(String label) {
        this.label = label;
    }

    /** Как источник записан в данных. */
    public String label() {
        return label;
    }

    /** Источник по записи в данных: {@code referral} → {@link #REFERRAL}. */
    public static AcquisitionChannel of(String label) {
        for (AcquisitionChannel value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого источника клиента: " + label);
    }
}
