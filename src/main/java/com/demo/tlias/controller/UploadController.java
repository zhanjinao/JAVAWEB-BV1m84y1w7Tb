package com.demo.tlias.controller;

import com.demo.tlias.pojo.Result;
import com.demo.tlias.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

@Autowired
private AliOSSUtils aliOSSUtils;
//    @PostMapping("/upload")
//    public Result upload(String name,Integer age,MultipartFile image) throws Exception{
//        log.info("提交数据 name :{} age :{} image:{}",name,age,image);
//        String fileName= image.getOriginalFilename();
//        int index=fileName.lastIndexOf(".");
//        String extname=fileName.substring(index);
//        String newFileName= UUID.randomUUID().toString()+extname;
//        log.info("new file name :{}",newFileName);
//        image.transferTo(new File("E:\\temp\\"+fileName));
//        return Result.success();
//    }
    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws Exception{
        log.info("文件上传：{}",image.getOriginalFilename());
        String url=aliOSSUtils.upload(image);
        log.info("文件上传到url :{}",url);
        return  Result.success(url);
    }
}
