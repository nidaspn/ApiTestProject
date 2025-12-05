package tests;

import models.Product;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Before;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DummyProductTest {

    @Before
    public void setup() {
        // Test edeceğimiz servisin ana adresi (Base URI)
        RestAssured.baseURI = "https://dummyjson.com";
    }

    // SENARYO 1: Listeyi Filtreleme ve Veri Görüntüleme (GET)
    @Test
    public void getLimitedProductsTest() {
        // İsteği gönder, gelen cevabı bir değişkene al
        var response = given()
                .queryParam("limit", 3)
                .when()
                .get("/products");

        // Gelen cevabın kontrolü (Assertion)
        response.then()
                .log().all()
                .statusCode(200)
                .time(lessThan(4000L))
                .body("products.size()", equalTo(3))
                // İlk gelen ürünün detaylarını kontrol et
                .body("products[0].title", containsString("Mascara"))
                .body("products[0].brand", equalTo("Essence"))
                .body("products[0].category", equalTo("beauty"))
                .body("products[0].availabilityStatus", equalTo("In Stock"));
    }

    // SENARYO 2: Yeni Ürün Oluşturma (POST)
    @Test
    public void addProductTest() {
        // Request Body
        Product newProduct = new Product(
                "Soft Pinch Liquid Blush",
                79.99,
                "Rare Beauty",
                "beauty",
                "Dewy finish, highly pigmented pink shade."
        );

        // İsteği gönder, gelen cevabı bir değişkene al
        var response = given()
                .contentType(ContentType.JSON)
                .body(newProduct)
                .log().all()
                .when()
                .post("/products/add");

        // Kontrol : Veri eklenmiş mi?
        response.then()
                .log().all()
                .statusCode(201)
                .time(lessThan(4000L))
                // İçerik doğrulama
                .body("title", equalTo("Soft Pinch Liquid Blush"))
                .body("brand", equalTo("Rare Beauty"))
                .body("category", equalTo("beauty"))
                .body("id", notNullValue());
    }
}