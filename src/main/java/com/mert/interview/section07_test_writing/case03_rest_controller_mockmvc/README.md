# Case 03 — ProductController MockMvc Slice Testleri

**Problem:** `ProductController` urun okuma, olusturma ve listeleme icin uc endpoint sunar. `ProductService`i bir slice testi icinde `@MockBean` ile degistirip `MockMvc` ile HTTP seviyesinde dogrulama yapacaksiniz. Spring context'i yalnizca web katmanini yuklesin; veritabani veya guvenlik yapisi gerekmiyor.

**Imza (verili, degismeyecek):**
```
GET  /products/{id}                    -> 200 ProductDto veya 404
POST /products  (CreateProductRequest) -> 201 ProductDto
GET  /products?category=...            -> 200 List<ProductDto>
```

**Kurallar — her `@Test` metodu sunlari dogrulamalidir:**
- `getById_returns200AndBody` — `ProductService.findById("p1")` stublanir, `GET /products/p1` -> `status().isOk()`, body alanlari `jsonPath` ile dogrulanir.
- `getById_notFoundReturns404` — service `ProductNotFoundException` firlatir, `GET /products/missing` -> `status().isNotFound()`.
- `create_returns201AndBody` — `POST /products` JSON govde ile cagrilir, `status().isCreated()` beklenir, donen JSON'da servisin dondurdugu id gorulur. Gonderilen JSON `CreateProductRequest` alanlarini tasir.
- `list_withoutCategory_returnsAll` — `GET /products` tum urunleri doner, `jsonPath("$.length()")` ile boyut dogrulanir.
- `list_withCategory_filtersResults` — `GET /products?category=elektronik` service'e dogru `category` parametresi ile gider; `ArgumentCaptor<String>` veya `verify(service).findAll("elektronik")` ile dogrulanir.

**Trendyol baglami:** Controller seviyesinde testler genelde tum Spring context yuklemeden sadece HTTP/JSON serileme davranisini dogrulamak ister. `@WebMvcTest` tam olarak bu slice'i yukler ve veritabani gibi bagimliliklari devreden cikarmaya olanak saglar.

**Ipuclari:**
- Sinif seviyesinde `@WebMvcTest(ProductController.class)` kullanin; `@MockBean ProductService`, `@Autowired MockMvc`.
- JSON serialestirmek icin `@Autowired ObjectMapper objectMapper` alip `objectMapper.writeValueAsString(request)` yazin.
- `mockMvc.perform(get("/products/p1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value("p1"));`
- `post(...).contentType(MediaType.APPLICATION_JSON).content(json)` POST gonderirken gereklidir.

**Nasil calistiririm:**
```bash
mvn -Dtest=ProductControllerTest test
```
