package web;

import java.math.BigDecimal;

/** The area of the variant (the "M" in MVC). Borders belong to the area. */
public final class AreaChecker {

    private static final BigDecimal TWO = new BigDecimal("2");

    private AreaChecker() { }

    public static boolean isHit(BigDecimal x, BigDecimal y, BigDecimal r) {
        int sx = x.signum();
        int sy = y.signum();

        // top left: quarter circle with radius R
        boolean circle = sx <= 0 && sy >= 0
                && x.multiply(x).add(y.multiply(y)).compareTo(r.multiply(r)) <= 0;
        // top right: triangle (0,0), (R,0), (0,R/2)  ->  x + 2y <= R
        boolean triangle = sx >= 0 && sy >= 0
                && x.add(y.multiply(TWO)).compareTo(r) <= 0;
        // bottom left: rectangle, width R/2, height R
        boolean rectangle = sx <= 0 && sy <= 0
                && x.multiply(TWO).compareTo(r.negate()) >= 0
                && y.compareTo(r.negate()) >= 0;

        return circle || triangle || rectangle;
    }
}
