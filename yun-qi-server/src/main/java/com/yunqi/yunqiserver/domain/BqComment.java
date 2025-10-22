package com.yunqi.yunqiserver.domain;

import java.sql.Timestamp;

public class BqComment {
    int id;
    int user_id;
    int bq_id;
    String text;
    Timestamp time;

    public Timestamp getTime() {
        return time;
    }

    public void setTime(Timestamp time) {
        this.time = time;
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

    public int getBq_id() {
        return bq_id;
    }

    public void setBq_id(int bq_id) {
        this.bq_id = bq_id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
