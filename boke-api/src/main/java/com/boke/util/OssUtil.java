package com.boke.util;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.boke.config.OssProperties;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.UUID;

@Component
public class OssUtil {

    private final OssProperties ossProperties;

    public OssUtil(OssProperties ossProperties) {
        this.ossProperties = ossProperties;
    }

    public String upload(String originalFilename, InputStream inputStream) {
        String key = "blog/" + UUID.randomUUID() + getExtension(originalFilename);
        OSS ossClient = new OSSClientBuilder().build(
                ossProperties.getEndpoint(),
                ossProperties.getAccessKeyId(),
                ossProperties.getAccessKeySecret()
        );
        try {
            ossClient.putObject(ossProperties.getBucketName(), key, inputStream);
            return ossProperties.getEndpoint().replace("https://", "https://" + ossProperties.getBucketName() + ".")
                    + "/" + key;
        } finally {
            ossClient.shutdown();
        }
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) return ".jpg";
        return filename.substring(filename.lastIndexOf("."));
    }
}
