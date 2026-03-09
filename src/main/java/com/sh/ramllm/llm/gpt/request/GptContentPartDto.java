package com.sh.ramllm.llm.gpt.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GptContentPartDto {
    private String type;
    private String text;

    @JsonProperty("image_url")
    private GptImageUrlDto imageUrl;
}