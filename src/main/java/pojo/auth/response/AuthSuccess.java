package pojo.auth.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class AuthSuccess {

    @JsonProperty("api_key")
    private String apiToken;
    private String registration;
}
