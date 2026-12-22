package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Событие сессии: просмотр, поиск, корзина, оформление, оплата.
 *
 * @param sessionId номер сессии
 * @param seq       номер события в сессии: 1, 2, …
 * @param at        момент; у соседних событий сессии бывает одинаковым
 * @param kind      что произошло
 * @param productId номер товара — у просмотра и корзины; {@code null} — у остальных
 * @param query     что искали — у поиска; {@code null} — у остальных
 */
public record SessionEvent(int sessionId, int seq, Instant at, SessionEventKind kind, Integer productId, String query) {
    public SessionEvent {
        Objects.requireNonNull(at, "at");
        Objects.requireNonNull(kind, "kind");
    }
}
