package com.valerie.voteproject.config;

import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * @author Valerie
 * @date 2026/3/23 -21:08
 */
@Slf4j
@Configuration
public class SecurityBeansConfig {
    // 保留 BCrypt 密码编码器 Bean（完全不变）
    @Bean
    public BCryptPasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    // 保留 AES 加密测试的 main 方法（完全不变）
    public static void main(String[] args) throws Exception {
        // 明文
        String content = "redhat123!@#";
        // 密匙
        String pkey = "1234565437892132";
        log.info("密匙:" + pkey);
        String key = HexUtil.encodeHexStr(pkey);
        // 构建
        SymmetricCrypto aes = new SymmetricCrypto(SymmetricAlgorithm.AES, key.getBytes());

        // 加密为16进制表示
        String encryptHex = aes.encryptHex(content);
        log.info("密文:" + encryptHex);
        // 解密为字符串
        String decryptStr = aes.decryptStr(encryptHex, CharsetUtil.CHARSET_UTF_8);
        log.info("明文:" + decryptStr);
    }
}
