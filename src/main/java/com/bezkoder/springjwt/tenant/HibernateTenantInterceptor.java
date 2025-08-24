package com.bezkoder.springjwt.tenant;

import org.hibernate.Session;
import jakarta.persistence.EntityManager;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class HibernateTenantInterceptor implements HandlerInterceptor {
    @Autowired
    private EntityManager entityManager;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Session session = entityManager.unwrap(Session.class);
        session.enableFilter("tenantFilter").setParameter("hospitalId", TenantContext.getCurrentTenant());

        System.out.println("✅ Enabling Hibernate Filter with tenantId: " + TenantContext.getCurrentTenant());
        session.enableFilter("tenantFilter").setParameter("hospitalId", TenantContext.getCurrentTenant());
        return true;
    }
}