package com.yunqi.yunqiserver.filter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.util.*;

public class RequestWrapper extends HttpServletRequestWrapper {
    private final Map<String, String[]> modifiedParameters;

    public RequestWrapper(HttpServletRequest request, Map<String, String[]> modifiedParameters) {
        super(request);
        this.modifiedParameters = modifiedParameters;
    }

    @Override
    public String getParameter(String name) {
        if (modifiedParameters.containsKey(name)) {
            return modifiedParameters.get(name)[0];
        }
        return super.getParameter(name);
    }

    @Override
    public Map<String, String[]> getParameterMap() {
        Map<String, String[]> parameterMap = new HashMap<>(super.getParameterMap());
        parameterMap.putAll(modifiedParameters);
        return parameterMap;
    }

    @Override
    public Enumeration<String> getParameterNames() {
        Set<String> parameterNames = new HashSet<>(Collections.list(super.getParameterNames()));
        parameterNames.addAll(modifiedParameters.keySet());
        return Collections.enumeration(parameterNames);
    }

    @Override
    public String[] getParameterValues(String name) {
        if (modifiedParameters.containsKey(name)) {
            return modifiedParameters.get(name);
        }
        return super.getParameterValues(name);
    }
}
