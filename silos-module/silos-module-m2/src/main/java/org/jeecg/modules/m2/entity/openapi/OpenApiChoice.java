package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OpenApiChoice {
    @JsonProperty("delta")
    private OpenApiResponseMessage delta;
    @JsonProperty("finish_reason")
    private String finish_reason;
}
