package io.hammerhall.streamforge.domain.store;

/** Федеральный округ России. В данных — {@code central}, {@code northwest}, …, {@code far_east}. */
public enum FederalDistrict {
    CENTRAL("central"),
    NORTHWEST("northwest"),
    SOUTH("south"),
    NORTH_CAUCASUS("north_caucasus"),
    VOLGA("volga"),
    URAL("ural"),
    SIBERIA("siberia"),
    FAR_EAST("far_east");

    private final String label;

    FederalDistrict(String label) {
        this.label = label;
    }

    /** Как округ записан в данных. */
    public String label() {
        return label;
    }

    /** Округ по записи в данных: {@code far_east} → {@link #FAR_EAST}. */
    public static FederalDistrict of(String label) {
        for (FederalDistrict value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого федерального округа: " + label);
    }
}
