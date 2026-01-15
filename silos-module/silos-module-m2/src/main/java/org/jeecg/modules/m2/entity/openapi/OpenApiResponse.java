package org.jeecg.modules.m2.entity.openapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class OpenApiResponse {
    @JsonProperty("choices")
    private List<OpenApiChoice> choices;
    @JsonProperty("usage")
    private OpenApiResponseUsage usage;
    @JsonProperty("id")
    private String id;
    @JsonProperty("object")
    private String object;
    @JsonProperty("created")
    private Long created;
    @JsonProperty("model")
    private String model;
    @JsonProperty("success")
    private boolean success;
}
