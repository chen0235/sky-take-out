package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


/**
 * 配置属性类，用于绑定 AliOSS 相关的配置
 * 该注解指定前缀为 "sky.alioss"，表示该类将绑定以该前缀开头的配置属性
 */
@Component   // 交给Spring管理
@ConfigurationProperties(prefix = "sky.alioss")
@Data
public class AliOssProperties {

    private String endpoint;
    private String accessKeyId;
    private String accessKeySecret;
    private String bucketName;

}
