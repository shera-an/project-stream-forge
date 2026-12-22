package io.hammerhall.streamforge.repository;

import io.hammerhall.streamforge.data.DataSet;
import io.hammerhall.streamforge.data.Tsv;
import io.hammerhall.streamforge.domain.store.AcquisitionChannel;
import io.hammerhall.streamforge.domain.store.Brand;
import io.hammerhall.streamforge.domain.store.BrandTier;
import io.hammerhall.streamforge.domain.store.Category;
import io.hammerhall.streamforge.domain.store.Customer;
import io.hammerhall.streamforge.domain.store.DeliveryMethod;
import io.hammerhall.streamforge.domain.store.Device;
import io.hammerhall.streamforge.domain.store.ExperimentGroup;
import io.hammerhall.streamforge.domain.store.FederalDistrict;
import io.hammerhall.streamforge.domain.store.Gender;
import io.hammerhall.streamforge.domain.store.MovementDocument;
import io.hammerhall.streamforge.domain.store.MovementKind;
import io.hammerhall.streamforge.domain.store.Order;
import io.hammerhall.streamforge.domain.store.OrderChannel;
import io.hammerhall.streamforge.domain.store.OrderItem;
import io.hammerhall.streamforge.domain.store.OrderReturn;
import io.hammerhall.streamforge.domain.store.OrderStatus;
import io.hammerhall.streamforge.domain.store.OrderStatusChange;
import io.hammerhall.streamforge.domain.store.Payment;
import io.hammerhall.streamforge.domain.store.PaymentEventType;
import io.hammerhall.streamforge.domain.store.PaymentMethod;
import io.hammerhall.streamforge.domain.store.PaymentStatus;
import io.hammerhall.streamforge.domain.store.PaymentWebhook;
import io.hammerhall.streamforge.domain.store.Price;
import io.hammerhall.streamforge.domain.store.Product;
import io.hammerhall.streamforge.domain.store.Promotion;
import io.hammerhall.streamforge.domain.store.PromotionEvent;
import io.hammerhall.streamforge.domain.store.PromotionKind;
import io.hammerhall.streamforge.domain.store.ReturnCondition;
import io.hammerhall.streamforge.domain.store.ReturnDecision;
import io.hammerhall.streamforge.domain.store.ReturnReason;
import io.hammerhall.streamforge.domain.store.SearchClient;
import io.hammerhall.streamforge.domain.store.SearchCorrection;
import io.hammerhall.streamforge.domain.store.SearchQuery;
import io.hammerhall.streamforge.domain.store.SearchSort;
import io.hammerhall.streamforge.domain.store.Session;
import io.hammerhall.streamforge.domain.store.SessionEvent;
import io.hammerhall.streamforge.domain.store.SessionEventKind;
import io.hammerhall.streamforge.domain.store.Shipment;
import io.hammerhall.streamforge.domain.store.ShipmentStatus;
import io.hammerhall.streamforge.domain.store.StockMovement;
import io.hammerhall.streamforge.domain.store.StorageCell;
import io.hammerhall.streamforge.domain.store.StorageZone;
import io.hammerhall.streamforge.domain.store.StoreCity;
import io.hammerhall.streamforge.domain.store.TrafficSource;
import io.hammerhall.streamforge.domain.store.Warehouse;
import io.hammerhall.streamforge.domain.store.WarehouseKind;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * Данные «Кременъ» — магазин электроники и товаров для дома: профиль {@code small} набора {@code sto-data-v1} из
 * выпусков {@code hammerhall-data} (MIT). Магазин, бренды и люди выдуманы; что и как придумано — {@code SOURCE.md}
 * выпуска.
 *
 * <p><b>Каталог и склады целиком, продажи — один процент.</b> Товары (50 337), цены (1 186 967 периодов), категории,
 * бренды, склады и ячейки — те же, что в полном наборе. Клиентов, заказов и сессий — 1 % полного: 20 841 клиент,
 * 50 293 заказа, 60 602 сессии. Период — с 1 октября 2025 года, «сейчас» — 1 сентября 2027 года, 00:00 по Гринвичу.
 *
 * <p><b>Две самые большие таблицы — потоком, остальные — в памяти.</b> Цены и журнал складских движений (833 117
 * строк) отдаются {@link Stream}: каждый вызов открывает файл заново и читает строка за строкой. Остальные таблицы
 * читаются один раз и держатся неизменяемым списком.
 *
 * <p><b>Порядок строк — как в файле</b> (сверен программой по всему набору 22.12.2026):
 * <ul>
 *   <li>по времени, от раннего к позднему, — складские движения, заказы (по созданию), платежи, вебхуки (по получению),
 *       возвраты (по заявке), клиенты (по регистрации), сессии и акции (по началу), поисковые запросы. Номер {@code id}
 *       растёт вместе со временем, у соседних строк момент бывает одинаковым;</li>
 *   <li>по заказу, внутри него — по порядку переходов — журнал статусов: он <b>не</b> по времени — переходы разных
 *       заказов идут внахлёст;</li>
 *   <li>по сессии, внутри неё — по порядку — события сессий: тоже <b>не</b> по времени;</li>
 *   <li>по товару, внутри него — по началу действия — цены;</li>
 *   <li>по заказу и номеру строки — строки заказов;</li>
 *   <li>по номеру {@code id} — остальное; у отгрузок он со временем не связан.</li>
 * </ul>
 *
 * <p>Таблица читается при первом обращении к ней: задача про заказы не тянет склад. Файлы приходят одним архивом при
 * первом обращении к любой таблице (см. {@link DataSet}).
 *
 * <p>Внешние ключи — по номеру, как в базе: {@code order.customerId()}, {@code orderItem.productId()}. Соединения —
 * работа задачи, а не загрузчика. Продавцов, партий, перевозчиков и адресов среди таблиц кузницы нет: их номера
 * годятся, чтобы сравнивать и группировать.
 */
