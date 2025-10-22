package com.yunqi.yunqiserver.domain;

import java.sql.Timestamp;

import static com.yunqi.yunqiserver.statics.StaticProp.BASE_URL;

public class Jq {
    private int id;
    private String name;
    private String region;
    private float rate;
    private String text;
    private String img1;
    private String img2;
    private String img3;

    public String getImg1() {
        return img1;
    }

    public void setImg1(String img1) {
        this.img1 = BASE_URL + img1;
    }

    public String getImg2() {
        return img2;
    }

    public void setImg2(String img2) {
        this.img2 = BASE_URL +img2;
    }

    public String getImg3() {
        return img3;
    }

    public void setImg3(String img3) {
        this.img3 = BASE_URL +img3;
    }

    @Override
    public String toString() {
        return "Jq{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", region='" + region + '\'' +
                ", rate=" + rate +
                ", text='" + text + '\'' +
                '}';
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public float getRate() {
        return rate;
    }

    public void setRate(float rate) {
        this.rate = rate;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
