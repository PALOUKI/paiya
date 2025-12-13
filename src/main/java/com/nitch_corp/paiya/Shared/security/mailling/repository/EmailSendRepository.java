package com.nitch_corp.paiya.Shared.security.mailling.repository;

import com.nitch_corp.paiya.Shared.security.mailling.entity.Email;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailSendRepository extends JpaRepository<Email, Long> {}
