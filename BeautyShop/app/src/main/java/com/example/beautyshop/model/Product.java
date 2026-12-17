
package com.example.beautyshop.model;
public class Product {
    private int id;
    private String name;
    private String description;
    private int price;
    private int image;
    public Product(int id, String name, String description, int price, int image) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.image = image;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getPrice() {
        return price;
    }
    public int getImage() {
        return image;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public void setImage(int image) {
        this.image = image;
    }
}
