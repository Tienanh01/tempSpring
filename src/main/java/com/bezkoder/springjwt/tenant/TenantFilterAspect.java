package com.bezkoder.springjwt.tenant;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Lob;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TenantFilterAspect {

    @Autowired
    private EntityManager entityManager;

    @Before("@annotation(com.bezkoder.springjwt.tenant.EnableTenantFilter)")
    public void enableFilter() {
        Long tenantId = TenantContext.getCurrentTenant();
        if (tenantId != null) {
            Session session = entityManager.unwrap(Session.class);
            session.enableFilter("tenantFilter").setParameter("hospitalId", tenantId);
            System.out.println("🔄 Tenant filter enabled in Aspect with ID: " + tenantId);
        }
    }
}

