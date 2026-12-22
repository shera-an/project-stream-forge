package io.hammerhall.streamforge.domain.store;

/**
 * Почему товар вернули: {@link #DEFECT} — брак, {@link #NOT_AS_DESCRIBED} — не соответствует описанию,
 * {@link #CHANGED_MIND} — передумал, {@link #WRONG_ITEM} — привезли не то, {@link #DAMAGED_IN_DELIVERY} — повредили в
 * пути, {@link #LATE_DELIVERY} — привезли поздно.
 */
public enum ReturnReason {
    DEFECT("defect"),
    NOT_AS_DESCRIBED("not_as_described"),
    CHANGED_MIND("changed_mind"),
    WRONG_ITEM("wrong_item"),
    DAMAGED_IN_DELIVERY("damaged_in_delivery"),
    LATE_DELIVERY("late_delivery");

    private final String label;

    ReturnReason(String label) {
        this.label = label;
    }

    /** Как причина записана в данных. */
    public String label() {
        return label;
    }

    /** Причина по записи в данных: {@code changed_mind} → {@link #CHANGED_MIND}. */
    public static ReturnReason of(String label) {
        for (ReturnReason value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такой причины возврата: " + label);
    }
}
