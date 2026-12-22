package io.hammerhall.streamforge.domain.store;

import java.time.Instant;
import java.util.Objects;

/**
 * Клиент магазина. Имена выдуманы.
 *
 * @param id           номер клиента
 * @param firstName    имя
 * @param lastName     фамилия
 * @param gender       пол
 * @param birthYear    год рождения
 * @param registeredAt момент регистрации
 * @param cityId       номер города, в котором клиент регистрировался
 * @param acquiredVia  откуда пришёл
 * @param b2b          {@code true} — организация или предприниматель
 * @param companyName  название организации; {@code null} — частное лицо
 */
public record Customer(int id, String firstName, String lastName, Gender gender, int birthYear, Instant registeredAt,
                       int cityId, AcquisitionChannel acquiredVia, boolean b2b, String companyName) {
    public Customer {
        Objects.requireNonNull(firstName, "firstName");
        Objects.requireNonNull(lastName, "lastName");
        Objects.requireNonNull(gender, "gender");
        Objects.requireNonNull(registeredAt, "registeredAt");
        Objects.requireNonNull(acquiredVia, "acquiredVia");
    }
}
