package com.mert.strategypatterntdd.roadmap.step10;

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

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Step 4.1 — REST katmani happy path
// RED: PaymentController yok (veya endpoint yok)
// GREEN: PaymentRequest record(type, amount) + @RestController + @PostMapping("/api/payments")
//        -> paymentService.processPayment(req.type(), req.amount()) sonucunu ResponseEntity.ok ile don
@Disabled("Step 4.1 — bu adima geldiginde @Disabled satirini sil")
@WebMvcTest(PaymentController.class)
class Step10ControllerHappyPathTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    PaymentService paymentService;

    @Test
    void pay_shouldReturn200AndReceipt() throws Exception {
        when(paymentService.processPayment("CREDIT_CARD", BigDecimal.valueOf(100.0)))
                .thenReturn("Paid 100.0 via CreditCard");

        mockMvc.perform(post("/api/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"CREDIT_CARD\",\"amount\":100.0}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Paid 100.0 via CreditCard"));
    }
}
