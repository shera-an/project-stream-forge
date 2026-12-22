package io.hammerhall.streamforge.domain.store;

/**
 * Зона хранения на складе: {@link #PALLET} — паллеты, {@link #SHELF} — полки, {@link #MEZZANINE} — мезонин,
 * {@link #OVERSIZE} — крупногабарит, {@link #RETURNS} — возвраты.
 */
public enum StorageZone {
    PALLET("pallet"),
    SHELF("shelf"),
    MEZZANINE("mezzanine"),
    OVERSIZE("oversize"),
    RETURNS("returns");

    private final String label;

    StorageZone(String label) {
        this.label = label;
    }

    /** Как зона записана в данных. */
    public String label() {
        return label;
    }

    /** Зона по записи в данных: {@code pallet} → {@link #PALLET}. */
    public static StorageZone of(String label) {
        for (StorageZone value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такой зоны хранения: " + label);
    }
}
