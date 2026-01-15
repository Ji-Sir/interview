package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OpenApiResponseUsage {
    @JsonProperty("prompt_tokens")
    private Integer prompt_tokens;
    @JsonProperty("completion_tokens")
    private Integer completion_tokens;
    @JsonProperty("total_tokens")
    private Integer total_tokens;
}
