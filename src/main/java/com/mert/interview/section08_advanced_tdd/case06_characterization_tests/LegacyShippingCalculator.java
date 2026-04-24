package com.mert.interview.section08_advanced_tdd.case06_characterization_tests;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LegacyShippingCalculator {

    public BigDecimal calc(double w, double d, boolean p, boolean f) {
        double r = 0.0;
        if (w <= 0 || d <= 0) { return BigDecimal.ZERO; }
        if (w < 1) { r = 5.0; }
        else if (w >= 1 && w < 5) {
            r = 5.0 + (w - 1) * 2.0;
        } else {
            if (w < 10) { r = 5.0 + 4 * 2.0 + (w - 5) * 1.5; }
            else r = 5.0 + 4 * 2.0 + 5 * 1.5 + (w - 10) * 1.2;
        }
        double dm;
        if (d < 50) dm = 1.0;
        else if (d < 100) dm = 1.2;
        else if (d < 250) dm = 1.5;
        else if (d < 500) dm = 1.8;
        else dm = 2.2;
        r = r * dm;
        if (f) {
            r = r + 7.5;
            if (w > 5) r = r * 1.1;
        }
        if (p) {
            if (r < 20) r = r * 0.9;
            else r = r - 3;
        }
        if (d >= 500 && !p) r = r + 5;
        if (r < 3) r = 3;
        return BigDecimal.valueOf(r).setScale(2, RoundingMode.HALF_UP);
    }
}
