package coffee.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.LinkedList;
import java.util.Optional;

public class CoffeeOrderBoard {
    private static final Logger logger = LoggerFactory.getLogger(CoffeeOrderBoard.class);

    private final LinkedList<Order> orders = new LinkedList<>();
    private int lastOrderNumber = 0;

    public void add(String clientName) {
        lastOrderNumber++;
        Order newOrder = new Order(lastOrderNumber, clientName);
        orders.add(newOrder);
        logger.info("Додано нове замовлення: №{} для {}", lastOrderNumber, clientName);
    }

    public void deliver() {
        if (orders.isEmpty()) {
            logger.warn("Спроба видачі замовлення з порожньої черги");
            return;
        }
        Order order = orders.removeFirst();
        logger.info("Замовлення №{} для {} видано", order.number(), order.clientName());
    }

    public void deliver(int orderNumber) {
        Optional<Order> orderToDeliver = orders.stream()
                .filter(o -> o.number() == orderNumber)
                .findFirst();

        if (orderToDeliver.isPresent()) {
            Order order = orderToDeliver.get();
            orders.remove(order);
            logger.info("Замовлення №{} видано поза чергою", orderNumber);
        } else {
            logger.error("Error: Замовлення №{} не знайдено в черзі", orderNumber);
        }
    }

    public void draw() {
        logger.debug("Оновлення стану черги");
        System.out.println("Num | Name");
        for (Order order : orders) {
            System.out.println(order.number() + " | " + order.clientName());
        }
    }
}