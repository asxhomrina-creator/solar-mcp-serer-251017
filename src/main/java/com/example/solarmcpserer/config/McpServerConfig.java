package com.example.solarmcpserer.config;

import com.example.solarmcpserer.service.ArticleService;
import com.example.solarmcpserer.service.PoetryService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Configuration
public class McpServerConfig {

//    @Bean
//    public List<ToolCallback> tools(ApplicationContext applicationContext) {
//        Map<String, Object> toolBeans = applicationContext.getBeansWithAnnotation(Service.class);
//        return List.of(ToolCallbacks.from(toolBeans.values().toArray()));
//    }

    public ToolCallbackProvider tools(ArticleService articleService, PoetryService poetryService) {
        return MethodToolCallbackProvider.builder().toolObjects(articleService, poetryService).build();
    }


}
