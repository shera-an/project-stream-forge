package io.hammerhall.streamforge.domain.store;

import java.util.Objects;

/**
 * Бренд. Все бренды выдуманы.
 *
 * @param id            номер бренда
 * @param name          название латиницей
 * @param originCountry страна бренда, две буквы ISO 3166-1: {@code SE}
 * @param tier          ценовой уровень
 * @param privateLabel  {@code true} — собственная марка магазина
 */
public record Brand(int id, String name, String originCountry, BrandTier tier, boolean privateLabel) {
    public Brand {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(originCountry, "originCountry");
        Objects.requireNonNull(tier, "tier");
    }
}
