package io.hammerhall.streamforge.domain.store;

import java.util.Objects;

/**
 * Категория товаров — узел дерева: у корня «Все товары» родителя нет, товары лежат только в листьях. Родитель в
 * таблице стоит раньше своих потомков.
 *
 * @param id       номер категории
 * @param parentId номер родительской категории; {@code null} — корень
 * @param level    уровень: 1 — корень, 6 — самый глубокий
 * @param nameRu   название по-русски
 * @param nameEn   название по-английски
 */
public record Category(int id, Integer parentId, int level, String nameRu, String nameEn) {
    public Category {
        Objects.requireNonNull(nameRu, "nameRu");
        Objects.requireNonNull(nameEn, "nameEn");
    }
}
