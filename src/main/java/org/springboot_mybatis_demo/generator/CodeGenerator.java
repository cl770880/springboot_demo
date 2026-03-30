package org.springboot_mybatis_demo.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.sql.Types;
import java.util.Collections;

/**
 * MyBatis-Plus 代码生成器
 * @author chenlong
 * @create 2026-03-29
 */
public class CodeGenerator {

    // 数据库配置
    private static final String DB_URL = "jdbc:mysql://localhost:3306/learnjdbc?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "522814";

    // 项目路径
    private static final String PROJECT_PATH = System.getProperty("user.dir");

    public static void main(String[] args) {
        FastAutoGenerator.create(DB_URL, DB_USERNAME, DB_PASSWORD)
                // 全局配置
                .globalConfig(builder -> builder
                        .author("chenlong")
                        .outputDir(PROJECT_PATH + "/src/main/java")
                        .commentDate("yyyy-MM-dd")
                        .disableOpenDir()  // 生成后不自动打开目录
                )
                // 数据源配置
                .dataSourceConfig(builder -> builder
                        .typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                            int typeCode = metaInfo.getJdbcType().TYPE_CODE;
                            if (typeCode == Types.SMALLINT) {
                                return DbColumnType.INTEGER;
                            }
                            return typeRegistry.getColumnType(metaInfo);
                        })
                )
                // 包配置
                .packageConfig(builder -> builder
                        .parent("org.springboot_mybatis_demo")
                        .entity("entry")
                        .mapper("mapper")
                        .service("service")
                        .serviceImpl("service.impl")
                        .controller("controller")
                        .pathInfo(Collections.singletonMap(OutputFile.xml, PROJECT_PATH + "/src/main/resources/mapper"))
                )
                // 策略配置
                .strategyConfig(builder -> builder
                        // 指定要生成的表名，多个表用逗号分隔
                        .addInclude("books")
                        // Entity 配置
                        .entityBuilder()
                        // .enableLombok()  // JDK 25 不支持 Lombok，已禁用
                        .enableTableFieldAnnotation()  // 启用字段注解
                        .logicDeleteColumnName("deleted")  // 逻辑删除字段
                        // Mapper 配置
                        .mapperBuilder()
                        .enableMapperAnnotation()  // 启用 @Mapper 注解
                        // Service 配置
                        .serviceBuilder()
                        .formatServiceFileName("%sService")
                        .formatServiceImplFileName("%sServiceImpl")
                        // Controller 配置
                        .controllerBuilder()
                        .enableRestStyle()  // 启用 REST 风格
                )
                // 模板引擎
                .templateEngine(new FreemarkerTemplateEngine())
                .execute();

        System.out.println("代码生成完成！");
    }
}
