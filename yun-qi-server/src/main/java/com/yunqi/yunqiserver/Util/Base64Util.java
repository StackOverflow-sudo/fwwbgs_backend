package com.yunqi.yunqiserver.Util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.UUID;

public class Base64Util {
    public static String saveBase64Image(String base64Image, String folderPath) throws IOException {
        //将base64字符串转换为字节数组
        String[] base64Image2= base64Image.split(",");
        base64Image = base64Image2[1];
        System.out.println("base65Img:"+base64Image);
        byte[] imageBytes = Base64.getDecoder().decode(base64Image.replaceAll(" ", "+"));

        String fileName = UUID.randomUUID().toString() + ".png";
        System.out.println("文件名:"+fileName);
        //创建目标文件夹（如果不存在）
        Path path = Paths.get(folderPath);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }

        File file = new File("E:\\后端\\yun-qi-server\\src\\main\\resources\\static\\" +fileName);
        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(imageBytes);
        }
        System.out.println("图片上传完成！:"+path);
        return fileName;
    }
}
