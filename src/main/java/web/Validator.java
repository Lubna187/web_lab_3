package web;

import java.math.BigDecimal;
import java.util.Set;

/** Server-side validation. BigDecimal keeps every digit, so the borders are exact. */
public final class Validator {

    private static final Set<String> RADII = Set.of("1", "2", "3", "4", "5");

    private Validator() { }

    public static BigDecimal radius(String value) {
        if (value == null || !RADII.contains(value)) {
            throw new IllegalArgumentException("R должен быть одним из значений 1, 2, 3, 4, 5");
        }
        return new BigDecimal(value);
    }

    public static BigDecimal number(String name, String value, BigDecimal min, BigDecimal max) {
        String text = value == null ? "" : value.trim().replace(',', '.');
        if (text.length() > 20 || !text.matches("-?\\d+(\\.\\d+)?")) {
            throw new IllegalArgumentException(name + " должен быть числом (не длиннее 20 символов)");
        }
        BigDecimal number = new BigDecimal(text);
        if (number.compareTo(min) < 0 || number.compareTo(max) > 0) {
            throw new IllegalArgumentException(
                    name + " должен быть от " + min.toPlainString() + " до " + max.toPlainString());
        }
        return number;
    }
}
