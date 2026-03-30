package pojo.auth.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.Setter;

@Data
@Builder
@Setter
public class AuthRequest {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String captchaToken;
    @JsonProperty("device_uuid")
    private String deviceUuid;

    @JsonProperty("fz152_accepted")
    private boolean fz152Accepted;

    private String phone;
    private int type;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String code;

}
