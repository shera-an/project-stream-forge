package io.hammerhall.streamforge.domain.store;

/** Пол клиента. В данных — {@code f} и {@code m}. */
public enum Gender {
    FEMALE("f"),
    MALE("m");

    private final String label;

    Gender(String label) {
        this.label = label;
    }

    /** Как пол записан в данных. */
    public String label() {
        return label;
    }

    /** Пол по записи в данных: {@code f} → {@link #FEMALE}. */
    public static Gender of(String label) {
        for (Gender value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого пола: " + label);
    }
}