public class StoreRepository {

    /**
     * Набор: паспорт {@code /data/sto-data-v1-small.files}, папка на диске —
     * {@code ~/.hammerhall/data/sto-data-v1-small}.
     */
    public static final String DATA_VERSION = "sto-data-v1-small";

    static final List<String> CATEGORIES = List.of("id", "parent_id", "level", "name_ru", "name_en");
    static final List<String> BRANDS = List.of("id", "name", "origin_country", "tier", "is_private_label");
    static final List<String> PRODUCTS = List.of("id", "sku", "ean13", "brand_id", "category_id", "name_ru", "name_en",
            "model_line", "generation", "launched_on", "discontinued_on", "weight_g", "length_mm", "width_mm",
            "height_mm", "warranty_months", "is_bundle");
    static final List<String> PRICES = List.of("product_id", "valid_from", "valid_to", "price");
    static final List<String> PROMOTIONS = List.of("id", "kind", "name_ru", "name_en", "event", "discount_pct",
            "discount_amount", "buy_qty", "free_qty", "promo_code", "min_order_amount", "valid_from", "valid_to",
            "stackable");
    static final List<String> CITIES = List.of("id", "name_ru", "name_en", "region_ru", "region_en",
            "federal_district", "lat", "lon", "timezone", "population", "airport_code");
    static final List<String> WAREHOUSES = List.of("id", "parent_id", "kind", "code", "name_ru", "name_en", "city_id",
            "lat", "lon", "opened_on", "closed_on");
    static final List<String> STORAGE_CELLS = List.of("id", "warehouse_id", "zone", "code", "rack", "shelf", "cell",
            "max_weight_kg", "max_volume_l");
    static final List<String> STOCK_MOVEMENTS = List.of("id", "at", "warehouse_id", "cell_id", "product_id",
            "batch_id", "kind", "qty", "ref_type", "ref_id");
    static final List<String> CUSTOMERS = List.of("id", "first_name", "last_name", "gender", "birth_year",
            "registered_at", "city_id", "acquired_via", "is_b2b", "company_name");
    static final List<String> ORDERS = List.of("id", "customer_id", "address_id", "pickup_point_id", "session_id",
            "channel", "delivery_method", "created_at", "paid_at", "assembled_at", "shipped_at", "delivered_at",
            "cancelled_at", "estimated_at", "status", "promo_code", "items_amount", "discount_amount",
            "delivery_amount", "vat_amount", "total_amount");
    static final List<String> ORDER_ITEMS = List.of("order_id", "line_no", "product_id", "seller_id", "qty",
            "unit_price", "discount", "vat_rate", "vat_amount", "warehouse_id", "promo_id");
    static final List<String> ORDER_STATUS_LOG = List.of("order_id", "seq", "at", "status");
    static final List<String> PAYMENTS = List.of("id", "order_id", "seq", "method", "installments", "amount",
            "status", "at");
    static final List<String> PAYMENT_WEBHOOKS = List.of("id", "event_id", "event_type", "payment_id", "order_id",
            "attempt", "sent_at", "received_at", "received_ms", "response_code", "amount_kop");
    static final List<String> SHIPMENTS = List.of("id", "order_id", "warehouse_id", "carrier_id", "planned_at",
            "shipped_at", "delivered_at", "status", "weight_g", "boxes");
    static final List<String> RETURNS = List.of("id", "order_id", "line_no", "qty", "requested_at", "received_at",
            "reason", "condition", "decision", "refund");
    static final List<String> SESSIONS = List.of("id", "customer_id", "started_at", "ended_at", "device", "source",
            "city_id");
    static final List<String> SESSION_EVENTS = List.of("session_id", "seq", "at", "kind", "product_id", "query");
    static final List<String> SEARCH_QUERIES = List.of("id", "at", "visitor_id", "customer_id", "session_id",
            "event_seq", "platform", "client", "query_raw", "query_norm", "correction", "refines_id", "page", "sort",
            "filters", "found", "shown", "took_ms", "engine", "ab_bucket");

