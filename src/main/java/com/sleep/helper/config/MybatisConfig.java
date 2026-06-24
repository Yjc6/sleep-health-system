package com.sleep.helper.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.sleep.helper.mapper")
public class MybatisConfig {
}
