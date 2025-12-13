package com.nitch_corp.paiya.Shared.security.mailling.service;

import com.nitch_corp.paiya.Shared.security.mailling.dto.request.EmailRequest;
import com.nitch_corp.paiya.Shared.security.mailling.dto.response.EmailResponse;

public interface EmailService {
    EmailResponse send(EmailRequest request, String template);
}
