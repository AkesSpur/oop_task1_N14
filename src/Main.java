import java.util.*;

public class Main {
    public static void main(String[] args) {
        Table table = new Table();
        table.addColumn("Имя");
        table.addColumn("Возраст");
        table.addColumn("Город");

        table.addRow("Mike", 30, "Moscow");
        table.addRow("Akes", 25, "Saint Petersburg");
        table.addRow("Egor", 30, "Moscow");

        System.out.println("--- Полный стол ---");
        //Полный стол -> Full Table
        table.print();

        //Filter Age -> Возраст фильтра
        System.out.println("\n --- Возраст фильтра = 30 ---");
        List<List<Object>> filtered = table.filterByColumn("Возраст", val -> ((int) val) == 30);
        filtered.forEach(System.out::println);

        //Group by City -> Группировать по городу
        System.out.println("\n --- Группировать по городу ---");
        Map<Object, List<List<Object>>> grouped = table.groupByColumn("Город");
        grouped.forEach((key, value) -> {
            System.out.println(key + ": " + value);
        });
    }
}