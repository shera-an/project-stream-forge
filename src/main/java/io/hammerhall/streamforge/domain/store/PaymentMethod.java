package io.hammerhall.streamforge.domain.store;

/**
 * Способ оплаты: {@link #CARD} — карта, {@link #SBP} — Система быстрых платежей, {@link #INSTALLMENT} — рассрочка,
 * {@link #CASH_ON_DELIVERY} — при получении, {@link #GIFT_CARD} — подарочный сертификат, {@link #POINTS} — баллы.
 */
public enum PaymentMethod {
    CARD("card"),
    SBP("sbp"),
    INSTALLMENT("installment"),
    CASH_ON_DELIVERY("cash_on_delivery"),
    GIFT_CARD("gift_card"),
    POINTS("points");

    private final String label;

    PaymentMethod(String label) {
        this.label = label;
    }

    /** Как способ записан в данных. */
    public String label() {
        return label;
    }

    /** Способ по записи в данных: {@code cash_on_delivery} → {@link #CASH_ON_DELIVERY}. */
    public static PaymentMethod of(String label) {
        for (PaymentMethod value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого способа оплаты: " + label);
    }
}
