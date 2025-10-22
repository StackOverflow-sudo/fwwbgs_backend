package com.yunqi.yunqiserver.config;

import com.yunqi.yunqiserver.filter.PostFilterInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

import java.util.Arrays;
import java.util.List;

@Configuration
public class WebConfig extends WebMvcConfigurerAdapter {
    private final List<String> blockedWords = Arrays.asList("测试", "违规词"); // 屏蔽词列表

    @Bean
    public PostFilterInterceptor postFilterInterceptor() {
        return new PostFilterInterceptor(blockedWords);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(postFilterInterceptor()).addPathPatterns("/bq_comment/comment","/jq_comment/post","/activity/test","/bq_past/update","/bq_past/send");
    }
}