package fhv.team11.project.ems.security.config;

import fhv.team11.project.ems.domain.commons.exception.DomainValidationException;
import fhv.team11.project.ems.domain.user.User;
import fhv.team11.project.ems.user.UserDomainDatabaseFactory;
import fhv.team11.project.ems.user.repo.UserJDBCRepository;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

// DefaultUserInitializer.java
@Component
@RequiredArgsConstructor
@Slf4j
public class DefaultUserInitializer implements CommandLineRunner {
    private final DefaultUsersConfig defaultUsersConfig;
    private final UserJDBCRepository userJDBCRepository;
    private final UserDomainDatabaseFactory userDomainDatabaseFactory;

    @SneakyThrows
    @Override
    public void run(String... args) {
        defaultUsersConfig.getUsers().forEach(userProps -> {
            try {
                createUserIfNotExists(userProps);
            } catch (DomainValidationException e) {
                log.error("Failed to create default user {}: {}", userProps.getEmail(), e.getMessage());
            }
        });
    }

    private void createUserIfNotExists(DefaultUsersConfig.DefaultUserProperties userProps) throws DomainValidationException {
        if (userJDBCRepository.findByEmail(userProps.getEmail()).isEmpty()) {
            User user = new User(
                    null,
                    userProps.getEmail(),
                    userProps.getPassword(),
                    userProps.getEmail(),
                    userProps.getRoles(),
                    List.of(),
                    null,
                    null,
                    null,
                    null
            );

            userDomainDatabaseFactory.persist(user);
            log.info("Created default user: {}", userProps.getEmail());
        }
    }
}
