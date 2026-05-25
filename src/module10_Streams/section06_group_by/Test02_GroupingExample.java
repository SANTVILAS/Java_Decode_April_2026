package module10_Streams.section06_group_by;

import java.util.*;
import java.util.stream.Collectors;

class Order {
    String status;
    double amount;

    Order(String status, double amount) {
        this.status = status;
        this.amount = amount;
    }

    public String getStatus() { return status; }
    public double getAmount() { return amount; }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Order{" +
                "status='" + status + '\'' +
                ", amount=" + amount +
                '}';
    }
}


public class Test02_GroupingExample {

    static void main() {

        List<Order> orders = Arrays.asList(
                new Order("DELIVERED", 250),
                new Order("PENDING", 150),
                new Order("DELIVERED", 450),
                new Order("CANCELLED", 100));

        java.util.Map<String,List<Order>> map =orders.stream().collect(Collectors.groupingBy(order -> order.getStatus()));

        System.out.println(map);
    }
}