    private final DataSet data;

    private final Table<Category> categories = table("categories.tsv.gz", CATEGORIES, StoreRepository::category);
    private final Table<Brand> brands = table("brands.tsv.gz", BRANDS, StoreRepository::brand);
    private final Table<Product> products = table("products.tsv.gz", PRODUCTS, StoreRepository::product);
    private final Table<Promotion> promotions = table("promotions.tsv.gz", PROMOTIONS, StoreRepository::promotion);
    private final Table<StoreCity> cities = table("cities.tsv.gz", CITIES, StoreRepository::city);
    private final Table<Warehouse> warehouses = table("warehouses.tsv.gz", WAREHOUSES, StoreRepository::warehouse);
    private final Table<StorageCell> storageCells =
            table("storage_cells.tsv.gz", STORAGE_CELLS, StoreRepository::storageCell);
    private final Table<Customer> customers = table("customers.tsv.gz", CUSTOMERS, StoreRepository::customer);
    private final Table<Order> orders = table("orders.tsv.gz", ORDERS, StoreRepository::order);
    private final Table<OrderItem> orderItems = table("order_items.tsv.gz", ORDER_ITEMS, StoreRepository::orderItem);
    private final Table<OrderStatusChange> orderStatusChanges =
            table("order_status_log.tsv.gz", ORDER_STATUS_LOG, StoreRepository::orderStatusChange);
    private final Table<Payment> payments = table("payments.tsv.gz", PAYMENTS, StoreRepository::payment);
    private final Table<PaymentWebhook> paymentWebhooks =
            table("payment_webhooks.tsv.gz", PAYMENT_WEBHOOKS, StoreRepository::paymentWebhook);
    private final Table<Shipment> shipments = table("shipments.tsv.gz", SHIPMENTS, StoreRepository::shipment);
    private final Table<OrderReturn> orderReturns = table("returns.tsv.gz", RETURNS, StoreRepository::orderReturn);
    private final Table<Session> sessions = table("sessions.tsv.gz", SESSIONS, StoreRepository::session);
    private final Table<SessionEvent> sessionEvents =
            table("session_events.tsv.gz", SESSION_EVENTS, StoreRepository::sessionEvent);
    private final Table<SearchQuery> searchQueries =
            table("search_queries.tsv.gz", SEARCH_QUERIES, StoreRepository::searchQuery);

