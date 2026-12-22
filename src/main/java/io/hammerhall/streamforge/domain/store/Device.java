package io.hammerhall.streamforge.domain.store;

/** С чего заходят в магазин: компьютер, сайт с телефона, планшет, приложение. */
public enum Device {
    DESKTOP("desktop"),
    MOBILE_WEB("mobile_web"),
    TABLET("tablet"),
    APP("app");

    private final String label;

    Device(String label) {
        this.label = label;
    }

    /** Как устройство записано в данных. */
    public String label() {
        return label;
    }

    /** Устройство по записи в данных: {@code mobile_web} → {@link #MOBILE_WEB}. */
    public static Device of(String label) {
        for (Device value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида устройства: " + label);
    }
}
