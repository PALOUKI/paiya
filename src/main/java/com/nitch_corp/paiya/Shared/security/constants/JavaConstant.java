package com.nitch_corp.paiya.Shared.security.constants;

public class JavaConstant {

    public final static String FRONTEND_URL = "*";
    public final static String API_BASE_URL = "/api";
    public static final String OPTIONS_HTTP_METHOD = "OPTIONS";

    public final static String[] PUBLIC_URLS = {
            API_BASE_URL + "/auth/**",
            API_BASE_URL + "/public/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/api-docs/**",
            "/actuator/health",  // Health check pour Render
            "/actuator/info"
    };

    public final static String[] USER_URLS = {
            API_BASE_URL + "/user/**"
    };

    public final static String[] ADMIN_URLS = {
            API_BASE_URL + "/admin/**"
    };

    public final static String[] SUPER_ADMIN_URLS = {
            API_BASE_URL + "/super-admin/**"
    };


}
