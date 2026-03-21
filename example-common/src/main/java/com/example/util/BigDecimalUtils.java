package com.example.util;

import lombok.experimental.UtilityClass;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@UtilityClass
public class BigDecimalUtils {
    public DecimalFormat df = new DecimalFormat("0.######");
    public String convertNormal(BigDecimal value) {
       return df.format(value);
    }
}
