package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Акция магазина. Периоды акций пересекаются: в один день идут десятки. По какой акции дана скидка на строку заказа,
 * сказано в самой строке — {@code OrderItem.promoId()}; заказ с такой строкой всегда создан в период акции.
 *
 * @param id             номер акции
 * @param kind           механика
 * @param nameRu         название по-русски
 * @param nameEn         название по-английски
 * @param event          торговое событие; {@code null} — обычная акция
 * @param discountPct    скидка, %; {@code null} — скидка не в процентах
 * @param discountAmount скидка, ₽: с каждой штуки, у промокода — с заказа; {@code null} — скидка не в рублях
 * @param buyQty         «n+m»: сколько купить; {@code null} — другая механика
 * @param freeQty        «n+m»: сколько из купленных бесплатно; {@code null} — другая механика
 * @param promoCode      промокод; {@code null} — код не нужен
 * @param minOrderAmount наименьшая сумма заказа, ₽; {@code null} — любая
 * @param validFrom      начало, включительно
 * @param validTo        конец, не включительно
 * @param stackable      {@code true} — складывается с другими такими же акциями
 */
public record Promotion(int id, PromotionKind kind, String nameRu, String nameEn, PromotionEvent event,
                        BigDecimal discountPct, BigDecimal discountAmount, Integer buyQty, Integer freeQty,
                        String promoCode, BigDecimal minOrderAmount, Instant validFrom, Instant validTo,
                        boolean stackable) {
    public Promotion {
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(nameRu, "nameRu");
        Objects.requireNonNull(nameEn, "nameEn");
        Objects.requireNonNull(validFrom, "validFrom");
        Objects.requireNonNull(validTo, "validTo");
    }
}
