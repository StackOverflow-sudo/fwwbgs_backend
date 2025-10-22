package com.yunqi.yunqiserver.domain;

import java.sql.Timestamp;

public class ZfArticle {
    private int id;
    private Timestamp time;
    private String text;
    private String title;
    private String region;

    @Override
    public String toString() {
        return "ZfArticle{" +
                "id=" + id +
                ", time=" + time +
                ", text='" + text + '\'' +
                ", title='" + title + '\'' +
                ", region='" + region + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}
