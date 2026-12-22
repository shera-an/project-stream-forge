package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Заказ. Моменты этапов — {@code null}, пока заказ до этапа не дошёл; если этап проходили дважды, — последний раз. Все
 * переходы по порядку — в журнале статусов, {@link OrderStatusChange}.
 *
 * <p>{@code totalAmount = itemsAmount − discountAmount + deliveryAmount}; {@code itemsAmount} — сумма
 * {@code unitPrice × qty} строк заказа, {@code discountAmount} — сумма их скидок.
 *
 * @param id             номер заказа: растёт вместе со временем создания
 * @param customerId     номер клиента
 * @param addressId      номер адреса доставки; {@code null} — самовывоз
 * @param pickupPointId  номер пункта выдачи (склад вида {@code PICKUP_POINT}); {@code null} — курьер или почта
 * @param sessionId      номер сессии сайта или приложения; {@code null} — заказ по телефону или сессия не записана
 * @param channel        канал
 * @param deliveryMethod способ получения
 * @param createdAt      создан
 * @param paidAt         оплачен; при оплате при получении — момент получения; {@code null} — не оплачен
 * @param assembledAt    собран; {@code null} — ещё нет
 * @param shippedAt      отправлен; {@code null} — ещё нет
 * @param deliveredAt    получен; {@code null} — не получен
 * @param cancelledAt    отменён; {@code null} — не отменён
 * @param estimatedAt    обещанный покупателю срок получения
 * @param status         статус на «сейчас» набора
 * @param promoCode      введённый промокод; {@code null} — не вводили
 * @param itemsAmount    сумма строк до скидок, ₽
 * @param discountAmount скидка, ₽
 * @param deliveryAmount доставка, ₽
 * @param vatAmount      НДС внутри итога, ₽
 * @param totalAmount    итого к оплате, ₽
 */
public record Order(int id, int customerId, Integer addressId, Integer pickupPointId, Integer sessionId,
                    OrderChannel channel, DeliveryMethod deliveryMethod, Instant createdAt, Instant paidAt,
                    Instant assembledAt, Instant shippedAt, Instant deliveredAt, Instant cancelledAt,
                    Instant estimatedAt, OrderStatus status, String promoCode, BigDecimal itemsAmount,
                    BigDecimal discountAmount, BigDecimal deliveryAmount, BigDecimal vatAmount,
                    BigDecimal totalAmount) {
    public Order {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(deliveryMethod, "deliveryMethod");
        Objects.requireNonNull(createdAt, "createdAt");
        Objects.requireNonNull(estimatedAt, "estimatedAt");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(itemsAmount, "itemsAmount");
        Objects.requireNonNull(discountAmount, "discountAmount");
        Objects.requireNonNull(deliveryAmount, "deliveryAmount");
        Objects.requireNonNull(vatAmount, "vatAmount");
        Objects.requireNonNull(totalAmount, "totalAmount");
    }
}