    public StoreRepository() {
        this(DataSet.of(DATA_VERSION));
    }

    public StoreRepository(DataSet data) {
        this.data = data;
    }

    /** Категории: корень первым, родитель раньше потомков. */
    public List<Category> categories() {
        return categories.rows();
    }

    public List<Brand> brands() {
        return brands.rows();
    }

    public List<Product> products() {
        return products.rows();
    }

    /** Цены — потоком из файла; каждый вызов — новый поток. По товару, внутри товара — по началу действия. */
    public Stream<Price> prices() {
        return stream("prices.tsv.gz", PRICES, StoreRepository::price);
    }

    /** Акции — по началу действия. */
    public List<Promotion> promotions() {
        return promotions.rows();
    }

    public List<StoreCity> cities() {
        return cities.rows();
    }

    public List<Warehouse> warehouses() {
        return warehouses.rows();
    }

    public List<StorageCell> storageCells() {
        return storageCells.rows();
    }

    /** Складской журнал — потоком из файла; каждый вызов — новый поток. По времени. */
    public Stream<StockMovement> stockMovements() {
        return stream("stock_movements.tsv.gz", STOCK_MOVEMENTS, StoreRepository::stockMovement);
    }

    /** Клиенты — по моменту регистрации. */
    public List<Customer> customers() {
        return customers.rows();
    }

    /** Заказы — по моменту создания. */
    public List<Order> orders() {
        return orders.rows();
    }

    /** Строки заказов — по номеру заказа, внутри заказа — по номеру строки. */
    public List<OrderItem> orderItems() {
        return orderItems.rows();
    }

    /** Журнал статусов — по номеру заказа, внутри заказа — по порядку переходов; не по времени. */
    public List<OrderStatusChange> orderStatusChanges() {
        return orderStatusChanges.rows();
    }

    /** Платежи — по моменту платежа. */
    public List<Payment> payments() {
        return payments.rows();
    }

    /** Вебхуки платёжного шлюза — по моменту получения. */
    public List<PaymentWebhook> paymentWebhooks() {
        return paymentWebhooks.rows();
    }

    /** Отгрузки — по номеру; со временем он не связан. */
    public List<Shipment> shipments() {
        return shipments.rows();
    }

    /** Возвраты — по моменту заявки. */
    public List<OrderReturn> orderReturns() {
        return orderReturns.rows();
    }

    /** Сессии — по моменту начала. */
    public List<Session> sessions() {
        return sessions.rows();
    }

    /** События сессий — по номеру сессии, внутри сессии — по порядку; не по времени. */
    public List<SessionEvent> sessionEvents() {
        return sessionEvents.rows();
    }

    /** Поисковые запросы — по моменту запроса. */
    public List<SearchQuery> searchQueries() {
        return searchQueries.rows();
    }

    private <T> Table<T> table(String file, List<String> header, Function<String[], T> mapper) {
        return new Table<>(() -> stream(file, header, mapper));
    }

    private <T> Stream<T> stream(String file, List<String> header, Function<String[], T> mapper) {
        return Tsv.rows(data.file(file), header).map(mapper);
    }

    /**
     * Таблица в памяти: файл читается при первом обращении и один раз, сколько бы потоков ни пришло; у каждой таблицы
     * свой замок — чтение заказов не ждёт чтения ячеек. Не прочиталась — следующее обращение попробует снова.
     */
    private static final class Table<T> {

        private final Supplier<Stream<T>> source;
        private volatile List<T> rows;

        private Table(Supplier<Stream<T>> source) {
            this.source = source;
        }

        private List<T> rows() {
            List<T> result = rows;
            if (result == null) {
                synchronized (this) {
                    if (rows == null) {
                        try (Stream<T> stream = source.get()) {
                            rows = stream.toList();
                        }
                    }
                    result = rows;
                }
            }
            return result;
        }
    }

