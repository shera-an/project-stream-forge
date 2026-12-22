package io.hammerhall.streamforge.domain.store;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Товар: один вариант модели. Комплект — тоже товар.
 *
 * @param id             номер товара
 * @param sku            артикул магазина: {@code KR35040904}
 * @param ean13          штрихкод, 13 цифр; у комплекта — внутренний, начинается с 2
 * @param brandId        номер бренда
 * @param categoryId     номер категории — всегда лист дерева
 * @param nameRu         название по-русски
 * @param nameEn         название по-английски
 * @param modelLine      модельная линейка бренда: {@code Rigel Plus}
 * @param generation     поколение модели в линейке: 1, 2, …
 * @param launchedOn     начало продаж
 * @param discontinuedOn день снятия с продажи; {@code null} — продаётся
 * @param weightG        вес в упаковке, г
 * @param lengthMm       длина упаковки, мм
 * @param widthMm        ширина упаковки, мм
 * @param heightMm       высота упаковки, мм
 * @param warrantyMonths гарантия, месяцев
 * @param bundle         {@code true} — комплект
 */
public record Product(int id, String sku, String ean13, int brandId, int categoryId, String nameRu, String nameEn,
                      String modelLine, int generation, LocalDate launchedOn, LocalDate discontinuedOn, int weightG,
                      int lengthMm, int widthMm, int heightMm, int warrantyMonths, boolean bundle) {
    public Product {
        Objects.requireNonNull(sku, "sku");
        Objects.requireNonNull(ean13, "ean13");
        Objects.requireNonNull(nameRu, "nameRu");
        Objects.requireNonNull(nameEn, "nameEn");
        Objects.requireNonNull(modelLine, "modelLine");
        Objects.requireNonNull(launchedOn, "launchedOn");
    }
}
