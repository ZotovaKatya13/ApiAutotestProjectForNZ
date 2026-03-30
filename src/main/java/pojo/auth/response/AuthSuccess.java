package pojo.auth.response;

import lombok.Data;

@Data
public class AuthSuccess {

    private String apiToken;
    private String registration;
}
