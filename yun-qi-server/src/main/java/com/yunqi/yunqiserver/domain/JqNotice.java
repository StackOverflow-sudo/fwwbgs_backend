package com.yunqi.yunqiserver.domain;

import java.sql.Timestamp;

public class JqNotice {
    private int id;
    private String text;
    private Timestamp time;
    private int jq_id;

    public int getJq_id() {
        return jq_id;
    }

    public void setJq_id(int jq_id) {
        this.jq_id = jq_id;
    }

    @Override
    public String toString() {
        return "JqNotice{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", time=" + time +
                '}';
    }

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
}
