package io.hammerhall.streamforge.domain.store;

/** Группа эксперимента на странице поиска. В данных — {@code a} и {@code b}. */
public enum ExperimentGroup {
    A("a"),
    B("b");

    private final String label;

    ExperimentGroup(String label) {
        this.label = label;
    }

    /** Как группа записана в данных. */
    public String label() {
        return label;
    }

    /** Группа по записи в данных: {@code b} → {@link #B}. */
    public static ExperimentGroup of(String label) {
        for (ExperimentGroup value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такой группы эксперимента: " + label);
    }
}
