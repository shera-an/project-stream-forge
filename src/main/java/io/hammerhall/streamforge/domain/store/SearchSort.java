package io.hammerhall.streamforge.domain.store;

/** Сортировка выдачи: по релевантности, сначала дешёвые, сначала дорогие, сначала новые. */
public enum SearchSort {
    RELEVANCE("relevance"),
    PRICE_ASC("price_asc"),
    PRICE_DESC("price_desc"),
    NEW("new");

    private final String label;

    SearchSort(String label) {
        this.label = label;
    }

    /** Как сортировка записана в данных. */
    public String label() {
        return label;
    }

    /** Сортировка по записи в данных: {@code price_asc} → {@link #PRICE_ASC}. */
    public static SearchSort of(String label) {
        for (SearchSort value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида сортировки: " + label);
    }
}
