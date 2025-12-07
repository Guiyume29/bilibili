//package com.teriteri.backend.service.impl;
//
//import com.teriteri.backend.service.StorageService;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.stereotype.Service;
//
//import java.io.InputStream;
//
//@Service
//@ConditionalOnProperty(name = "storage.type", havingValue = "local", matchIfMissing = true)
//public class LocalStorageServiceImpl implements StorageService {
//
//    @Value("${storage.local-path}")
//    private String localPath;
//
//    @Override
//    public String uploadFile(String fileName, InputStream inputStream) {
//        // 实现本地文件上传逻辑
//        return "file:///" + localPath + "/" + fileName;
//    }
//
//    @Override
//    public InputStream downloadFile(String fileKey) {
//        // 实现本地文件下载逻辑
//        return null;
//    }
//
//    @Override
//    public void deleteFile(String fileKey) {
//        // 实现本地文件删除逻辑
//    }
//
//    @Override
//    public String getFileUrl(String fileKey) {
//        // 返回本地文件访问URL
//        return "/files/" + fileKey;
//    }
//}
