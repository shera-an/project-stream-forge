package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Платёж по заказу: попытка оплаты — удачная или нет — либо возврат денег.
 *
 * @param id           номер платежа: растёт вместе со временем
 * @param orderId      номер заказа
 * @param seq          номер платежа в заказе: 1, 2, …
 * @param method       способ
 * @param installments на сколько месяцев рассрочка; {@code null} — не рассрочка или возврат
 * @param amount       сумма, ₽; у возврата — с минусом
 * @param status       чем кончился
 * @param at           момент
 */
public record Payment(int id, int orderId, int seq, PaymentMethod method, Integer installments, BigDecimal amount,
                      PaymentStatus status, Instant at) {
    public Payment {
        Objects.requireNonNull(method, "method");
        Objects.requireNonNull(amount, "amount");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(at, "at");
    }
}
