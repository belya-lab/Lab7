/** Generic algorithms. */
public final class Utils {
  private Utils() {}

  /** Returns the largest of three comparable values. */
  public static <T extends Comparable<T>> T max(T a, T b, T c) {
    T result = a;
    if (b.compareTo(result) > 0) {
      result = b;
    }
    if (c.compareTo(result) > 0) {
      result = c;
    }
    return result;
  }
}
