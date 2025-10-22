package com.yunqi.yunqiserver.domain;

import org.springframework.web.multipart.MultipartFile;

public class BqImage {
    private int id_bq;
    private MultipartFile image;

    public int getId_bq() {
        return id_bq;
    }

    public void setId_bq(int id_bq) {
        this.id_bq = id_bq;
    }

    public MultipartFile getImage() {
        return image;
    }

    public void setImage(MultipartFile image) {
        this.image = image;
    }
}
