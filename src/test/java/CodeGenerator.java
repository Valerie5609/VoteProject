import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import com.baomidou.mybatisplus.generator.config.OutputFile;
import java.util.Collections;

/**
 * @author Valerie
 * @date 2026/3/22 -15:15
 */
public class CodeGenerator {
    public static void main(String[] args) {
        // 1. 配置数据库连接信息（重点修改！）
        String url = "jdbc:mysql://localhost:3306/vote_project?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai";
        String username = "root";
        String password = "123456";

        // 2. 快速生成器核心配置
        FastAutoGenerator.create(url, username, password)
                // 全局配置
                .globalConfig(builder -> {
                    builder.author("Valerie") // 设置作者
                            .outputDir(System.getProperty("user.dir") + "/src/main/java") // 生成文件输出目录
                            .enableSwagger() // 开启Swagger注解（如果项目用了Swagger，建议开启）
                            .disableOpenDir() // 生成后不自动打开文件夹（可选）
                            .commentDate("2026-3-22"); // 注释日期格式
                })
                // 包配置（重点修改！指定代码生成到哪个包下）
                .packageConfig(builder -> {
                    builder.parent("com.valerie.voteproject")
                            .entity("entity")
                            .mapper("mapper")
                            .service("service")
                            .serviceImpl("service.impl")
                            .controller("controller")
                            .xml("mapper.xml")
                            .pathInfo(Collections.singletonMap(
                                    OutputFile.xml,
                                    System.getProperty("user.dir") + "/src/main/resources/mapper"
                            ));
                })
                // 策略配置（生成规则）
                .strategyConfig(builder -> {
                    builder.addInclude("SYS_ACTIVITY", "SYS_CANDIDATE","SYS_GROUP","SYS_ORGANIZATION","SYS_USER","SYS_VOTE_RECORD","SYS_VOTE_RESULT") // 指定要生成的表名（多个表用逗号分隔）
                            .addTablePrefix("T_", "SYS_") // 忽略表前缀（比如t_user会生成User实体）
                            // Entity策略配置
                            .entityBuilder()
                            .enableLombok() // 开启Lombok注解（自动生成get/set/toString等）
                            .enableTableFieldAnnotation() // 给字段添加注解（@TableField）
                            .idType(IdType.AUTO) // 主键自增策略
                            // Controller策略配置
                            .controllerBuilder()
                            .enableRestStyle() // 生成RestController（@RestController）
                            .enableHyphenStyle() // URL中驼峰转连字符（比如userInfo -> user-info）
                            // Service策略配置
                            .serviceBuilder()
                            .formatServiceFileName("%sService") // Service接口命名格式（比如UserService）
                            .formatServiceImplFileName("%sServiceImpl") // Service实现类命名格式
                            // Mapper策略配置
                            .mapperBuilder()
                            .enableBaseResultMap() // 生成BaseResultMap（XML结果映射）
                            .enableBaseColumnList(); // 生成BaseColumnList（XML列名列表）
                })
                // 模板引擎配置（3.5.x必须指定，这里用Freemarker）
                .templateEngine(new FreemarkerTemplateEngine())
                // 执行生成
                .execute();
    }
}
