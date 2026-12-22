package io.hammerhall.streamforge.domain.store;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Склад или пункт выдачи. Сеть — дерево: федеральный хаб снабжает распределительные центры, те — городские склады и
 * часть пунктов выдачи, городские склады — остальные пункты.
 *
 * @param id        номер склада
 * @param parentId  номер склада, который его снабжает; {@code null} — федеральный хаб
 * @param kind      вид склада
 * @param code      код: {@code HUB-ZIA}
 * @param nameRu    название по-русски
 * @param nameEn    название по-английски
 * @param cityId    номер города
 * @param latitude  широта, градусы
 * @param longitude долгота, градусы
 * @param openedOn  день открытия
 * @param closedOn  день закрытия; {@code null} — работает
 */
public record Warehouse(int id, Integer parentId, WarehouseKind kind, String code, String nameRu, String nameEn,
                        int cityId, double latitude, double longitude, LocalDate openedOn, LocalDate closedOn) {
    public Warehouse {
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(code, "code");
        Objects.requireNonNull(nameRu, "nameRu");
        Objects.requireNonNull(nameEn, "nameEn");
        Objects.requireNonNull(openedOn, "openedOn");
    }
}
