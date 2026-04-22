package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ShoppingCartTest {

    private static CartItem item(String id, int qty, String price) {
        return new CartItem(id, "urun-" + id, qty, new BigDecimal(price));
    }

    @Test
    @DisplayName("Bos sepetin ara toplami sifirdir")
    void emptyCartSubtotalIsZero() {
        ShoppingCart cart = new ShoppingCart();
        assertThat(cart.subtotal()).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("Urun eklendiginde ara toplam miktar*birim fiyat olur")
    void addComputesSubtotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 2, "50.00"));
        cart.add(item("p2", 1, "30.00"));

        assertThat(cart.subtotal()).isEqualByComparingTo("130.00");
    }

    @Test
    @DisplayName("Urun cikarilinca ara toplam guncellenir")
    void removeUpdatesSubtotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "100.00"));
        cart.add(item("p2", 2, "25.00"));

        cart.remove("p1");

        assertThat(cart.subtotal()).isEqualByComparingTo("50.00");
    }

    @Test
    @DisplayName("Yuzde indirim: ara toplamdan yuzde orani dusulur")
    void percentageDiscount() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "200.00"));

        BigDecimal total = cart.total(new PercentageDiscountRule(new BigDecimal("10")));

        assertThat(total).isEqualByComparingTo("180.00");
    }

    @Test
    @DisplayName("Kupon indirimi: sabit tutar dusulur, sifirin altina inmez")
    void couponDiscountDoesNotGoNegative() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "30.00"));

        BigDecimal total = cart.total(new CouponDiscountRule("TR50", new BigDecimal("50.00")));

        assertThat(total).isEqualByComparingTo("0.00");
    }

    @Test
    @DisplayName("Kupon indirimi: esik ustunde tutar dusulur")
    void couponDiscountAboveZero() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "200.00"));

        BigDecimal total = cart.total(new CouponDiscountRule("TR50", new BigDecimal("50.00")));

        assertThat(total).isEqualByComparingTo("150.00");
    }

    @Test
    @DisplayName("Ucretsiz kargo: esik ustunde 15.00 kargo ucreti dusulur")
    void freeShippingAboveThreshold() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "150.00"));

        BigDecimal total = cart.total(new FreeShippingRule(new BigDecimal("100.00")));

        assertThat(total).isEqualByComparingTo("135.00");
    }

    @Test
    @DisplayName("Ucretsiz kargo: esik altinda kural degisiklik yapmaz")
    void freeShippingBelowThreshold() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "80.00"));

        BigDecimal total = cart.total(new FreeShippingRule(new BigDecimal("100.00")));

        assertThat(total).isEqualByComparingTo("80.00");
    }

    @Test
    @DisplayName("Composite kural tum kurallari sirayla uygular")
    void compositeAppliesInOrder() {
        ShoppingCart cart = new ShoppingCart();
        cart.add(item("p1", 1, "200.00"));

        DiscountRule composite = new CompositeDiscountRule(List.of(
                new PercentageDiscountRule(new BigDecimal("10")),
                new CouponDiscountRule("TR20", new BigDecimal("20.00")),
                new FreeShippingRule(new BigDecimal("100.00"))
        ));

        BigDecimal total = cart.total(composite);

        assertThat(total).isEqualByComparingTo("145.00");
    }

    @Test
    @DisplayName("Bos sepet uzerinde composite kural sifir doner")
    void compositeOnEmptyCart() {
        ShoppingCart cart = new ShoppingCart();

        DiscountRule composite = new CompositeDiscountRule(List.of(
                new PercentageDiscountRule(new BigDecimal("10")),
                new CouponDiscountRule("X", new BigDecimal("5.00"))
        ));

        BigDecimal total = cart.total(composite);

        assertThat(total).isEqualByComparingTo("0");
    }
}
