package io.hammerhall.streamforge.domain.store;

/**
 * Откуда пришли на сайт в этот раз: {@link #DIRECT} — набрали адрес или из закладок, {@link #SEARCH} — внешний
 * поисковик, {@link #ADS} — реклама, {@link #SOCIAL} — соцсети, {@link #EMAIL} — письмо, {@link #PUSH} — уведомление,
 * {@link #REFERRAL} — ссылка с другого сайта.
 */
public enum TrafficSource {
    DIRECT("direct"),
    SEARCH("search"),
    ADS("ads"),
    SOCIAL("social"),
    EMAIL("email"),
    PUSH("push"),
    REFERRAL("referral");

    private final String label;

    TrafficSource(String label) {
        this.label = label;
    }

    /** Как источник записан в данных. */
    public String label() {
        return label;
    }

    /** Источник по записи в данных: {@code push} → {@link #PUSH}. */
    public static TrafficSource of(String label) {
        for (TrafficSource value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого источника перехода: " + label);
    }
}
