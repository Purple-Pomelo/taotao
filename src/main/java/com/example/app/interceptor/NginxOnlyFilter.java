package com.example.app.interceptor;

import org.springframework.stereotype.Component;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


//@Component
public class NginxOnlyFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 获取 Nginx 传递的专属标记
        String proxySource = req.getHeader("X-Proxy-Source");

        // 只有来自 Nginx 的请求才允许访问
        if (proxySource == null || !proxySource.equals("nginx")) {
            resp.sendError(403, "禁止直接访问后端服务");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {

    }
}