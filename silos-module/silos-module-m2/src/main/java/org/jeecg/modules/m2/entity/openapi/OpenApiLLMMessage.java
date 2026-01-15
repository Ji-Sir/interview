package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OpenApiLLMMessage {
    @JsonProperty("role")
    private String role;
    @JsonProperty("content")
    private String content;
}
