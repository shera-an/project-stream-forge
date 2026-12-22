package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Отгрузка — посылка перевозчику. В заказе их бывает несколько: товар магазина и товар продавца едут отдельно.
 *
 * @param id          номер отгрузки
 * @param orderId     номер заказа
 * @param warehouseId номер склада отгрузки
 * @param carrierId   номер перевозчика
 * @param plannedAt   плановая отгрузка
 * @param shippedAt   отгружена; {@code null} — ещё нет
 * @param deliveredAt доставлена; {@code null} — не доставлена или потеряна
 * @param status      статус
 * @param weightG     вес, г
 * @param boxes       мест
 */
public record Shipment(int id, int orderId, int warehouseId, int carrierId, Instant plannedAt, Instant shippedAt,
                       Instant deliveredAt, ShipmentStatus status, int weightG, int boxes) {
    public Shipment {
        Objects.requireNonNull(plannedAt, "plannedAt");
        Objects.requireNonNull(status, "status");
    }
}
