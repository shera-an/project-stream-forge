package io.hammerhall.streamforge.domain.store;

/**
 * Чем кончился платёж: {@link #AUTHORIZED} — деньги удержаны, ещё не списаны; {@link #SUCCEEDED} — списаны;
 * {@link #FAILED} — банк отказал; {@link #CANCELLED} — покупатель не подтвердил; {@link #REFUNDED} — это возврат
 * денег, его сумма отрицательна.
 */
public enum PaymentStatus {
    AUTHORIZED("authorized"),
    SUCCEEDED("succeeded"),
    FAILED("failed"),
    REFUNDED("refunded"),
    CANCELLED("cancelled");

    private final String label;

    PaymentStatus(String label) {
        this.label = label;
    }

    /** Как статус записан в данных. */
    public String label() {
        return label;
    }

    /** Статус по записи в данных: {@code succeeded} → {@link #SUCCEEDED}. */
    public static PaymentStatus of(String label) {
        for (PaymentStatus value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого статуса платежа: " + label);
    }
}
