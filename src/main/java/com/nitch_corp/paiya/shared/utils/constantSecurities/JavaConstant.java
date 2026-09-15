package com.nitch_corp.paiya.shared.utils.constantSecurities;

public class JavaConstant {

    public static final String TOKEN_CANNOT_BE_VERIFIED = "Token can not be verified";
    public static final String FORBIDDEN_MESSAGE = "Vous devez vous connecter pour accéder à cette page";
    public static final String ACCESS_DENIED_MESSAGE = "You do not have permission to access this page";
    // URLs publiques (sans authentification)
    public static final String[] PUBLIC_URLS = {
            "/api/user/register",
            "/api/user/login",
            "/api/test/qrcode/**",
            "/api/user/etat/**",
            "/api/events/all",
            "/api/events/test",
            "/api/events/*",
            "/api/events/*/images",
            "/api/event-categories/**",
            "/api/files/**",
            "/ping",
            "/status",
            "/",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/api-docs/**",
            "/actuator/health",
            "/actuator/info"
    };

    // URLs pour utilisateurs authentifiés
    public static final String[] AUTHENTICATED_URLS = {
            "/api/events/organizer/**",
            "/api/ticket_template/get/**",
            "/api/ticket_template/getAllForOne/**",
            "/api/votes/all",
            "/api/votes/get/**",
            "/api/votes/allForOneEvent/**",
            "/api/purchased_ticket/purchase",
            "/api/purchased_ticket/buyer/**",
            "/api/purchased_ticket/voucher/**",
            "/api/purchased_ticket/*"
    };

    public static final String[] ADMIN_URLS = {};

    public static final String[] ADMIN_EVENT_URLS = {
            "/api/events/**",
            "/api/ticket_template/**",
            "/api/purchased_ticket/**",
            "/api/votes/**"
    };

    // URLs pour TITAN_ADMIN uniquement
    public static final String[] TITAN_ADMIN_URLS = {
            "/api/system/**",
            "/api/sensitive/**",
            "/api/user/all",
            "/api/user/role/**",
            "/api/user/*"
    };
}
