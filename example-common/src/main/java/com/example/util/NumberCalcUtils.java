package com.example.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 数学计算工具类
 * @author zexiao.huang
 * @since 2025-06-30 10:17:20
 */
public class NumberCalcUtils {

    // 转为 BigDecimal
    private static BigDecimal toBigDecimal(Object number) {
        if (number == null) {
            return BigDecimal.ZERO;
        } else if (number instanceof BigDecimal) {
            return (BigDecimal) number;
        } else if (number instanceof Number) {
            return new BigDecimal(number.toString());
        } else if (number instanceof String) {
            try {
                return new BigDecimal((String) number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("无法将字符串转换为数字: " + number);
            }
        } else {
            throw new IllegalArgumentException("不支持的数字类型: " + number.getClass().getName());
        }
    }

    // 转为指定类型
    @SuppressWarnings("unchecked")
    private static <T> T convert(BigDecimal value, Class<T> targetType) {
        if (targetType == BigDecimal.class) {
            return (T) value;
        } else if (targetType == Integer.class) {
            return (T) Integer.valueOf(value.intValue());
        } else if (targetType == Long.class) {
            return (T) Long.valueOf(value.longValue());
        } else if (targetType == Double.class) {
            return (T) Double.valueOf(value.doubleValue());
        } else if (targetType == Float.class) {
            return (T) Float.valueOf(value.floatValue());
        } else if (targetType == String.class) {
            return (T) value.toPlainString();
        } else {
            throw new IllegalArgumentException("不支持的目标类型: " + targetType);
        }
    }

    public static <T> T add(Object a, Object b, int scale, Class<T> targetType) {
        BigDecimal result = toBigDecimal(a).add(toBigDecimal(b)).setScale(scale, RoundingMode.HALF_UP);
        return convert(result, targetType);
    }

    public static <T> T subtract(Object a, Object b, int scale, Class<T> targetType) {
        BigDecimal result = toBigDecimal(a).subtract(toBigDecimal(b)).setScale(scale, RoundingMode.HALF_UP);
        return convert(result, targetType);
    }

    public static <T> T multiply(Object a, Object b, int scale, Class<T> targetType) {
        BigDecimal result = toBigDecimal(a).multiply(toBigDecimal(b)).setScale(scale, RoundingMode.HALF_UP);
        return convert(result, targetType);
    }

    public static <T> T divide(Object a, Object b, int scale, Class<T> targetType) {
        BigDecimal divisor = toBigDecimal(b);
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("除数不能为 0");
        }
        BigDecimal result = toBigDecimal(a).divide(divisor, scale, RoundingMode.HALF_UP);
        return convert(result, targetType);
    }

    public static <T> T percent(Object numerator, Object denominator, int scale, Class<T> targetType) {
        return multiply(divide(numerator, denominator, scale + 2, BigDecimal.class), 100, scale, targetType);
    }


    // 计算百分比，返回带 % 的字符串
    public static String percent(Object numerator, Object denominator, int scale) {
        BigDecimal num = toBigDecimal(numerator);
        BigDecimal den = toBigDecimal(denominator);

        if (den.compareTo(BigDecimal.ZERO) == 0) {
            return "0%";
        }

        BigDecimal percent = num
                .divide(den, scale + 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(scale, RoundingMode.HALF_UP);

        return percent.toPlainString() + "%";
    }
}

