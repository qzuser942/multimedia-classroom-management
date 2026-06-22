package jmu.hxq.mcms.controller;

import jmu.hxq.mcms.common.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * 文件上传控制器——支持报修图片上传
 */
@RestController
@RequestMapping("/upload")
public class FileUploadController {

    private static final Logger log = LoggerFactory.getLogger(FileUploadController.class);

    @Value("${app.upload-dir:./uploads}")
    private String uploadDir;

    @PostMapping("/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.badRequest("请选择要上传的文件");
        }

        // 检查文件类型
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !(originalFilename.endsWith(".jpg")
                || originalFilename.endsWith(".jpeg")
                || originalFilename.endsWith(".png")
                || originalFilename.endsWith(".gif"))) {
            return Result.badRequest("仅支持jpg、jpeg、png、gif格式的图片");
        }

        // 检查文件大小（限制10MB）
        if (file.getSize() > 10 * 1024 * 1024) {
            return Result.badRequest("文件大小不能超过10MB");
        }

        String dir = System.getProperty("user.dir") + "/" + uploadDir + "/images/";
        File dirFile = new File(dir);
        if (!dirFile.exists()) {
            dirFile.mkdirs();
        }

        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = UUID.randomUUID().toString() + ext;
        String filePath = dir + fileName;

        try {
            file.transferTo(new File(filePath));
            log.info("文件上传成功: {}", filePath);
        } catch (IOException e) {
            log.error("文件上传失败", e);
            return Result.serverError("文件上传失败");
        }

        String url = "/uploads/images/" + fileName;
        return Result.success("上传成功", url);
    }
}
