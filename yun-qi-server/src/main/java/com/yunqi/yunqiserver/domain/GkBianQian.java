package com.yunqi.yunqiserver.domain;

import java.sql.Timestamp;

import static com.yunqi.yunqiserver.statics.StaticProp.BASE_URL;

public class GkBianQian {
    private Timestamp time;
    private String text;
    private int id;
    private int user_id;
    private String img1;
    private String img2;
    private int is_public;
    private int like;
    private String title;
    public GkBianQian(){};
    public GkBianQian(Timestamp time, String text, int id, int user_id, String img1, String img2, int is_public, int like, String title) {
        this.time = time;
        this.text = text;
        this.id = id;
        this.user_id = user_id;
        this.img1 = img1;
        this.img2 = img2;
        this.is_public = is_public;
        this.like = like;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getLike() {
        return like;
    }

    public void setLike(int like) {
        this.like = like;
    }

    @Override
    public String toString() {
        return "GkBianQian{" +
                "time=" + time +
                ", text='" + text + '\'' +
                ", id=" + id +
                ", user_id=" + user_id +
                ", img1='" + img1 + '\'' +
                ", img2='" + img2 + '\'' +
                ", is_public=" + is_public +
                '}';
    }

    public Timestamp getTime() {
        return time;
    }

    public void setTime(Timestamp time) {
        this.time = time;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getImg1() {
        return BASE_URL+img1;
    }

    public void setImg1(String img1) {
        this.img1 = img1;
    }

    public String getImg2() {
        return BASE_URL+img2;
    }

    public void setImg2(String img2) {
        this.img2 = img2;
    }

    public int getIs_public() {
        return is_public;
    }

    public void setIs_public(int is_public) {
        this.is_public = is_public;
    }
}
