package io.hammerhall.streamforge.domain.store;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Цена магазина на товар в один из периодов. Периоды одного товара идут встык: конец одного — начало следующего, без
 * разрывов и наложений; у соседних периодов цены разные.
 *
 * @param productId номер товара
 * @param validFrom начало действия, включительно
 * @param validTo   конец действия, не включительно; {@code null} — действует дальше
 * @param price     цена за штуку с НДС, ₽
 */
public record Price(int productId, Instant validFrom, Instant validTo, BigDecimal price) {
    public Price {
        Objects.requireNonNull(validFrom, "validFrom");
        Objects.requireNonNull(price, "price");
    }
}
