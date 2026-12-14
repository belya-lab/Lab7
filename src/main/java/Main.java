import java.util.NoSuchElementException;

public class Main {

  public static void main(String[] args) {
    // Стек строк
    Stack<String> inventory = new Stack<>();
    inventory.push("Меч");
    inventory.push("Щит");
    inventory.push("Зелье");
    System.out.println("Инвентарь: " + inventory);
    System.out.println("Верхний предмет: " + inventory.peek());
    System.out.println("Извлечён: " + inventory.pop());
    System.out.println("Инвентарь: " + inventory);
    System.out.println("Размер: " + inventory.size());

    // Стек целых чисел
    Stack<Integer> levels = new Stack<>();
    levels.push(10);
    levels.push(25);
    levels.push(15);
    System.out.println("\nУровни: " + levels);
    System.out.println("Извлечён уровень: " + levels.pop());

    // Обобщённый метод max
    System.out.println("\nМаксимальный уровень: " + Utils.max(10, 25, 15));
    System.out.println("Максимальный урон: " + Utils.max(12.5, 35.8, 20.0));

    // Фабричный метод Pair.of
    Pair<String, Integer> item = Pair.of("Зелье", 5);
    System.out.println("\nПредмет и количество: " + item);

    // Проверка PECS
    Stack<Number> numbers = new Stack<>();
    levels.copyTo(numbers);
    System.out.println("\nСкопированные уровни: " + numbers);

    // Проверка unchecked-исключения
    Stack<String> empty = new Stack<>();
    try {
      empty.pop();
    } catch (NoSuchElementException e) {
      System.out.println("\nОшибка: " + e.getMessage());
    }
    System.out.println("Программа завершена.");
  }
}
