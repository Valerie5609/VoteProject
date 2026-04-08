package com.valerie.voteproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. 关闭 CSRF（开发阶段方便测试，生产环境根据实际场景决定是否开启）
                .csrf(csrf -> csrf.disable())

                // 2. 配置跨域（解决前端调用接口的跨域问题，可选但推荐）
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // 3. 配置请求授权（核心：精准放行注册接口，缩小权限范围更安全）
                .authorizeHttpRequests(auth -> auth
                        // 精准放行注册接口（优先级最高，避免拦截）
                        .requestMatchers(
                                "/sysUser/**",
                                "/sysVoteRecord/**",
                                "/sysCandidate/**",
                                "/sysActivity/**",
                                "/sysGroup/**",
                                "/sysOrganization/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/doc.html",
                                "/webjars/**",
                                "/swagger-resources/**"
                        ).permitAll()
                        // 所有其他请求需要认证
                        .anyRequest().authenticated()
                )

                // 4. 开启表单登录（开发阶段调试用，生产环境可替换为自定义登录逻辑）
                .formLogin(form -> form
                        .permitAll() // 放行登录页面/接口
                )

                // 5. 开启 HTTP Basic 认证（可选，适配简单的认证场景）
                .httpBasic(httpBasic -> httpBasic.realmName("MyApp"));

        return http.build();
    }

    /**
     * 必须配置密码编码器（Spring Security 5+ 强制要求，否则启动报错）
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 跨域配置（可选，但前端调用接口时大概率需要）
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        // 允许前端域名（开发阶段可设为*，生产环境替换为实际前端域名）
        configuration.setAllowedOriginPatterns(Arrays.asList("*"));
        // 允许的请求方法
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // 允许的请求头
        configuration.setAllowedHeaders(Arrays.asList("*"));
        // 允许携带Cookie/Token
        configuration.setAllowCredentials(true);
        // 跨域缓存时间
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 所有路径都应用跨域配置
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}