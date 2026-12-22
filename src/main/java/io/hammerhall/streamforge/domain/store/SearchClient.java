package io.hammerhall.streamforge.domain.store;

/** Чем отправлен поисковый запрос: браузер компьютера или телефона, приложение, скрипт (так ходят часть роботов). */
public enum SearchClient {
    BROWSER_DESKTOP("browser_desktop"),
    BROWSER_MOBILE("browser_mobile"),
    APP_ANDROID("app_android"),
    APP_IOS("app_ios"),
    SCRIPT("script");

    private final String label;

    SearchClient(String label) {
        this.label = label;
    }

    /** Как клиент записан в данных. */
    public String label() {
        return label;
    }

    /** Клиент по записи в данных: {@code app_ios} → {@link #APP_IOS}. */
    public static SearchClient of(String label) {
        for (SearchClient value : values()) {
            if (value.label.equals(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Нет такого вида клиента поиска: " + label);
    }
}
