package fhv.team11.project.ems.security.config;

import fhv.team11.project.ems.security.permission.role.Role;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Data
@Configuration
@ConfigurationProperties(prefix = "app.default-users")
public class DefaultUsersConfig {
    private List<DefaultUserProperties> users = new ArrayList<>();

    @PostConstruct
    public void init() {
        List<DefaultUserProperties> configuredUsers = new ArrayList<>();

        DefaultUserProperties customer = new DefaultUserProperties();
        customer.setEmail("customer@cu.com");
        customer.setPassword("Reader@123");
        customer.setRoles(List.of(Role.CUSTOMER));
        configuredUsers.add(customer);

        DefaultUserProperties bofo = new DefaultUserProperties();
        bofo.setEmail("bofo@bf.com");
        bofo.setPassword("Reader@123");
        bofo.setRoles(Arrays.asList(Role.EMPLOYEE, Role.EXTERNAL));
        configuredUsers.add(bofo);

        DefaultUserProperties eventOrganizer = new DefaultUserProperties();
        eventOrganizer.setEmail("eventorganizer@eo.com");
        eventOrganizer.setPassword("Reader@123");
        eventOrganizer.setRoles(List.of(Role.ORGANIZER));
        configuredUsers.add(eventOrganizer);

        this.users = configuredUsers;
    }

    @Data
    public static class DefaultUserProperties {
        private String email;
        private String password;
        private List<Role> roles = new ArrayList<>();
    }
}
