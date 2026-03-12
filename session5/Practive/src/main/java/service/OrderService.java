package service;

import model.Order;
import repository.OrderRepository;

import java.util.Map;
import java.util.stream.Collectors;

public class OrderService {

    private OrderRepository repo = new OrderRepository();

    public void createOrder(Order order) {
        repo.save(order);
    }

    public double getRevenue() {

        return repo.findAll()
                .stream()
                .mapToDouble(Order::calculateTotal)
                .sum();
    }

    public Map<String, Long> bestSellingItems() {

        return repo.findAll()
                .stream()
                .flatMap(order -> order.getItems().entrySet().stream())
                .collect(Collectors.groupingBy(
                        e -> e.getKey().getName(),
                        Collectors.summingLong(Map.Entry::getValue)
                ));
    }

}