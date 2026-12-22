package io.hammerhall.streamforge.task;

import io.hammerhall.streamforge.domain.air.Airplane;
import io.hammerhall.streamforge.domain.air.Airport;
import io.hammerhall.streamforge.domain.air.BoardingPass;
import io.hammerhall.streamforge.domain.air.Booking;
import io.hammerhall.streamforge.domain.air.Flight;
import io.hammerhall.streamforge.domain.air.Route;
import io.hammerhall.streamforge.domain.air.Seat;
import io.hammerhall.streamforge.domain.air.Segment;
import io.hammerhall.streamforge.domain.air.Ticket;
import io.hammerhall.streamforge.domain.movie.Actor;
import io.hammerhall.streamforge.domain.movie.Director;
import io.hammerhall.streamforge.domain.movie.DirectorGenre;
import io.hammerhall.streamforge.domain.movie.Genre;
import io.hammerhall.streamforge.domain.movie.Movie;
import io.hammerhall.streamforge.domain.movie.Role;
import io.hammerhall.streamforge.domain.store.Brand;
import io.hammerhall.streamforge.domain.store.Category;
import io.hammerhall.streamforge.domain.store.Customer;
import io.hammerhall.streamforge.domain.store.Order;
import io.hammerhall.streamforge.domain.store.OrderItem;
import io.hammerhall.streamforge.domain.store.OrderReturn;
import io.hammerhall.streamforge.domain.store.OrderStatusChange;
import io.hammerhall.streamforge.domain.store.Payment;
import io.hammerhall.streamforge.domain.store.PaymentWebhook;
import io.hammerhall.streamforge.domain.store.Price;
import io.hammerhall.streamforge.domain.store.Product;
import io.hammerhall.streamforge.domain.store.Promotion;
import io.hammerhall.streamforge.domain.store.SearchQuery;
import io.hammerhall.streamforge.domain.store.Session;
import io.hammerhall.streamforge.domain.store.SessionEvent;
import io.hammerhall.streamforge.domain.store.Shipment;
import io.hammerhall.streamforge.domain.store.StockMovement;
import io.hammerhall.streamforge.domain.store.StorageCell;
import io.hammerhall.streamforge.domain.store.StoreCity;
import io.hammerhall.streamforge.domain.store.Warehouse;
import io.hammerhall.streamforge.domain.world.City;
import io.hammerhall.streamforge.domain.world.Country;
import io.hammerhall.streamforge.domain.world.CountryLanguage;
import io.hammerhall.streamforge.repository.AirRepository;
import io.hammerhall.streamforge.repository.MovieRepository;
import io.hammerhall.streamforge.repository.StoreRepository;
import io.hammerhall.streamforge.repository.WorldRepository;
import io.hammerhall.streamforge.service.AirService;
import io.hammerhall.streamforge.service.AirServiceImpl;
import io.hammerhall.streamforge.service.MovieService;
import io.hammerhall.streamforge.service.MovieServiceImpl;
import io.hammerhall.streamforge.service.StoreService;
import io.hammerhall.streamforge.service.StoreServiceImpl;
import io.hammerhall.streamforge.service.WorldService;
import io.hammerhall.streamforge.service.WorldServiceImpl;
import java.util.Collection;
import java.util.stream.Stream;

/**
 * Общий предок задач: даёт доступ к данным курса.
 * <p>
 * Данные грузятся <b>при первом обращении</b>, а не при загрузке класса.
 * Ничего не вызвали — ничего не прочитано.
 */
public abstract class Base {

