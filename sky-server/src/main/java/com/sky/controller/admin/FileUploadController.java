package com.sky.controller.admin;

import com.sky.exception.BaseException;
import com.sky.result.Result;
import com.sky.utils.R2Upload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/admin/common")
public class FileUploadController {

    @Autowired
    R2Upload r2Upload;

    @PostMapping("/upload")
    public Result<String> upload(@RequestBody MultipartFile file) {

        try {
            String url = r2Upload.upload(file);
            return Result.success(url);
        }catch (Exception e){
            throw new BaseException(e.getMessage());
        }


    }
}
