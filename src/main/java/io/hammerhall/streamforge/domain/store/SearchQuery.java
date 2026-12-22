package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Запрос к поиску по сайту. В журнале — все запросы: и вошедших, и гостей, и роботов.
 *
 * @param id         номер запроса: растёт вместе со временем
 * @param at         момент
 * @param visitorId  посетитель: один на браузер или установку приложения
 * @param customerId номер клиента; {@code null} — не вошёл в учётную запись
 * @param sessionId  номер сессии; {@code null} — сессия не записана
 * @param eventSeq   номер события поиска в этой сессии; {@code null} — события нет
 * @param platform   устройство
 * @param client     чем отправлен
 * @param queryRaw   как набрали
 * @param queryNorm  после приведения к нижнему регистру и исправления
 * @param correction что исправлено
 * @param refinesId  номер прежнего запроса, который уточняют; {@code null} — новый поиск
 * @param page       страница выдачи: 1, 2, …
 * @param sort       сортировка
 * @param filters    сколько фильтров выбрано
 * @param found      найдено товаров; 0 — пустая выдача
 * @param shown      показано на первом экране страницы
 * @param tookMs     время ответа, мс
 * @param engine     версия поиска: {@code s-2026.05.2}
 * @param abGroup    группа эксперимента: у {@code B} три верхних места выдачи перемешаны
 */
public record SearchQuery(int id, Instant at, long visitorId, Integer customerId, Integer sessionId, Integer eventSeq,
                          Device platform, SearchClient client, String queryRaw, String queryNorm,
                          SearchCorrection correction, Integer refinesId, int page, SearchSort sort, int filters,
                          int found, int shown, int tookMs, String engine, ExperimentGroup abGroup) {
    public SearchQuery {
        Objects.requireNonNull(at, "at");
        Objects.requireNonNull(platform, "platform");
        Objects.requireNonNull(client, "client");
        Objects.requireNonNull(queryRaw, "queryRaw");
        Objects.requireNonNull(queryNorm, "queryNorm");
        Objects.requireNonNull(correction, "correction");
        Objects.requireNonNull(sort, "sort");
        Objects.requireNonNull(engine, "engine");
        Objects.requireNonNull(abGroup, "abGroup");
    }
}
