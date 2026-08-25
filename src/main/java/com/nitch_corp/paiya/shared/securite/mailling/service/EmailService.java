package com.nitch_corp.paiya.shared.securite.mailling.service;


import com.nitch_corp.paiya.shared.securite.mailling.dto.request.EmailRequest;
import com.nitch_corp.paiya.shared.securite.mailling.dto.response.EmailResponse;

public interface EmailService {

    EmailResponse send(EmailRequest request, String template);
}
