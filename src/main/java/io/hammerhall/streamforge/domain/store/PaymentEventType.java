package io.hammerhall.streamforge.domain.store;

/**
 * О чём сообщает вебхук платёжного шлюза: {@link #AUTHORIZED} — деньги удержаны, {@link #SUCCEEDED} — списаны,
 * {@link #FAILED} — отказ, {@link #REFUNDED} — возвращены, {@link #CANCELLED} — платёж отменён.
 */
public enum PaymentEventType {
    AUTHORIZED("payment.authorized"),
    SUCCEEDED("payment.succeeded"),
    FAILED("payment.failed"),
    REFUNDED("payment.refunded"),
    CANCELLED("payment.cancelled");

    private final String label;

    PaymentEventType(String label) {
        this.label = label;
    }

    /** Как тип записан в данных. */
    public String label() {
        return label;
    }

    /** Тип по записи в данных: {@code payment.succeeded} → {@link #SUCCEEDED}. */
    public static PaymentEventType of(String label) {
        for (PaymentEventType value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого типа события: " + label);
    }
}
