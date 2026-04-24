package com.mert.interview.section07_test_writing.case03_rest_controller_mockmvc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

class ProductControllerTest {

    // TODO: Slice testi kurulumu
    // @WebMvcTest(ProductController.class) sinif seviyesine.
    // @Autowired MockMvc mockMvc;
    // @MockBean ProductService productService;
    // @Autowired ObjectMapper objectMapper;

    @Test
    @DisplayName("GET /products/{id} bulundugunda 200 ve JSON doner")
    void getById_returns200AndBody() {
        /*
         * TODO:
         * 1) ProductDto dto = new ProductDto("p1", "Kitap", new BigDecimal("50.00"), "kitap");
         * 2) when(productService.findById("p1")).thenReturn(dto);
         * 3) mockMvc.perform(get("/products/p1"))
         *      .andExpect(status().isOk())
         *      .andExpect(jsonPath("$.id").value("p1"))
         *      .andExpect(jsonPath("$.name").value("Kitap"))
         *      .andExpect(jsonPath("$.price").value(50.00))
         *      .andExpect(jsonPath("$.category").value("kitap"));
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("GET /products/{id} bulunamazsa 404 doner")
    void getById_notFoundReturns404() {
        /*
         * TODO:
         * 1) when(productService.findById("missing")).thenThrow(new ProductNotFoundException("missing"));
         * 2) mockMvc.perform(get("/products/missing"))
         *      .andExpect(status().isNotFound());
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("POST /products yeni urun olusturur ve 201 doner")
    void create_returns201AndBody() {
        /*
         * TODO:
         * 1) CreateProductRequest request = new CreateProductRequest("Kalem", new BigDecimal("10.00"), "kirtasiye");
         * 2) ProductDto created = new ProductDto("generated-id", "Kalem", new BigDecimal("10.00"), "kirtasiye");
         * 3) when(productService.create(any(CreateProductRequest.class))).thenReturn(created);
         * 4) String json = objectMapper.writeValueAsString(request);
         * 5) mockMvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(json))
         *      .andExpect(status().isCreated())
         *      .andExpect(jsonPath("$.id").value("generated-id"))
         *      .andExpect(jsonPath("$.name").value("Kalem"));
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("GET /products kategori yoksa tum urunleri doner")
    void list_withoutCategory_returnsAll() {
        /*
         * TODO:
         * 1) when(productService.findAll(null)).thenReturn(List.of(
         *      new ProductDto("p1", "A", new BigDecimal("1.00"), "x"),
         *      new ProductDto("p2", "B", new BigDecimal("2.00"), "y")));
         * 2) mockMvc.perform(get("/products"))
         *      .andExpect(status().isOk())
         *      .andExpect(jsonPath("$.length()").value(2))
         *      .andExpect(jsonPath("$[0].id").value("p1"));
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("GET /products?category=X servise dogru parametre iletir")
    void list_withCategory_filtersResults() {
        /*
         * TODO:
         * 1) when(productService.findAll("elektronik")).thenReturn(List.of(
         *      new ProductDto("p1", "Telefon", new BigDecimal("5000.00"), "elektronik")));
         * 2) mockMvc.perform(get("/products").param("category", "elektronik"))
         *      .andExpect(status().isOk())
         *      .andExpect(jsonPath("$.length()").value(1))
         *      .andExpect(jsonPath("$[0].category").value("elektronik"));
         * 3) verify(productService).findAll("elektronik");
         */
        fail("not implemented");
    }
}
