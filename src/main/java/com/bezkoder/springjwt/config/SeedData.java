package com.bezkoder.springjwt.config;


import com.bezkoder.springjwt.models.Apps;
import com.bezkoder.springjwt.models.Tenant;
import com.bezkoder.springjwt.models.Tenant.DbType;
import com.bezkoder.springjwt.models.Tenant.Status;
import com.bezkoder.springjwt.repository.AppsRepository;
import com.bezkoder.springjwt.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Configuration
@RequiredArgsConstructor
public class SeedData implements CommandLineRunner {

    private final TenantRepository tenantRepo;
    private final AppsRepository appsRepo;

    @Override
    @Transactional
    public void run(String... args) {
        if (tenantRepo.count() == 0) {
            Tenant t1 = new Tenant();
            t1.setName("Tenant Alpha");
            t1.setAddress("123 Main St");
            t1.setEmail("alpha@example.com");
            t1.setPhone(123456789L);
            t1.setGroupAgency("Group A");
            t1.setIdentifier("ALPHA");
            t1.setIsActive(true);
            t1.setDbType(DbType.shared);
            t1.setSchemaName("alpha_schema");
            t1.setDbName("alpha_db");
            t1.setDbUrl("jdbc:postgresql://localhost:5432/alpha_db");
            t1.setDbUser("alpha");
            t1.setDbPassword("secret");
            t1.setStatus(Status.active);
            tenantRepo.save(t1);

            Tenant t2 = new Tenant();
            t2.setName("Tenant Beta");
            t2.setEmail("beta@example.com");
            t2.setIsActive(true);
            t2.setDbType(DbType.separate);
            t2.setStatus(Status.active);
            tenantRepo.save(t2);
        }

        if (appsRepo.count() == 0) {
            Apps a1 = new Apps();
            a1.setName("Calendar");
            a1.setDecscreption("Company calendar");
            a1.setDateCreated(new Date());
            a1.setDateModified(new Date());
            appsRepo.save(a1);

            Apps a2 = new Apps();
            a2.setName("Drive");
            a2.setDecscreption("File storage");
            a2.setDateCreated(new Date());
            a2.setDateModified(new Date());
            appsRepo.save(a2);

            Apps a3 = new Apps();
            a3.setName("Chat");
            a3.setDecscreption("Team chat");
            a3.setDateCreated(new Date());
            a3.setDateModified(new Date());
            appsRepo.save(a3);
        }
    }
}