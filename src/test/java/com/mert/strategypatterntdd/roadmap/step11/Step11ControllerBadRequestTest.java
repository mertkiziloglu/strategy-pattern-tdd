package com.mert.strategypatterntdd.roadmap.step11;

import com.mert.strategypatterntdd.controller.PaymentController;
import com.mert.strategypatterntdd.service.PaymentService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Step 4.2 — Bilinmeyen type -> HTTP 400
// RED: Service IllegalArgumentException firlatir, handled degilse Spring 500 doner
// GREEN: Controller'a @ExceptionHandler(IllegalArgumentException.class)
//        -> ResponseEntity.badRequest().body(ex.getMessage())
@Disabled("Step 4.2 — bu adima geldiginde @Disabled satirini sil")
@WebMvcTest(PaymentController.class)
class Step11ControllerBadRequestTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    PaymentService paymentService;

    @Test
    void pay_shouldReturn400ForUnsupportedType() throws Exception {
        when(paymentService.processPayment(eq("FOO"), any(BigDecimal.class)))
                .thenThrow(new IllegalArgumentException("Unsupported payment type: FOO"));

        mockMvc.perform(post("/api/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"FOO\",\"amount\":10.0}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Unsupported payment type: FOO"));
    }
}