    /**
     * Держатель данных о фильмах.
     * <p>
     * Вложенный класс здесь — не украшение, а весь смысл правки. JVM
     * инициализирует класс в момент первого активного использования и делает
     * это потокобезопасно, без единой блокировки в нашем коде (JLS 12.4).
     * Пока никто не позвал {@link #movies()} или соседей, {@code MovieHolder}
     * не инициализирован, {@link MovieRepository} не построен и датасет не
     * развёрнут в память.
     * <p>
     * Будь поле объявлено прямо в {@code Base}, оно бы читалось при загрузке
     * {@code Base} — то есть при создании <b>любой</b> задачи, даже про страны,
     * даже если данные ей не нужны вовсе. А это 139 тысяч записей — 3 843
     * фильма, 34 770 актёров, 75 607 ролей — и скачивание набора
     * {@code mov-data-v1-small} при первом запуске.
     */
    private static final class MovieHolder {
        private static final MovieService SERVICE =
                new MovieServiceImpl(new MovieRepository());
    }

    /**
     * Держатель данных о мире ({@code wld-data-v1-small}) — отдельно от фильмов, и это намеренно.
     * <p>
     * Один держатель на двоих означал бы, что задача про страны платит
     * за фильмы, а задача про фильмы — за страны. Раздельные держатели
     * инициализируются независимо: берётся только то, что спросили.
     */
    private static final class WorldHolder {
        private static final WorldService SERVICE =
                new WorldServiceImpl(new WorldRepository());
    }

    /**
     * Держатель данных «Авиаперевозки» — третий, по той же причине: задача про фильмы не платит
     * за авиа. Данные авиа не лежат в кузнице: при первом обращении к таблице архив профиля
     * {@code small} (37 МБ) скачивается из выпуска {@code hammerhall-data} в {@code ~/.hammerhall/data/}
     * и дальше берётся с диска (см. {@link AirRepository}).
     */
    private static final class AirHolder {
        private static final AirService SERVICE =
                new AirServiceImpl(new AirRepository());
    }

    /**
     * Держатель данных магазина «Кременъ» — четвёртый, по той же причине. При первом обращении к таблице архив
     * профиля {@code small} (60 МБ) скачивается из выпуска {@code hammerhall-data} в {@code ~/.hammerhall/data/} и
     * дальше берётся с диска (см. {@link StoreRepository}).
     */
    private static final class StoreHolder {
        private static final StoreService SERVICE =
                new StoreServiceImpl(new StoreRepository());
    }

    protected Collection<Movie> movies() {
        return MovieHolder.SERVICE.findAllMovies();
    }

    protected Collection<Genre> genres() {
        return MovieHolder.SERVICE.findAllGenres();
    }

    protected Collection<Director> directors() {
        return MovieHolder.SERVICE.findAllDirectors();
    }

    protected Collection<Actor> actors() {
        return MovieHolder.SERVICE.findAllActors();
    }

    protected Collection<Role> roles() {
        return MovieHolder.SERVICE.findAllRoles();
    }

    protected Collection<DirectorGenre> directorGenres() {
        return MovieHolder.SERVICE.findAllDirectorGenres();
    }

    protected Collection<Country> countries() {
        return WorldHolder.SERVICE.findAllCountries();
    }

    protected Collection<City> cities() {
        return WorldHolder.SERVICE.findAllCities();
    }

    protected Collection<CountryLanguage> languages() {
        return WorldHolder.SERVICE.findAllLanguages();
    }

    // ---------------------------------------------------------------- авиаперевозки

    // Малые таблицы — коллекциями: читаются один раз и держатся в памяти.

    protected Collection<Airport> airports() {
        return AirHolder.SERVICE.findAllAirports();
    }

    protected Collection<Airplane> airplanes() {
        return AirHolder.SERVICE.findAllAirplanes();
    }

    protected Collection<Seat> seats() {
        return AirHolder.SERVICE.findAllSeats();
    }

    protected Collection<Route> routes() {
        return AirHolder.SERVICE.findAllRoutes();
    }

    protected Collection<Flight> flights() {
        return AirHolder.SERVICE.findAllFlights();
    }

    // Большие таблицы — потоками: в открытом наборе это 1 % продаж (2 миллиона строк), в полном —
    // 207 миллионов, и в память они не помещаются; задача пишется одинаково для обоих. Каждый вызов
    // читает файл заново, строка за строкой. Поток одноразовый — нужен второй проход, зови метод
    // ещё раз. Бросаешь поток на полпути — закрой его: try (var s = …) { … }.

