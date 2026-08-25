package com.nitch_corp.paiya.shared.securite.mailling.repository;
import com.nitch_corp.paiya.shared.securite.mailling.entity.Email;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailSendRepository extends JpaRepository<Email,Long>  {
}
