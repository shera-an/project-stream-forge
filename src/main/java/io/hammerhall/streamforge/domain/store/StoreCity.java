package io.hammerhall.streamforge.domain.store;

import java.time.ZoneId;
import java.util.Objects;

/**
 * Город России, где есть покупатели и склады магазина. Имя — с приставкой, чтобы не путать с городом из набора «Мир».
 *
 * @param id              номер города
 * @param nameRu          название по-русски
 * @param nameEn          название по-английски
 * @param regionRu        субъект РФ по-русски
 * @param regionEn        субъект РФ по-английски
 * @param federalDistrict федеральный округ
 * @param latitude        широта центра, градусы
 * @param longitude       долгота центра, градусы
 * @param timezone        часовой пояс — по нему местное время покупателя
 * @param population      население, человек — оценка
 * @param airportCode     код главного аэропорта города: {@code SVO}
 */
public record StoreCity(int id, String nameRu, String nameEn, String regionRu, String regionEn,
                        FederalDistrict federalDistrict, double latitude, double longitude, ZoneId timezone,
                        int population, String airportCode) {
    public StoreCity {
        Objects.requireNonNull(nameRu, "nameRu");
        Objects.requireNonNull(nameEn, "nameEn");
        Objects.requireNonNull(regionRu, "regionRu");
        Objects.requireNonNull(regionEn, "regionEn");
        Objects.requireNonNull(federalDistrict, "federalDistrict");
        Objects.requireNonNull(timezone, "timezone");
        Objects.requireNonNull(airportCode, "airportCode");
    }
}
