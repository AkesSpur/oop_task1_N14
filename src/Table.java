import java.util.*;
import java.util.function.Predicate;

public class Table {
    private List<String> columnNames;
    private List<List<Object>> rows;

    public Table() {
        columnNames = new ArrayList<>();
        rows = new ArrayList<>();
    }

    // Add a column
    // Добавить столбец
    public void addColumn(String name) {
        columnNames.add(name);
        // Initialize existing rows with null for new column
        // Инициализировать существующие строки нулевым значением для новой колонки
        for (List<Object> row : rows) {
            row.add(null);
        }
    }

    // Add a row with variable number of values
    // Добавить строку с переменным количеством значений
    public void addRow(Object... values) {
        if (values.length != columnNames.size()) {
            throw new IllegalArgumentException("Количество значений должно соответствовать количеству столбцов");
        }
        //Количество значений должно соответствовать количеству столбцов -> The number of values must correspond to the number of columns.
        rows.add(new ArrayList<>(Arrays.asList(values)));
    }

    // Get a row
    // Получить строку
    public List<Object> getRow(int index) {
        return rows.get(index);
    }

    // Get a column by name
    // Получить столбец по имени
    public List<Object> getColumn(String name) {
        int index = columnNames.indexOf(name);
        if (index == -1) throw new IllegalArgumentException("Нет такой колонки: " + name);
        //No such column -> Нет такой колонки
        List<Object> col = new ArrayList<>();
        for (List<Object> row : rows) {
            col.add(row.get(index));
        }
        return col;
    }

    // Get a single cell
    // Получить одну ячейку
    public Object getCell(int rowIndex, String columnName) {
        int colIndex = columnNames.indexOf(columnName);
        if (colIndex == -1) throw new IllegalArgumentException("Нет такой колонки: " + columnName);
        return rows.get(rowIndex).get(colIndex);
    }

    // Filter rows by column value
    // Фильтрация строк по значению столбца
    public List<List<Object>> filterByColumn(String columnName, Predicate<Object> condition) {
        int colIndex = columnNames.indexOf(columnName);
        if (colIndex == -1) throw new IllegalArgumentException("Нет такой колонки: " + columnName);
        List<List<Object>> result = new ArrayList<>();
        for (List<Object> row : rows) {
            if (condition.test(row.get(colIndex))) {
                result.add(row);
            }
        }
        return result;
    }

    // Group rows by column value
    // Группировать строки по значению столбца
    public Map<Object, List<List<Object>>> groupByColumn(String columnName) {
        int colIndex = columnNames.indexOf(columnName);
        if (colIndex == -1) throw new IllegalArgumentException("Нет такой колонки: " + columnName);
        Map<Object, List<List<Object>>> result = new HashMap<>();
        for (List<Object> row : rows) {
            Object key = row.get(colIndex);
            result.computeIfAbsent(key, k -> new ArrayList<>()).add(row);
        }
        return result;
    }

    // Print the table
    // Распечатать таблицу
    public void print() {
        System.out.println(columnNames);
        for (List<Object> row : rows) {
            System.out.println(row);
        }
    }
}
