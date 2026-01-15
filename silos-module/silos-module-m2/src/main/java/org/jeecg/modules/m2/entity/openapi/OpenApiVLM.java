package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class OpenApiVLM {

    @JsonProperty("model")
    private String model;
    @JsonProperty("messages")
    private List<OpenApiVLMMessage> messages;
    @JsonProperty("stream")
    private Boolean stream;
}