    protected Stream<Booking> bookings() {
        return AirHolder.SERVICE.streamBookings();
    }

    protected Stream<Ticket> tickets() {
        return AirHolder.SERVICE.streamTickets();
    }

    protected Stream<Segment> segments() {
        return AirHolder.SERVICE.streamSegments();
    }

    protected Stream<BoardingPass> boardingPasses() {
        return AirHolder.SERVICE.streamBoardingPasses();
    }

    // ---------------------------------------------------------------- магазин «Кременъ»

    // Таблицы — неизменяемыми коллекциями в порядке файла: читаются один раз и держатся в памяти.

    /** Категории: корень первым, родитель раньше потомков. */
    protected Collection<Category> categories() {
        return StoreHolder.SERVICE.findAllCategories();
    }

    protected Collection<Brand> brands() {
        return StoreHolder.SERVICE.findAllBrands();
    }

    protected Collection<Product> products() {
        return StoreHolder.SERVICE.findAllProducts();
    }

    /** По началу действия; по какой акции дана скидка — {@code OrderItem.promoId()}. */
    protected Collection<Promotion> promotions() {
        return StoreHolder.SERVICE.findAllPromotions();
    }

    /** Города магазина; {@code cities()} — города набора «Мир». */
    protected Collection<StoreCity> storeCities() {
        return StoreHolder.SERVICE.findAllCities();
    }

    protected Collection<Warehouse> warehouses() {
        return StoreHolder.SERVICE.findAllWarehouses();
    }

    protected Collection<StorageCell> storageCells() {
        return StoreHolder.SERVICE.findAllStorageCells();
    }

    /** По моменту регистрации. */
    protected Collection<Customer> customers() {
        return StoreHolder.SERVICE.findAllCustomers();
    }

    /** По моменту создания. */
    protected Collection<Order> orders() {
        return StoreHolder.SERVICE.findAllOrders();
    }

    /** По номеру заказа, внутри заказа — по номеру строки. */
    protected Collection<OrderItem> orderItems() {
        return StoreHolder.SERVICE.findAllOrderItems();
    }

    /** По номеру заказа, внутри заказа — по порядку переходов; не по времени. */
    protected Collection<OrderStatusChange> orderStatusChanges() {
        return StoreHolder.SERVICE.findAllOrderStatusChanges();
    }

    /** По моменту платежа. */
    protected Collection<Payment> payments() {
        return StoreHolder.SERVICE.findAllPayments();
    }

    /** По моменту получения. */
    protected Collection<PaymentWebhook> paymentWebhooks() {
        return StoreHolder.SERVICE.findAllPaymentWebhooks();
    }

    /** По номеру; со временем он не связан. */
    protected Collection<Shipment> shipments() {
        return StoreHolder.SERVICE.findAllShipments();
    }

    /** По моменту заявки. */
    protected Collection<OrderReturn> orderReturns() {
        return StoreHolder.SERVICE.findAllOrderReturns();
    }

    /** По моменту начала. */
    protected Collection<Session> sessions() {
        return StoreHolder.SERVICE.findAllSessions();
    }

    /** По номеру сессии, внутри сессии — по порядку; не по времени. */
    protected Collection<SessionEvent> sessionEvents() {
        return StoreHolder.SERVICE.findAllSessionEvents();
    }

    /** По моменту запроса. */
    protected Collection<SearchQuery> searchQueries() {
        return StoreHolder.SERVICE.findAllSearchQueries();
    }

    // Цены (1,2 миллиона периодов) и складской журнал (833 тысячи строк) — потоками: каждый вызов читает файл
    // заново. Поток одноразовый; бросаешь на полпути — закрой его: try (var s = …) { … }.

    /** По номеру товара, внутри товара — по началу действия. */
    protected Stream<Price> prices() {
        return StoreHolder.SERVICE.streamPrices();
    }

    /** По времени. */
    protected Stream<StockMovement> stockMovements() {
        return StoreHolder.SERVICE.streamStockMovements();
    }
}
