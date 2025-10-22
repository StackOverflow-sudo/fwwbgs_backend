package com.yunqi.yunqiserver.domain;

import java.sql.Time;
import java.sql.Timestamp;

import static com.yunqi.yunqiserver.statics.StaticProp.BASE_URL;

public class Activity {
    private int id;
    private String img;
    private String title;
    private Timestamp time;
    private int duration;

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = BASE_URL+img;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Timestamp getTime() {
        return time;
    }

    public void setTime(Timestamp time) {
        this.time = time;
    }
}