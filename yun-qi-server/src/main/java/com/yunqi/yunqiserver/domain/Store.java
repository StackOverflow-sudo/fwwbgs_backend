package com.yunqi.yunqiserver.domain;

import static com.yunqi.yunqiserver.statics.StaticProp.BASE_URL;

public class Store {
    int id;
    String name;
    float price;
    String img;

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = BASE_URL+img;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
