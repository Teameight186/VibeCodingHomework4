import java.util.List;

public class Calculator {
    enum Delivery { PICKUP, COURIER }

    record Order(String name, int price, int quantity, Delivery delivery, boolean urgent) {
        String summary() {
            if (name.isBlank()) {
                return error("название товара не должно быть пустым");
            }
            if (price < 0) {
                return error("цена должна быть неотрицательной");
            }
            if (quantity <= 0) {
                return error("количество должно быть целым числом больше 0");
            }

            long subtotal = (long) price * quantity;
            int shipping = delivery == Delivery.COURIER ? 300 : 0;
            int urgency = urgent ? 500 : 0;
            long total = subtotal + shipping + urgency;
            return "%s | подытог: %d | доставка: %d | срочность: %d | итого: %d"
                    .formatted(name, subtotal, shipping, urgency, total);
        }

        private String error(String reason) {
            return "Ошибка заказа «" + name + "»: " + reason;
        }
    }

    public static void main(String[] args) {
        var orders = List.of(
                new Order("Набор стикеров", 250, 4, Delivery.PICKUP, false),
                new Order("Футболка", 1200, 2, Delivery.COURIER, true),
                new Order("Значок", 150, 0, Delivery.PICKUP, false),
                new Order("Плакат", -100, 1, Delivery.COURIER, false)
        );
        for (Order order : orders) {
            System.out.println(order.summary());
        }
    }
}
