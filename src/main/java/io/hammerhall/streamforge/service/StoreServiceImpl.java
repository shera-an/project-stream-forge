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
import io.hammerhall.streamforge.repository.StoreRepository;
import java.util.Collection;
import java.util.stream.Stream;

public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;

    public StoreServiceImpl(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Override
    public Collection<Category> findAllCategories() {
        return storeRepository.categories();
    }

    @Override
    public Collection<Brand> findAllBrands() {
        return storeRepository.brands();
    }

    @Override
    public Collection<Product> findAllProducts() {
        return storeRepository.products();
    }

    @Override
    public Collection<Promotion> findAllPromotions() {
        return storeRepository.promotions();
    }

    @Override
    public Collection<StoreCity> findAllCities() {
        return storeRepository.cities();
    }

    @Override
    public Collection<Warehouse> findAllWarehouses() {
        return storeRepository.warehouses();
    }

    @Override
    public Collection<StorageCell> findAllStorageCells() {
        return storeRepository.storageCells();
    }

    @Override
    public Collection<Customer> findAllCustomers() {
        return storeRepository.customers();
    }

    @Override
    public Collection<Order> findAllOrders() {
        return storeRepository.orders();
    }

    @Override
    public Collection<OrderItem> findAllOrderItems() {
        return storeRepository.orderItems();
    }

    @Override
    public Collection<OrderStatusChange> findAllOrderStatusChanges() {
        return storeRepository.orderStatusChanges();
    }

    @Override
    public Collection<Payment> findAllPayments() {
        return storeRepository.payments();
    }

    @Override
    public Collection<PaymentWebhook> findAllPaymentWebhooks() {
        return storeRepository.paymentWebhooks();
    }

    @Override
    public Collection<Shipment> findAllShipments() {
        return storeRepository.shipments();
    }

    @Override
    public Collection<OrderReturn> findAllOrderReturns() {
        return storeRepository.orderReturns();
    }

    @Override
    public Collection<Session> findAllSessions() {
        return storeRepository.sessions();
    }

    @Override
    public Collection<SessionEvent> findAllSessionEvents() {
        return storeRepository.sessionEvents();
    }

    @Override
    public Collection<SearchQuery> findAllSearchQueries() {
        return storeRepository.searchQueries();
    }

    @Override
    public Stream<Price> streamPrices() {
        return storeRepository.prices();
    }

    @Override
    public Stream<StockMovement> streamStockMovements() {
        return storeRepository.stockMovements();
    }
}
