package com.nitch_corp.paiya.Shared.security.constants;

public class JavaConstant {

    public final static String FRONTEND_URL = "*";
    public final static String API_BASE_URL = "/api";
    public static final String OPTIONS_HTTP_METHOD = "OPTIONS";

    public final static String[] PUBLIC_URLS = {
            "/users/**",
            "/api/events/**",
            "/api/purchased_ticket/**",
            "/api/test/qrcode/**",
            "/api/ticket_template/**",
            "/api/votes/**",
            "/api/test/qrcode/**",
            "/files/**",
            API_BASE_URL + "/public/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/api-docs/**",
            "/actuator/health",  // Health check pour Render
            "/actuator/info"
    };

    public final static String[] USER_URLS = {

    };

    public final static String[] ADMIN_EVENT_URLS = {

    };

    public final static String[] SUPER_ADMIN_URLS = {

    };


}
