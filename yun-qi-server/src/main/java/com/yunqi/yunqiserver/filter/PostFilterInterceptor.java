package com.yunqi.yunqiserver.filter;

import com.alibaba.fastjson.JSONObject;
import org.apache.commons.io.IOUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostFilterInterceptor implements HandlerInterceptor {
    private final List<String> blockedWords;

    public PostFilterInterceptor(List<String> blockedWords) {
        this.blockedWords = blockedWords;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (request.getMethod().equals("POST")) {
            String text = request.getParameter("text");
            String filteredText = filterText(text);
            Map<String, String[]> modifiedParameters = new HashMap<>(request.getParameterMap());
            modifiedParameters.put("text", new String[]{filteredText});
            HttpServletRequest wrappedRequest = new RequestWrapper(request, modifiedParameters);
            request = wrappedRequest;
            request.setAttribute("filteredText", filteredText);
        }
        return true;
    }

    private String filterText(String text) {
        System.out.println("过滤方法");
        for (String word : blockedWords) {
            text = text.replaceAll(word, "**");
            System.out.println(text);
        }
        System.out.println(text);
        return text;
    }
}

