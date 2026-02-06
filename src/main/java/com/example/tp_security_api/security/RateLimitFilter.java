package com.example.tp_security_api.security;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;


@Component
public abstract class RateLimitFilter implements Filter {

    private final Map<String, Deque<Long>> requests = new ConcurrentHashMap<>();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        String ip = request.getRemoteAddr();
        long now = System.currentTimeMillis();

        Deque<Long> deque = requests.computeIfAbsent(ip, k -> new ArrayDeque<>());

        // Nettoyage des requetes trop anciennes (> 1 minute)
        while (!deque.isEmpty() && deque.peekFirst() < now - 60000) {
            deque.pollFirst();
        }

        if (deque.size() >= 5) {
            HttpServletResponse httpResp = (HttpServletResponse) response;
            httpResp.setStatus(429); // Too Many Requests
            httpResp.getWriter().write("Too Many Requests");
            return;
        }

        deque.addLast(now);
        chain.doFilter(request, response);
    }
}
