package com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd;

import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.RecommendationController;
import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.RecommendationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RecommendationController.class)
class RecommendationControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    RecommendationService service;

    // Outside-In 1. katman: HTTP dilim testi. Service mock; sadece controller'in
    // kontratini dogrula (status, JSON shape, path variable'i service'e iletme).

    @Test
    @DisplayName("GET /products/{id}/recommendations: 200 + JSON array, service'e id iletir")
    void returnsJsonArray_andForwardsIdToService() throws Exception {
        // TODO: when(service.recommendFor("p1")).thenReturn(List.of(
        //     new Product("r1","R1","books", new BigDecimal("9.99")),
        //     new Product("r2","R2","books", new BigDecimal("12.50"))
        // ));
        // mockMvc.perform(get("/products/p1/recommendations"))
        //        .andExpect(status().isOk())
        //        .andExpect(jsonPath("$", hasSize(2)))
        //        .andExpect(jsonPath("$[0].id").value("r1"));
        // verify(service).recommendFor("p1");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("GET /products/{id}/recommendations: bos liste -> 200 + []")
    void emptyList_returnsEmptyArray() throws Exception {
        // TODO: when(service.recommendFor("p404")).thenReturn(List.of());
        // mockMvc.perform(get("/products/p404/recommendations"))
        //        .andExpect(status().isOk())
        //        .andExpect(jsonPath("$", hasSize(0)));
        throw new UnsupportedOperationException("TODO: implement");
    }
}
