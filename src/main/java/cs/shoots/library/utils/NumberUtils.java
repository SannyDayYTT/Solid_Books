package cs.shoots.library.utils;

import java.math.BigDecimal;
import java.math.BigInteger;

public class NumberUtils {
    public static boolean isNaN(String number) {
        if (number == null) return true;
        try {
            new BigDecimal(number);
            return false;
        } catch (Exception exception) {
            return true;
        }
    }

    public static int intValue(Object n) {
        if (n instanceof Number) {
            return ((Number) n).intValue();
        }
        return Integer.parseInt((String) n);
    }

    public static long longValue(Object n) {
        if (n instanceof Number) {
            return ((Number) n).longValue();
        }
        return Long.parseLong((String) n);
    }

    public static double doubleValue(Object n) {
        if (n instanceof Number) {
            return ((Number) n).doubleValue();
        }
        return Double.parseDouble((String) n);
    }

    public static float floatValue(Object n) {
        if (n instanceof Number) {
            return ((Number) n).floatValue();
        }
        return Float.parseFloat((String) n);
    }

    public static boolean isInteger(String number) {
        if (number == null) return false;
        try {
            new BigInteger(number);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    public static boolean isDouble(String number) {
        try {
            new BigDecimal(number);
            return true;
        } catch (Exception exception) {
            return isFloat(number);
        }
    }

    public static boolean isFloat(String number) {
        try {
            new BigDecimal(number);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    public static boolean isBetween(double a, double b, double c) {
        return a <= c && b >= c;
    }
}
