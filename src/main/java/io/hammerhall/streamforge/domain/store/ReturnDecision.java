package io.hammerhall.streamforge.domain.store;

/** Решение по возврату: вернуть деньги, заменить товар, починить, отказать. */
public enum ReturnDecision {
    REFUND("refund"),
    REPLACE("replace"),
    REPAIR("repair"),
    REJECTED("rejected");

    private final String label;

    ReturnDecision(String label) {
        this.label = label;
    }

    /** Как решение записано в данных. */
    public String label() {
        return label;
    }

    /** Решение по записи в данных: {@code refund} → {@link #REFUND}. */
    public static ReturnDecision of(String label) {
        for (ReturnDecision value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого решения по возврату: " + label);
    }
}
