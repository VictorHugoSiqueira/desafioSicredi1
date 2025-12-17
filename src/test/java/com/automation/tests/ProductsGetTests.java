package com.automation.tests;

import com.automation.ApiConstants;
import com.automation.tests.TestBase;
import com.automation.models.Product;
import com.automation.models.ProductsResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductsGetTests extends TestBase {

    @Test(description = "Cenário 1: Buscar todos os produtos")
    public void testGetAllProducts() {
        ProductsResponse response = given()
                .spec(requestSpec)
                .when()
                .get(ApiConstants.PRODUCTS_ENDPOINT)
                .then()
                .log().body()
                .statusCode(ApiConstants.STATUS_OK)
                .body("products", not(empty()))
                .body("total", greaterThan(0))
                .body("skip", equalTo(0))
                .body("limit", equalTo(30))
                .body("products.size()", equalTo(30))
                .body("products[0].id", equalTo(1))
                .body("products[0].title", equalTo("Essence Mascara Lash Princess"))
                .body("products[0].price", equalTo(9.99f))
                .extract()
                .as(ProductsResponse.class);

        Assert.assertTrue(response.getTotal() >= 100);
        Assert.assertEquals(response.getSkip(), 0);
        Assert.assertEquals(response.getLimit(), 30);
        Assert.assertNotNull(response.getProducts());
        Assert.assertEquals(response.getProducts().size(), 30);

        System.out.println("Busca de todos os produtos OK!");
        System.out.println("   Total: " + response.getTotal());
        System.out.println("   Mostrando: " + response.getProducts().size());
    }

    @Test(description = "Cenário 2: Buscar produto por ID existente")
    public void testGetProductById() {
        int productId = 1;

        Product product = given()
                .spec(requestSpec)
                .pathParam("id", productId)
                .when()
                .get(ApiConstants.PRODUCT_BY_ID_ENDPOINT)
                .then()
                .log().body()
                .statusCode(ApiConstants.STATUS_OK)
                .body("id", equalTo(productId))
                .body("title", equalTo("Essence Mascara Lash Princess"))
                .body("description", containsString("The Essence Mascara Lash Princess"))
                .body("price", equalTo(9.99f))
                .body("brand", equalTo("Essence"))
                .body("category", equalTo("beauty"))
                .body("stock", greaterThan(50))
                .body("rating", greaterThan(2f))
                .body("images", not(empty()))
                .extract()
                .as(Product.class);

        Assert.assertEquals(product.getId(), Integer.valueOf(productId));
        Assert.assertEquals(product.getTitle(), "Essence Mascara Lash Princess");
        Assert.assertEquals(product.getBrand(), "Essence");
        Assert.assertEquals(product.getCategory(), "beauty");
        Assert.assertTrue(product.getPrice() > 0);
        Assert.assertTrue(product.getStock() > 0);
        Assert.assertNotNull(product.getImages());
        Assert.assertFalse(product.getImages().isEmpty());

        System.out.println("Produto encontrado!");
        System.out.println("   Título: " + product.getTitle());
        System.out.println("   Preço: $" + product.getPrice());
        System.out.println("   Estoque: " + product.getStock() + " unidades");
    }

    @Test(description = "Cenário 3: Buscar produto com ID inexistente (404)")
    public void testGetProductByIdNotFound() {
        int nonExistentId = 99999;

        given()
                .spec(requestSpec)
                .pathParam("id", nonExistentId)
                .when()
                .get(ApiConstants.PRODUCT_BY_ID_ENDPOINT)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_NOT_FOUND)
                .body("message", notNullValue());

        System.out.println("Produto não encontrado - Status 404 OK!");
    }

    @Test(description = "Cenário 4: Buscar produto com ID inválido (negativo)")
    public void testGetProductWithInvalidId() {
        given()
                .spec(requestSpec)
                .pathParam("id", -1)
                .when()
                .get(ApiConstants.PRODUCT_BY_ID_ENDPOINT)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_NOT_FOUND);
    }

    @Test(description = "Cenário 5: Buscar produto por ID = 2 (iPhone X)")
    public void testGetProductById2() {
        System.out.println("Testando: Buscar produto por ID = 2 (iPhone X)");

        given()
                .spec(requestSpec)
                .pathParam("id", 2)
                .when()
                .get(ApiConstants.PRODUCT_BY_ID_ENDPOINT)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .body("id", equalTo(2))
                .body("title", equalTo("Eyeshadow Palette with Mirror"))
                .body("price", equalTo(19.99f))
                .body("brand", equalTo("Glamour Beauty"));
    }

    @Test(description = "Cenário 6: Buscar produtos com paginação (skip e limit)")
    public void testGetProductsWithPagination() {
        ProductsResponse response = given()
                .spec(requestSpec)
                .queryParam("skip", 10)
                .queryParam("limit", 5)
                .when()
                .get(ApiConstants.PRODUCTS_ENDPOINT)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .body("skip", equalTo(10))
                .body("limit", equalTo(5))
                .body("products.size()", equalTo(5))
                .extract()
                .as(ProductsResponse.class);

        Assert.assertEquals(response.getSkip(), 10);
        Assert.assertEquals(response.getLimit(), 5);
        Assert.assertEquals(response.getProducts().size(), 5);

        System.out.println("Paginação funcionando!");
        System.out.println("   Pulou: " + response.getSkip() + " produtos");
        System.out.println("   Limite: " + response.getLimit() + " por página");
    }
}