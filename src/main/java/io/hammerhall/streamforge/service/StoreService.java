package io.hammerhall.streamforge.service;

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
import java.util.Collection;
import java.util.stream.Stream;

/**
 * Данные «Кременъ» — магазин. Таблицы — неизменяемыми коллекциями в порядке файла; цены и складской журнал, самые
 * большие, — потоками: каждый вызов {@code stream…()} читает файл заново. Порядок строк назван у методов, где он
 * что-то значит; у остальных — по номеру.
 */
public interface StoreService {

    /** Категории: корень первым, родитель раньше потомков. */
    Collection<Category> findAllCategories();

    Collection<Brand> findAllBrands();

    Collection<Product> findAllProducts();

    /** По началу действия. */
    Collection<Promotion> findAllPromotions();

    Collection<StoreCity> findAllCities();

    Collection<Warehouse> findAllWarehouses();

    Collection<StorageCell> findAllStorageCells();

    /** По моменту регистрации. */
    Collection<Customer> findAllCustomers();

    /** По моменту создания. */
    Collection<Order> findAllOrders();

    /** По номеру заказа, внутри заказа — по номеру строки. */
    Collection<OrderItem> findAllOrderItems();

    /** По номеру заказа, внутри заказа — по порядку переходов; не по времени. */
    Collection<OrderStatusChange> findAllOrderStatusChanges();

    /** По моменту платежа. */
    Collection<Payment> findAllPayments();

    /** По моменту получения. */
    Collection<PaymentWebhook> findAllPaymentWebhooks();

    /** По номеру; со временем он не связан. */
    Collection<Shipment> findAllShipments();

    /** По моменту заявки. */
    Collection<OrderReturn> findAllOrderReturns();

    /** По моменту начала. */
    Collection<Session> findAllSessions();

    /** По номеру сессии, внутри сессии — по порядку; не по времени. */
    Collection<SessionEvent> findAllSessionEvents();

    /** По моменту запроса. */
    Collection<SearchQuery> findAllSearchQueries();

    /** По номеру товара, внутри товара — по началу действия. */
    Stream<Price> streamPrices();

    /** По времени. */
    Stream<StockMovement> streamStockMovements();
}
