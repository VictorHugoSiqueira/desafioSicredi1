package com.automation.tests;

import com.automation.ApiConstants;
import com.automation.tests.TestBase;
import com.automation.models.Product;
import com.automation.models.ProductRequest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductAddTests extends TestBase {

    @Test(description = "TC-ADD-01: Adicionar produto com dados válidos")
    public void testAddProductWithValidData() {
        System.out.println("Testando: Adicionar produto com dados válidos");

        ProductRequest newProduct = new ProductRequest(
                "Perfume Oil",
                "Mega Discount, Impression of A...",
                13,          
                8.4,
                4.26,
                65,
                "Impression of Acqua Di Gio",
                "fragrances",
                "https://i.dummyjson.com/data/products/11/thumnail.jpg"
        );

        Product createdProduct = given()
                .spec(requestSpec)
                .body(newProduct)
                .when()
                .post(ApiConstants.PRODUCTS_ADD)
                .then()
                .log().body()
                .statusCode(ApiConstants.STATUS_CREATED)
                .contentType("application/json")
                .body("id", notNullValue())
                .body("title", equalTo("Perfume Oil"))
                .body("price", equalTo(13))
                .body("brand", equalTo("Impression of Acqua Di Gio"))
                .body("category", equalTo("fragrances"))
                .body("stock", equalTo(65))
                .extract()
                .as(Product.class);

        Assert.assertNotNull(createdProduct.getId());
        Assert.assertTrue(createdProduct.getId() > 0);
        Assert.assertEquals(createdProduct.getTitle(), "Perfume Oil");
        Assert.assertEquals(createdProduct.getPrice(), 13);
        Assert.assertEquals(createdProduct.getStock(), Integer.valueOf(65));

        System.out.println("Produto criado com sucesso! ID: " + createdProduct.getId());
        System.out.println("   Título: " + createdProduct.getTitle());
        System.out.println("   Preço: " + createdProduct.getPrice());
    }

    @Test(description = "TC-ADD-02: Adicionar produto com dados mínimos (apenas título)")
    public void testAddProductWithMinimalData() {
        System.out.println("Testando: Adicionar produto com dados mínimos");

        ProductRequest minimalProduct = new ProductRequest();
        minimalProduct.setTitle("Produto Simples");
        minimalProduct.setPrice(99);

        given()
                .spec(requestSpec)
                .body(minimalProduct)
                .when()
                .post(ApiConstants.PRODUCTS_ADD)
                .then()
                .log().body()
                .statusCode(ApiConstants.STATUS_CREATED)
                .body("id", notNullValue())
                .body("title", equalTo("Produto Simples"))
                .body("price", equalTo(99));

        System.out.println("✅ Produto mínimo criado com sucesso!");
    }

    @Test(description = "TC-ADD-03: Tentar adicionar produto sem título")
    public void testAddProductWithoutTitle() {
        System.out.println("Testando: Adicionar produto sem título");

        ProductRequest invalidProduct = new ProductRequest();
        invalidProduct.setPrice(50);
        invalidProduct.setDescription("Produto sem título");

        given()
                .spec(requestSpec)
                .body(invalidProduct)
                .when()
                .post(ApiConstants.PRODUCTS_ADD)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST);

        System.out.println("Validação de título obrigatório funcionando!");
    }

    @Test(description = "TC-ADD-04: Adicionar produto com preço negativo (teste de borda)")
    public void testAddProductWithNegativePrice() {
        System.out.println("Testando: Adicionar produto com preço negativo");

        ProductRequest negativePriceProduct = new ProductRequest();
        negativePriceProduct.setTitle("Produto com Preço Negativo");
        negativePriceProduct.setPrice(-10);

        given()
                .spec(requestSpec)
                .body(negativePriceProduct)
                .when()
                .post(ApiConstants.PRODUCTS_ADD)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST)
                .body("price", lessThan(0));

        System.out.println("Teste de preço negativo concluído!");
    }

    @Test(description = "TC-ADD-05: Valida estrutura completa da resposta")
    public void testValidateProductResponseStructure() {
        System.out.println("Testando: Validação da estrutura da resposta");

        ProductRequest testProduct = new ProductRequest(
                "Test Product",
                "Description for test",
                100,
                10.0,
                4.5,
                50,
                "Test Brand",
                "test-category",
                "https://example.com/image.jpg"
        );

        given()
                .spec(requestSpec)
                .body(testProduct)
                .when()
                .post(ApiConstants.PRODUCTS_ADD)
                .then()
                .statusCode(ApiConstants.STATUS_CREATED)
                .body("$", hasKey("id"))
                .body("$", hasKey("title"))
                .body("$", hasKey("description"))
                .body("$", hasKey("price"))
                .body("$", hasKey("discountPercentage"))
                .body("$", hasKey("rating"))
                .body("$", hasKey("stock"))
                .body("$", hasKey("brand"))
                .body("$", hasKey("category"))
                .body("$", hasKey("thumbnail"));

        System.out.println("Estrutura da resposta validada!");
    }
}