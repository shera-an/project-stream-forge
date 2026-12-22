package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Движение товара на складе — строка складского журнала. Остаток на момент — сумма количеств движений до него.
 *
 * <p>Перемещение внутри склада и переброска между складами — это не одна строка, а две и больше: минус там, откуда
 * взяли, и плюс там, куда положили.
 *
 * @param id          номер движения: растёт вместе со временем
 * @param at          момент
 * @param warehouseId номер склада
 * @param cellId      номер ячейки; {@code null} — вне ячеек (зона приёмки)
 * @param productId   номер товара
 * @param batchId     номер партии — одной поставки этого товара
 * @param kind        вид движения
 * @param qty         штук: плюс — приход, минус — расход; нулём не бывает
 * @param document    вид документа, по которому прошло движение; {@code null} — без документа
 * @param documentId  номер документа; {@code null} — без документа
 */
public record StockMovement(long id, Instant at, int warehouseId, Integer cellId, int productId, int batchId,
                            MovementKind kind, int qty, MovementDocument document, Long documentId) {
    public StockMovement {
        Objects.requireNonNull(at, "at");
        Objects.requireNonNull(kind, "kind");
    }
}
