import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/** A generic inventory stack. */
public class Stack<T> {
  private final List<T> items = new ArrayList<>();

  public void push(T item) {
    items.add(item);
  }

  /** Removes the top item. */
  public T pop() {
    if (isEmpty()) {
      throw new NoSuchElementException("Инвентарь пуст!");
    }
    return items.remove(items.size() - 1);
  }

  /** Returns the top item without removing it. */
  public T peek() {
    if (isEmpty()) {
      throw new NoSuchElementException("Инвентарь пуст!");
    }
    return items.get(items.size() - 1);
  }

  public boolean isEmpty() {
    return items.isEmpty();
  }

  public int size() {
    return items.size();
  }

  /** Copies items in insertion order using PECS: Consumer Super. */
  public void copyTo(Stack<? super T> destination) {
    for (T item : new ArrayList<>(items)) {
      destination.push(item);
    }
  }

  @Override
  public String toString() {
    return items.toString();
  }
}