    // ---------------------------------------------------------------- строка → запись

    static Category category(String[] f) {
        return new Category(integer(f[0]), integerOrNull(f[1]), integer(f[2]), f[3], f[4]);
    }

    static Brand brand(String[] f) {
        return new Brand(integer(f[0]), f[1], f[2], BrandTier.of(f[3]), bool(f[4]));
    }

    static Product product(String[] f) {
        return new Product(integer(f[0]), f[1], f[2], integer(f[3]), integer(f[4]), f[5], f[6], f[7], integer(f[8]),
                LocalDate.parse(f[9]), dateOrNull(f[10]), integer(f[11]), integer(f[12]), integer(f[13]),
                integer(f[14]), integer(f[15]), bool(f[16]));
    }

    static Price price(String[] f) {
        return new Price(integer(f[0]), instant(f[1]), instantOrNull(f[2]), new BigDecimal(f[3]));
    }

    static Promotion promotion(String[] f) {
        return new Promotion(integer(f[0]), PromotionKind.of(f[1]), f[2], f[3],
                f[4].isEmpty() ? null : PromotionEvent.of(f[4]), moneyOrNull(f[5]), moneyOrNull(f[6]),
                integerOrNull(f[7]), integerOrNull(f[8]), textOrNull(f[9]), moneyOrNull(f[10]), instant(f[11]),
                instant(f[12]), bool(f[13]));
    }

    static StoreCity city(String[] f) {
        return new StoreCity(integer(f[0]), f[1], f[2], f[3], f[4], FederalDistrict.of(f[5]),
                Double.parseDouble(f[6]), Double.parseDouble(f[7]), ZoneId.of(f[8]), integer(f[9]), f[10]);
    }

    static Warehouse warehouse(String[] f) {
        return new Warehouse(integer(f[0]), integerOrNull(f[1]), WarehouseKind.of(f[2]), f[3], f[4], f[5],
                integer(f[6]), Double.parseDouble(f[7]), Double.parseDouble(f[8]), LocalDate.parse(f[9]),
                dateOrNull(f[10]));
    }

    static StorageCell storageCell(String[] f) {
        return new StorageCell(integer(f[0]), integer(f[1]), StorageZone.of(f[2]), f[3], integer(f[4]), integer(f[5]),
                integer(f[6]), integer(f[7]), integer(f[8]));
    }

    static StockMovement stockMovement(String[] f) {
        return new StockMovement(Long.parseLong(f[0]), instant(f[1]), integer(f[2]), integerOrNull(f[3]),
                integer(f[4]), integer(f[5]), MovementKind.of(f[6]), integer(f[7]),
                f[8].isEmpty() ? null : MovementDocument.of(f[8]), f[9].isEmpty() ? null : Long.valueOf(f[9]));
    }

    static Customer customer(String[] f) {
        return new Customer(integer(f[0]), f[1], f[2], Gender.of(f[3]), integer(f[4]), instant(f[5]), integer(f[6]),
                AcquisitionChannel.of(f[7]), bool(f[8]), textOrNull(f[9]));
    }

    static Order order(String[] f) {
        return new Order(integer(f[0]), integer(f[1]), integerOrNull(f[2]), integerOrNull(f[3]), integerOrNull(f[4]),
                OrderChannel.of(f[5]), DeliveryMethod.of(f[6]), instant(f[7]), instantOrNull(f[8]),
                instantOrNull(f[9]), instantOrNull(f[10]), instantOrNull(f[11]), instantOrNull(f[12]),
                instant(f[13]), OrderStatus.of(f[14]), textOrNull(f[15]), new BigDecimal(f[16]),
                new BigDecimal(f[17]), new BigDecimal(f[18]), new BigDecimal(f[19]), new BigDecimal(f[20]));
    }

    static OrderItem orderItem(String[] f) {
        return new OrderItem(integer(f[0]), integer(f[1]), integer(f[2]), integerOrNull(f[3]), integer(f[4]),
                new BigDecimal(f[5]), new BigDecimal(f[6]), integer(f[7]), new BigDecimal(f[8]),
                integerOrNull(f[9]), integerOrNull(f[10]));
    }

