package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.Address;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.AddressTestDataBuilder;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.Customer;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.CustomerTestDataBuilder;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.Order;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.OrderItem;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.OrderMother;
import com.mert.interview.section08_advanced_tdd.case04_test_data_builder.OrderTestDataBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class OrderTestDataBuilderTest {

    @Test
    @DisplayName("defaults: anOrder().build() gecerli bir Order dondurur")
    void defaults_produceValidOrder() {
        // TODO: Order order = OrderTestDataBuilder.anOrder().build();
        //       assertThat(order).isNotNull();
        //       assertThat(order.id()).isNotBlank();
        //       assertThat(order.customer()).isNotNull();
        //       assertThat(order.items()).isNotEmpty();
        //       assertThat(order.discount()).isNotNull();
        //       assertThat(order.createdAt()).isNotNull();
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("with*: default degerleri ezme")
    void withMethods_overrideDefaults() {
        // TODO: anOrder().withId("custom").withDiscount(new BigDecimal("15.00")).build()
        //       assertThat(order.id()).isEqualTo("custom");
        //       assertThat(order.discount()).isEqualByComparingTo("15.00");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("chainable: tum with*'ler this doner")
    void buildersAreChainable() {
        // TODO: anOrder().withId("o").withDiscount(BigDecimal.ONE).withItem(new OrderItem("x","y",1,BigDecimal.TEN)).build();
        //       assertion: chain kirilmadan Order uretildi
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("CustomerTestDataBuilder.asVip() vip flag'i true yapar")
    void customerBuilder_asVip() {
        // TODO: Customer c = CustomerTestDataBuilder.aCustomer().asVip().build();
        //       assertThat(c.vip()).isTrue();
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("AddressTestDataBuilder: default adres Istanbul")
    void addressBuilder_defaultsToIstanbul() {
        // TODO: Address a = AddressTestDataBuilder.anAddress().build();
        //       assertThat(a.city()).isEqualTo("Istanbul");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("OrderMother.simple(): tek item, discount=0")
    void mother_simple_hasOneItemAndNoDiscount() {
        // TODO: Order o = OrderMother.simple();
        //       assertThat(o.items()).hasSize(1);
        //       assertThat(o.discount()).isEqualByComparingTo("0");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("OrderMother.withTwoItems(): iki item")
    void mother_withTwoItems() {
        // TODO: assertThat(OrderMother.withTwoItems().items()).hasSize(2);
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("OrderMother.withDiscount(): discount > 0")
    void mother_withDiscount() {
        // TODO: assertThat(OrderMother.withDiscount().discount()).isGreaterThan(BigDecimal.ZERO);
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("OrderMother.vipCustomer(): customer.vip == true")
    void mother_vipCustomer() {
        // TODO: assertThat(OrderMother.vipCustomer().customer().vip()).isTrue();
        throw new UnsupportedOperationException("TODO: implement");
    }
}
