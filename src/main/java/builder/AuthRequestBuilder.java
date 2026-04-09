package builder;

import pojo.auth.request.AuthRequest;

import java.util.UUID;

public class AuthRequestBuilder {
   static String deviceUuid = "90a0dbc5-91b3-4454-8396-a60362ff3d26";

    public static AuthRequest defaultRequest() {
        return AuthRequest.builder()
                .captchaToken("03AFcWeA4duxtdDDWn3HN69XFOs_Ao8mJk6PKOq4wO0ggp7gaDsdX3R_e1vAwR6wSJVqZLSEPu5m51I-qQ1yjm7SNzymEM3W26ZHRCzcB8B4AngI6LRqEp9rtaK5MyxS4tG9jAPwI-e_BAU7wj7wO9QjGl5s2eXD3o80M0me6b4oU4jmina5wjAM5GkMkyTg_JfamfuGrO2hgNB6M_dNQ-l8FYzpRbkBiJ8_z4IitIs_LsL76ObB3ruu-brFEjqQldOfSYqWUSad47zVytq46jWSN5mZ22LcmHi-8SQ_7aY1tMZvkDfIrQkVFxfvP7ERohf7hgGp5tK5gpCc49MnEzDKF9lSFXEqvwKG0POvyLRivi8TW4-PoLAkVwBvx2IOCbWVqB0rr5dc3X-X-K95mhNiJGWSJHORpI-RcPLgxjmHz2jqbui9sU1wwz37f8YYp7ppM6Lsw1G-N1j5cdrQJsI5zOgWMNWAlzHv9iEtKZKzqHVUohQUNZNNMYHZ8cuW1AWbTWGhyQrMyTvzjxaTn4rMFVuL5QdMitkE_fQbG7g01kpA5PVf8ikJ_h93ZpgWbnw9VRy6ubsjqXVx66K2lwck_K7fF9ZiFh92Adv2ZFPA-2oTt0jKNaRe1hoX1MM-xtU-OcsoFZxR_rQtpbatkmZ3bOR3-pr-K-aQ")
                .deviceUuid(deviceUuid)
                .fz152Accepted(true)
                .phone("9696791313")
                .type(1)
                .build();

    }
    public static AuthRequest defaultRequest(String fiveDigitCode) {
        return AuthRequest.builder()
                .code(fiveDigitCode)
                .deviceUuid(deviceUuid)
                .fz152Accepted(true)
                .phone("9696791313")
                .type(1)
                .build();
    }
}
