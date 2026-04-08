package re.demo1.repository;

import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class OrderRepository {

    private final Map<Long, String> orders = createOrders();

    public String getAllOrders() {
        return orders.entrySet()
                .stream()
                .map(entry -> entry.getKey() + ":" + entry.getValue())
                .collect(Collectors.joining(", ", "Orders: [", "]"));
    }

    public String getOrderById(Long id) {
        String order = orders.get(id);
        if (order == null) {
            return "Order not found for id=" + id;
        }
        return "Order detail for id=" + id + ": " + order;
    }

    private Map<Long, String> createOrders() {
        Map<Long, String> sampleOrders = new LinkedHashMap<>();
        sampleOrders.put(1L, "Fried rice x2");
        sampleOrders.put(2L, "Pho bo x1");
        sampleOrders.put(3L, "Spring rolls x3");
        return sampleOrders;
    }
}