    static OrderStatusChange orderStatusChange(String[] f) {
        return new OrderStatusChange(integer(f[0]), integer(f[1]), instant(f[2]), OrderStatus.of(f[3]));
    }

    static Payment payment(String[] f) {
        return new Payment(integer(f[0]), integer(f[1]), integer(f[2]), PaymentMethod.of(f[3]), integerOrNull(f[4]),
                new BigDecimal(f[5]), PaymentStatus.of(f[6]), instant(f[7]));
    }

    /** Момент получения в файле — секунды и отдельно миллисекунды, сумма — в копейках. */
    static PaymentWebhook paymentWebhook(String[] f) {
        return new PaymentWebhook(integer(f[0]), f[1], PaymentEventType.of(f[2]), integer(f[3]), integer(f[4]),
                integer(f[5]), instant(f[6]), instant(f[7]).plusMillis(Long.parseLong(f[8])), integer(f[9]),
                BigDecimal.valueOf(Long.parseLong(f[10]), 2));
    }

    static Shipment shipment(String[] f) {
        return new Shipment(integer(f[0]), integer(f[1]), integer(f[2]), integer(f[3]), instant(f[4]),
                instantOrNull(f[5]), instantOrNull(f[6]), ShipmentStatus.of(f[7]), integer(f[8]), integer(f[9]));
    }

    static OrderReturn orderReturn(String[] f) {
        return new OrderReturn(integer(f[0]), integer(f[1]), integer(f[2]), integer(f[3]), instant(f[4]),
                instantOrNull(f[5]), ReturnReason.of(f[6]), f[7].isEmpty() ? null : ReturnCondition.of(f[7]),
                f[8].isEmpty() ? null : ReturnDecision.of(f[8]), f[9].isEmpty() ? null : new BigDecimal(f[9]));
    }

    static Session session(String[] f) {
        return new Session(integer(f[0]), integerOrNull(f[1]), instant(f[2]), instant(f[3]), Device.of(f[4]),
                TrafficSource.of(f[5]), integerOrNull(f[6]));
    }

    static SessionEvent sessionEvent(String[] f) {
        return new SessionEvent(integer(f[0]), integer(f[1]), instant(f[2]), SessionEventKind.of(f[3]),
                integerOrNull(f[4]), textOrNull(f[5]));
    }

    static SearchQuery searchQuery(String[] f) {
        return new SearchQuery(integer(f[0]), instant(f[1]), Long.parseLong(f[2]), integerOrNull(f[3]),
                integerOrNull(f[4]), integerOrNull(f[5]), Device.of(f[6]), SearchClient.of(f[7]), f[8], f[9],
                SearchCorrection.of(f[10]), integerOrNull(f[11]), integer(f[12]), SearchSort.of(f[13]),
                integer(f[14]), integer(f[15]), integer(f[16]), integer(f[17]), f[18], ExperimentGroup.of(f[19]));
    }

    private static int integer(String value) {
        return Integer.parseInt(value);
    }

    private static Integer integerOrNull(String value) {
        return value.isEmpty() ? null : Integer.valueOf(value);
    }

    private static String textOrNull(String value) {
        return value.isEmpty() ? null : value;
    }

    private static BigDecimal moneyOrNull(String value) {
        return value.isEmpty() ? null : new BigDecimal(value);
    }

    private static LocalDate dateOrNull(String value) {
        return value.isEmpty() ? null : LocalDate.parse(value);
    }

    private static Instant instant(String epochSeconds) {
        return Instant.ofEpochSecond(Long.parseLong(epochSeconds));
    }

    private static Instant instantOrNull(String epochSeconds) {
        return epochSeconds.isEmpty() ? null : instant(epochSeconds);
    }

    private static boolean bool(String value) {
        return switch (value) {
            case "t" -> true;
            case "f" -> false;
            default -> throw new IllegalArgumentException("Не t и не f: " + value);
        };
    }
}
