@FunctionalInterface
public interface Calculation<T> {
    double calculate(T value);
}