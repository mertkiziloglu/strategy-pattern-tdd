package com.mert.strategypatterntdd.roadmap.step12;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Step 5.1 — Full Spring context E2E: tum @Component strategy'ler gercek service'e inject oluyor mu?
// Bu test mock kullanmaz — controller -> service -> strategy tum zincir ayakta
// RED: strategy class'larinda @Component yoksa Spring map'i bos toplar, 400 doner
// GREEN: Her strategy'de @Component annotation'i oldugundan emin ol
@Disabled("Step 5.1 — bu adima geldiginde @Disabled satirini sil")
@SpringBootTest
@AutoConfigureMockMvc
class Step12FullStackIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void post_withCrypto_shouldReturnCryptoReceipt() throws Exception {
        mockMvc.perform(post("/api/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"CRYPTO\",\"amount\":75.0}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Paid 75.0 via Crypto"));
    }

    @Test
    void post_withUnknownType_shouldReturn400() throws Exception {
        mockMvc.perform(post("/api/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"UNKNOWN\",\"amount\":10.0}"))
                .andExpect(status().isBadRequest());
    }
}
