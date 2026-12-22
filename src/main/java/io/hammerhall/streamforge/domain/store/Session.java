package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Сессия — один заход на сайт или в приложение. Записаны только посетители, согласившиеся на аналитику.
 *
 * @param id         номер сессии: растёт вместе со временем начала
 * @param customerId номер клиента; {@code null} — не вошёл в учётную запись
 * @param startedAt  начало — момент первого события
 * @param endedAt    конец
 * @param device     устройство
 * @param source     откуда пришли
 * @param cityId     номер города по геолокации; {@code null} — не определился
 */
public record Session(int id, Integer customerId, Instant startedAt, Instant endedAt, Device device,
                      TrafficSource source, Integer cityId) {
    public Session {
        Objects.requireNonNull(startedAt, "startedAt");
        Objects.requireNonNull(endedAt, "endedAt");
        Objects.requireNonNull(device, "device");
        Objects.requireNonNull(source, "source");
    }
}
