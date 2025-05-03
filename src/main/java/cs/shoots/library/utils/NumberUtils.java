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


    public static double doubleValue(Object n) {
        if (n instanceof Number) {
            return ((Number) n).doubleValue();
        }
        return Double.parseDouble((String) n);
    }

}
