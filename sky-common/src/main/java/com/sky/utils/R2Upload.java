package com.sky.utils;
// Maven依赖
// software.amazon.awssdk:s3:2.x

import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.sky.properties.S3Properties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Component
public class R2Upload {
    @Autowired
    S3Properties s3Properties;
    public String upload(MultipartFile mulfile) throws IOException {

        String firsturl="https://stor2.jim956.dpdns.org/";
        S3Client s3 = S3Client.builder()
                .endpointOverride(java.net.URI.create(s3Properties.getEndpoint()))
                .region(Region.of("auto"))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(s3Properties.getAccessKey(), s3Properties.getSecretKey())
                ))
                .build();
        String[] mulFileName=mulfile.getOriginalFilename().split("\\.");
        String  uuid = UUID.randomUUID().toString().replace("-","");
        //避免多重后缀
        int length=mulFileName.length;
        File file=File.createTempFile(uuid,"."+mulFileName[length-1]);
        mulfile.transferTo(file);
        String name=file.getName();
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(s3Properties.getBucketName())
                .key(name)
                .build();

        s3.putObject(request, Paths.get(file.getAbsolutePath()));
        log.info("文件上传成功");

        file.delete();

        return firsturl+name;
    }
}