import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class Practice7Test {
  @Test
  void stackUsesLifo() {
    Stack<String> stack = new Stack<>();
    stack.push("Меч");
    stack.push("Щит");
    assertEquals("Щит", stack.peek());
    assertEquals(2, stack.size());
    assertEquals("Щит", stack.pop());
    assertEquals("Меч", stack.pop());
    assertTrue(stack.isEmpty());
  }

  @Test
  void emptyStackThrowsException() {
    Stack<Integer> stack = new Stack<>();
    assertThrows(NoSuchElementException.class, stack::pop);
    assertThrows(NoSuchElementException.class, stack::peek);
  }

  @Test
  void copiesIntegersToNumberStack() {
    Stack<Integer> source = new Stack<>();
    source.push(10);
    source.push(25);
    Stack<Number> destination = new Stack<>();
    source.copyTo(destination);
    assertEquals(25, destination.pop());
    assertEquals(10, destination.pop());
    assertEquals(2, source.size());
  }

  @Test
  void findsMaximum() {
    assertEquals(25, Utils.max(10, 25, 15).intValue());
    assertEquals(9, Utils.max(9, 2, 1).intValue());
    assertEquals(9, Utils.max(1, 2, 9).intValue());
    assertEquals(5, Utils.max(5, 5, 5).intValue());
    assertEquals("c", Utils.max("a", "c", "b"));
  }

  @Test
  void pairStoresBothValues() {
    Pair<String, Integer> pair = Pair.of("Зелье", 5);
    assertEquals("Зелье", pair.getFirst());
    assertEquals(5, pair.getSecond().intValue());
  }
}
