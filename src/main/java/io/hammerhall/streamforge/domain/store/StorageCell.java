package io.hammerhall.streamforge.domain.store;

import java.util.Objects;

/**
 * Ячейка хранения хаба, распределительного центра или городского склада; у пунктов выдачи ячеек нет.
 *
 * @param id          номер ячейки
 * @param warehouseId номер склада
 * @param zone        зона хранения
 * @param code        адрес: зона, стеллаж, полка, ячейка — {@code P-001-1-01}
 * @param rack        стеллаж
 * @param shelf       полка (ярус), 1 — нижняя
 * @param cell        место на полке
 * @param maxWeightKg предельный вес, кг
 * @param maxVolumeL  предельный объём, л
 */
public record StorageCell(int id, int warehouseId, StorageZone zone, String code, int rack, int shelf, int cell,
                          int maxWeightKg, int maxVolumeL) {
    public StorageCell {
        Objects.requireNonNull(zone, "zone");
        Objects.requireNonNull(code, "code");
    }
}
