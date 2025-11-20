import java.util.*;

public class Main {
    public static void main(String[] args) {
        Table table = new Table();
        table.addColumn("Name");
        table.addColumn("Age");
        table.addColumn("City");

        table.addRow("Alice", 30, "Moscow");
        table.addRow("Bob", 25, "Saint Petersburg");
        table.addRow("Charlie", 30, "Moscow");

        System.out.println("--- Full Table ---");
        table.print();

        System.out.println("\n --- Filter Age = 30 ---");
        List<List<Object>> filtered = table.filterByColumn("Age", val -> ((int) val) == 30);
        filtered.forEach(System.out::println);

        System.out.println("\n --- Group by City ---");
        Map<Object, List<List<Object>>> grouped = table.groupByColumn("City");
        grouped.forEach((key, value) -> {
            System.out.println(key + ": " + value);
        });
    }
}