package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class OpenApiVLMMessage {
    @JsonProperty("role")
    private String role;
    @JsonProperty("content")
    private List<OpenApiVLMContent> content;
}
