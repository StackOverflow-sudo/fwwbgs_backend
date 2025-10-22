package com.yunqi.yunqiserver.domain;

import java.sql.Timestamp;

public class JqComment {
    private int id;
    private String text;
    private Timestamp time;

    public int getJq_id() {
        return jq_id;
    }

    public void setJq_id(int jq_id) {
        this.jq_id = jq_id;
    }

    private int user_id;
    private int jq_id;
    private String img1;
    private String img2;

    @Override
    public String toString() {
        return "JqComment{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", time=" + time +
                ", user_id=" + user_id +
                ", img1='" + img1 + '\'' +
                ", img2='" + img2 + '\'' +
                ", is_public=" + is_public +
                '}';
    }

    private int is_public;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Timestamp getTime() {
        return time;
    }

    public void setTime(Timestamp time) {
        this.time = time;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getImg1() {
        return img1;
    }

    public void setImg1(String img1) {
        this.img1 = img1;
    }

    public String getImg2() {
        return img2;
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
