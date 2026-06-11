package com.chpz.furnis.entity;

import java.math.BigDecimal;

public class Furnish {
    /*
     `id` INT UNSIGNED PRIMARY KEY AUTO_INCREMENT, #id
     `name` VARCHAR(64) NOT NULL, #家居名
     `maker` VARCHAR(64) NOT NULL, #制造商
     `price` DECIMAL(11,2) NOT NULL , #价格 定点数
     `sales` INT UNSIGNED NOT NULL, #销量
     `stock` INT UNSIGNED NOT NULL, #库存
     `img_path` VARCHAR(256) NOT NULL #存放图片的路
     */
    private Integer id;
    private String name;
    private String maker;
    private BigDecimal price;
    private Integer sales;
    private Integer stock;
    private String imgPath = "assets/images/product-image/default.jpg";

    public Furnish() {
    }

    public Furnish(Integer id, String name, String maker, BigDecimal price, Integer sales, Integer stock, String imgPath) {
        this.id = id;
        this.name = name;
        this.maker = maker;
        this.price = price;
        this.sales = sales;
        this.stock = stock;
        if(!(imgPath == null || "".equals(imgPath))){
            this.imgPath = imgPath;
        }

    }

    @Override
    public String toString() {
        return "Furnish{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", maker='" + maker + '\'' +
                ", price=" + price +
                ", sales=" + sales +
                ", stock='" + stock + '\'' +
                ", imgPath='" + imgPath + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMaker() {
        return maker;
    }

    public void setMaker(String maker) {
        this.maker = maker;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getSales() {
        return sales;
    }

    public void setSales(Integer sales) {
        this.sales = sales;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getImgPath() {
        return imgPath;
    }

    public void setImgPath(String imgPath) {
        this.imgPath = imgPath;
    }
}
