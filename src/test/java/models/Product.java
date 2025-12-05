package models;

public class Product { // ürün özellikleri
    private String title;
    private double price;
    private String brand;
    private String category;
    private String description;

    // Boş Constructor
    public Product() {
    }

    // Tüm verileri girmemizi sağlayan Dolu Constructor
    public Product(String title, double price, String brand, String category, String description) {
        this.title = title;
        this.price = price;
        this.brand = brand;
        this.category = category;
        this.description = description;
    }

    // --- Getter ve Setter Metotları ---
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}