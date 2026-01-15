package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OpenApiLLM {
    @JsonProperty("model")
    private String model;
    @JsonProperty("messages")
    private List<OpenApiLLMMessage> messages;
    @JsonProperty("stream")
    private Boolean stream;
}
