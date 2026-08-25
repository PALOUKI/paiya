package com.nitch_corp.paiya.shared.securite.mailling.repository;
import com.nitch_corp.paiya.shared.securite.mailling.entity.EmailConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository extends JpaRepository<EmailConfiguration,Long> {

    EmailConfiguration findFirstByOrderByIdAsc();
}
