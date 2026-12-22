package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Строка заказа: один товар в заказе. Продавец — магазин или продавец маркетплейса.
 *
 * @param orderId     номер заказа
 * @param lineNo      номер строки в заказе: 1, 2, …
 * @param productId   номер товара
 * @param sellerId    номер продавца маркетплейса; {@code null} — продаёт сам магазин
 * @param qty         штук
 * @param unitPrice   цена за штуку в момент заказа, ₽
 * @param discount    скидка на всю строку, ₽
 * @param vatRate     ставка НДС, %; 0 — продавец без НДС
 * @param vatAmount   НДС внутри суммы строки после скидки, ₽
 * @param warehouseId номер склада, с которого собирают; {@code null} — отправляет сам продавец
 * @param promoId     номер акции, давшей скидку; {@code null} — без акции
 */
public record OrderItem(int orderId, int lineNo, int productId, Integer sellerId, int qty, BigDecimal unitPrice,
                        BigDecimal discount, int vatRate, BigDecimal vatAmount, Integer warehouseId, Integer promoId) {
    public OrderItem {
        Objects.requireNonNull(unitPrice, "unitPrice");
        Objects.requireNonNull(discount, "discount");
        Objects.requireNonNull(vatAmount, "vatAmount");
    }
}
