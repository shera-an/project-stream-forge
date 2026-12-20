package io.hammerhall.streamforge.task.code.level02.medium.part01.ore.air;

import io.hammerhall.streamforge.domain.air.Route;
import io.hammerhall.streamforge.task.Base;
import io.hammerhall.streamforge.task.Title;
import lombok.NonNull;

import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;

/**
 * Проверить решение: {@code ./hammerhall submit AirCode0032}. Посмотреть результат на открытых данных — добавьте
 * {@code void main()} и вызовите {@code task(…)}; данные даёт {@code Base} (здесь — {@code routes()}).
 */
@Title("Планёрка лётного отряда")
public class AirCode0032 extends Base {

    /**
     * Задание: Найти маршрут с самой долгой плановой длительностью полёта.
     * <p>
     * Описание: среди версий маршрутов нужно найти версию с наибольшей плановой длительностью полёта
     * ({@code duration}, {@link java.time.Duration}). Длительность сравнивается как промежуток времени
     * целиком: 20 ч 05 мин больше, чем 9 ч 50 мин. Период действия версии ({@code validFrom} —
     * {@code validTo}) и время вылета ({@code scheduledTime}) — не длительность полёта.
     * <p>
     * Ничья: при равной длительности выбирается версия с меньшим номером маршрута ({@code routeNo},
     * обычное сравнение строк: {@code "PG0099"} меньше {@code "PG0100"}); при равных номерах — версия,
     * начавшая действовать раньше ({@code validFrom}).
     * <p>
     * Результат — найденная версия маршрута в {@link Optional}; пустой вход — пустой {@link Optional}.
     *
     * @param routes версии маршрутов
     * @return версия маршрута с самой долгой плановой длительностью полёта
     */
    public Optional<Route> task(@NonNull Collection<Route> routes) {
        return routes.stream()
                .max(Comparator.comparing(Route::duration)
                        .thenComparing(Route::routeNo, Comparator.reverseOrder())
                        .thenComparing(Route::validFrom, Comparator.reverseOrder()));
    }
    void main() {
        task(routes());
    }
}
