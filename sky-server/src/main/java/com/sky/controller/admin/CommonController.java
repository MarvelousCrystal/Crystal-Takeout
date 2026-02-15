package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

/**
 * Common APIs (e.g. file upload)
 */
@RestController
@RequestMapping("/admin/common")
@Api(tags = "Common APIs")
@Slf4j
public class CommonController {
    @Autowired
    private S3Client s3Client;

    @Value("${sky.aws.s3.bucket}")
    private String bucketName;

    @Value("${sky.aws.s3.region}")
    private String region;
    @PostMapping("/upload")
    @ApiOperation("File upload")
    public Result<String> upload(MultipartFile file) {
        log.info("文件上传：{}", file);
        try{
            // Original filename
            String originalFilename = file.getOriginalFilename();
            // File extension
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            // Unique object key for AWS S3
            String objectName = UUID.randomUUID().toString() + extension;

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(objectName)
                    .contentType(file.getContentType())
                    .build();

            // Upload file to S3
            s3Client.putObject(putObjectRequest,
                    RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

            // Build file URL
//            String fileUrl = String.format("https://%s.s3.%s.amazonaws.com/%s",
//                    bucketName,
//                    s3Client.serviceClientConfiguration().region().toString(),
//                    objectName);
            String fileUrl = String.format("https://%s.s3.%s.amazonaws.com/%s",
                    bucketName,
                    region,
                    objectName);

            return Result.success(fileUrl);

//            return Result.success(objectName);
        }catch (IOException e){
            log.error("文件上传失败：{}", e);
        }
        return Result.error(MessageConstant.UPLOAD_FAILED);
    }
}

