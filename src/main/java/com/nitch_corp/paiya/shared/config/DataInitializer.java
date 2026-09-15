package com.nitch_corp.paiya.shared.config;

import com.nitch_corp.paiya.events.domain.model.Category;
import com.nitch_corp.paiya.events.infrastructure.CategoryRepository;
import com.nitch_corp.paiya.shared.securite.user.entities.User;
import com.nitch_corp.paiya.shared.securite.user.repositories.UserRepository;
import com.nitch_corp.paiya.shared.utils.constantSecurities.TypeRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        boolean hasTitanAdmin = userRepository.findByRole(TypeRole.TITAN_ADMIN).stream().findFirst().isPresent();

        if (!hasTitanAdmin) {
            User admin = new User();
            admin.setTrackingId(UUID.randomUUID());
            admin.setFirstName("Admin");
            admin.setLastName("Titan");
            admin.setEmail("admin@paiya.com");
            admin.setPassword(passwordEncoder.encode("Admin@1234"));
            admin.setPhone("+243000000000");
            admin.setRole(TypeRole.TITAN_ADMIN);
            admin.setActif(true);
            admin.setCountry("RD Congo");

            userRepository.save(admin);

            log.info("============================================================");
            log.info("  TITAN_ADMIN créé automatiquement !");
            log.info("  Email    : admin@paiya.com");
            log.info("  Password : Admin@1234");
            log.info("============================================================");
        }

        if (categoryRepository.count() == 0) {
            List<String> defaultCategories = List.of(
                "Concert", "Conference", "Workshop", "Meetup",
                "Festival", "Exposition", "Sport", "Gastronomie",
                "Charite", "Business", "Education", "Art & Culture"
            );
            for (String name : defaultCategories) {
                Category cat = Category.builder()
                    .trackingId(UUID.randomUUID())
                    .name(name)
                    .build();
                categoryRepository.save(cat);
            }
            log.info("Categories par defaut creees : {}", defaultCategories.size());
        }
    }
}
