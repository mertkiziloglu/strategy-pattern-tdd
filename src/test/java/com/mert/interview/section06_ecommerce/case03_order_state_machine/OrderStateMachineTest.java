package com.mert.interview.section06_ecommerce.case03_order_state_machine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.CANCELLED;
import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.CREATED;
import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.DELIVERED;
import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.PAID;
import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.PREPARING;
import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.RETURNED;
import static com.mert.interview.section06_ecommerce.case03_order_state_machine.OrderStatus.SHIPPED;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderStateMachineTest {

    private final OrderStateMachine machine = new OrderStateMachine();

    static Stream<Arguments> validTransitions() {
        return Stream.of(
                Arguments.of(CREATED, PAID),
                Arguments.of(CREATED, CANCELLED),
                Arguments.of(PAID, PREPARING),
                Arguments.of(PAID, CANCELLED),
                Arguments.of(PREPARING, SHIPPED),
                Arguments.of(SHIPPED, DELIVERED),
                Arguments.of(DELIVERED, RETURNED)
        );
    }

    @ParameterizedTest(name = "{0} -> {1} gecerli gecis")
    @MethodSource("validTransitions")
    @DisplayName("Tum gecerli gecisler hedef durumu doner")
    void validTransitionReturnsTarget(OrderStatus from, OrderStatus to) {
        assertThat(machine.transition(from, to)).isEqualTo(to);
        assertThat(machine.canTransition(from, to)).isTrue();
    }

    @Test
    @DisplayName("CREATED dogrudan SHIPPED olamaz")
    void cannotGoCreatedToShipped() {
        assertThatThrownBy(() -> machine.transition(CREATED, SHIPPED))
                .isInstanceOf(IllegalStateTransitionException.class)
                .hasMessageContaining("CREATED")
                .hasMessageContaining("SHIPPED");
    }

    @Test
    @DisplayName("DELIVERED durumundan CANCELLED'a gecilemez")
    void cannotCancelDelivered() {
        assertThatThrownBy(() -> machine.transition(DELIVERED, CANCELLED))
                .isInstanceOf(IllegalStateTransitionException.class);
        assertThat(machine.canTransition(DELIVERED, CANCELLED)).isFalse();
    }

    @Test
    @DisplayName("SHIPPED durumundan PAID'e geriye donulemez")
    void cannotGoBackToPaid() {
        assertThatThrownBy(() -> machine.transition(SHIPPED, PAID))
                .isInstanceOf(IllegalStateTransitionException.class);
    }

    @Test
    @DisplayName("Ayni duruma gecis gecersizdir")
    void selfTransitionIsInvalid() {
        assertThatThrownBy(() -> machine.transition(PAID, PAID))
                .isInstanceOf(IllegalStateTransitionException.class);
        assertThat(machine.canTransition(PAID, PAID)).isFalse();
    }

    @Test
    @DisplayName("RETURNED'den baska bir duruma gecilemez")
    void returnedIsTerminal() {
        assertThat(machine.canTransition(RETURNED, CREATED)).isFalse();
        assertThat(machine.canTransition(RETURNED, DELIVERED)).isFalse();
    }

    @Test
    @DisplayName("CANCELLED terminal durumdur")
    void cancelledIsTerminal() {
        assertThat(machine.canTransition(CANCELLED, PAID)).isFalse();
        assertThat(machine.canTransition(CANCELLED, CREATED)).isFalse();
    }
}
