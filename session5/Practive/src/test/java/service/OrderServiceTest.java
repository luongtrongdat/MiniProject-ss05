package service;

import model.Food;
import model.Order;
import org.junit.jupiter.api.Test;
import service.OrderService;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    @Test
    void testCalculateRevenue() {

        OrderService service = new OrderService();

        Order order = new Order("O1");

        Food burger = new Food("F1","Burger",50);

        order.addItem(burger,2);

        service.createOrder(order);

        double revenue = service.getRevenue();

        assertEquals(100,revenue);

    }
}